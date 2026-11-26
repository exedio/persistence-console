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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.exedio.cope.ActivationParameters;
import com.exedio.cope.ConstraintViolationException;
import com.exedio.cope.Feature;
import com.exedio.cope.Field;
import com.exedio.cope.FieldValidator;
import com.exedio.cope.Item;
import com.exedio.cope.Model;
import com.exedio.cope.SetValue;
import com.exedio.cope.StringField;
import com.exedio.cope.Type;
import com.exedio.cope.TypesBound;
import com.exedio.cope.console.annotations.SuppressFieldValidator;
import java.io.Serial;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith(ConnectRule.class)
public class FieldValidatorTest {

  @Test
  void test(final ConnectRule connect) {
    final var cop = new FieldValidatorCop(
      CopTest.args(MODEL),
      CopTest.testArgs
    );

    assertEquals(List.of(MyType.validator), cop.getItems()); // Lists all fields, that have a validator.
    connect.connect(MODEL);
    assertEquals(null, cop.getViolationSql(MyType.validator));

    assertEquals(0, cop.check(MyType.validator)); // Does not fail if there are no values at all.
    assertEquals(0, validatorCalled.get());

    try (var tx = MODEL.startTransactionTry("null item")) {
      new MyType((String) null);
      tx.commit();
    }
    assertEquals(0, cop.check(MyType.validator)); // Does not fail if all values are null.
    assertEquals(0, validatorCalled.get()); // cop filter null values via query

    try (var tx = MODEL.startTransactionTry("correct item")) {
      new MyType("OK");
      tx.commit();
    }
    assertEquals(0, cop.check(MyType.validator)); // Does not fail if value does not equal FAIL.
    assertEquals(2, validatorCalled.get()); // one for item creation and one for cop
    validatorCalled.set(0);

    validatorEnabled.set(false);
    try (var tx = MODEL.startTransactionTry("violating item")) {
      new MyType("FAIL");
      tx.commit();
    }
    validatorEnabled.set(true);
    assertEquals(1, cop.check(MyType.validator)); // Fails if value equals FAIL.
    assertEquals(3, validatorCalled.get()); // one for item creation and two for cop
  }

  private static final AtomicBoolean validatorEnabled = new AtomicBoolean(true);
  private static final AtomicInteger validatorCalled = new AtomicInteger(0);

  private static final class MyType extends Item {

    @SuppressWarnings("unused") // OK
    static final StringField noValidator = new StringField().optional();

    static final StringField validator = new StringField().optional().validate(
      new FieldValidator<>() {
        @Override
        public ConstraintViolationException validate(
          final String value,
          final Item exceptionItem,
          final Field<String> field
        ) {
          assertTrue(MODEL.hasCurrentTransaction());
          validatorCalled.incrementAndGet();
          //noinspection SerializableInnerClassWithNonSerializableOuterClass OK
          return validatorEnabled.get() && "FAIL".equals(value)
            ? new ConstraintViolationException(exceptionItem, null) {
                @Serial
                private static final long serialVersionUID = 1l;

                @Override
                public Feature getFeature() {
                  throw new RuntimeException();
                }

                @Override
                protected String getMessage(final boolean withFeature) {
                  return "FAIL violation " + withFeature;
                }
              }
            : null;
        }

        @Override
        public String toString() {
          throw new RuntimeException("MyType.validator");
        }
      }
    );

    @SuppressFieldValidator
    @SuppressWarnings("unused") // OK
    static final StringField suppressed = new StringField().optional().validate(
      new FieldValidator<>() {
        @Override
        public ConstraintViolationException validate(
          final String value,
          final Item exceptionItem,
          final Field<String> field
        ) {
          throw new RuntimeException("MyType.suppressed");
        }

        @Override
        public String toString() {
          throw new RuntimeException("MyType.suppressed");
        }
      }
    );

    MyType(final String validator) {
      super(SetValue.map(MyType.validator, validator));
    }

    @java.io.Serial
    private static final long serialVersionUID = 1l;

    static final Type<?> TYPE = TypesBound.newType(MyType.class, MyType::new);

    private MyType(final ActivationParameters ap) {
      super(ap);
    }
  }

  private static final Model MODEL = new Model(MyType.TYPE);
}
