/*
 * Copyright (C) 2004-2009  exedio GmbH (www.exedio.com)
 *
 * This library is free software; you can redistribute it and/or
 * modify it under the terms of the GNU Lesser General Public
 * License as published by the Free Software Foundation; either
 * version 2.1 of the License, or (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the GNU
 * Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public
 * License along with this library; if not, write to the Free Software
 * Foundation, Inc., 59 Temple Place, Suite 330, Boston, MA  02111-1307  USA
 */

package com.exedio.cope.console;

import com.exedio.cope.Query;
import com.exedio.cope.StringField;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

final class FieldValidatorCop extends FeatureTestCop<StringField> {

  static final String TAB = "fieldValidator";

  FieldValidatorCop(final Args args, final TestArgs testArgs) {
    super(StringField.class, TAB, "Field Validator", args, testArgs);
  }

  @Override
  protected FieldValidatorCop newArgs(final Args args) {
    return new FieldValidatorCop(args, testArgs);
  }

  @Override
  protected FieldValidatorCop newTestArgs(final TestArgs testArgs) {
    return new FieldValidatorCop(args, testArgs);
  }

  @Override
  String[] getHeadingHelp() {
    return new String[] {
      "Checks compliance of Field.getValidator().",
      "IMPACT: " +
        "Any failures here invalidate the contracts specified via the method mentioned above. " +
        "Your application may fail when dealing with non-compliant data. " +
        "Non-compliant data is logged to logger " +
        logger.getName() +
        ". " +
        "DANGER ZONE. " +
        "Running these checks is expensive, loads all data to be tested into the application.",
    };
  }

  @Override
  boolean requiresConnect() {
    return true;
  }

  @Override
  boolean acceptsItem(final StringField field) {
    if (app.suppressFieldValidator(field)) return false;

    return field.getValidator() != null;
  }

  @Override
  List<Column<StringField>> columns() {
    return COLUMNS;
  }

  private static final List<Column<StringField>> COLUMNS = List.of(
    column("Field", field -> field.toString()),
    column("Validator", field -> field.getValidator().toString())
  );

  @Override
  long check(final StringField field) {
    final var validator = field.getValidator();
    long result = 0;
    final Query<String> query = new Query<>(field);
    query.setOrderBy(field.getType().getThis(), true);
    query.setCondition(field.isNotNull());
    query.setCacheDisabled(true);
    final int sliceLength = 1000;
    query.setPage(0, sliceLength);
    while (true) {
      try (var tx = startTransaction()) {
        final var values = query.search();
        if (values.isEmpty()) {
          tx.commit();
          break;
        }

        for (final String value : values) {
          final var violation = validator.validate(value, null, field);
          if (violation != null) {
            result++;
            logger.warn(
              "violation for field {} on value {}: {}",
              field,
              truncateValue(value),
              violation.getMessageWithoutFeature()
            );
          }
        }
        tx.commit();
      }
      query.setPage(query.getPageOffset() + sliceLength, sliceLength);
    }
    return result;
  }

  private static final Logger logger = LoggerFactory.getLogger(
    FieldValidatorCop.class
  );

  // copied from StringField
  private static String truncateValue(final String value) {
    final StringBuilder sb = new StringBuilder();
    final int length = value.length();
    final boolean truncate = length > 200;
    sb.append('\'');
    if (truncate) {
      sb.append(value, 0, 100)
        .append(" ... ")
        .append(value, length - 20, length);
    } else {
      sb.append(value);
    }
    sb.append('\'');

    if (truncate) sb.append(" (truncated, was ")
      .append(length)
      .append(" characters)");

    return sb.toString();
  }
}
