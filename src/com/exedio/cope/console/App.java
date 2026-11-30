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

import static java.util.Objects.requireNonNull;

import com.exedio.cope.Model;
import com.exedio.cope.NumberField;
import com.exedio.cope.Query;
import com.exedio.cope.StringField;
import com.exedio.cope.reflect.FeatureField;
import com.exedio.cope.reflect.TypeField;
import java.util.HashMap;
import java.util.List;

final class App
{
	private final HashMap<Class<? extends ConsoleCop<?>>, Object> stores = new HashMap<>();

	@SuppressWarnings("unchecked")
	<S> S store(final ConsoleCop<S> cop)
	{
		@SuppressWarnings("rawtypes")
		final Class<? extends ConsoleCop<?>> clazz = (Class)cop.getClass(); // move out of synchronized

		synchronized(stores)
		{
			return (S)stores.computeIfAbsent(clazz, k -> requireNonNull(cop.initialStore()));
		}
	}

	final Model model;
	private final ConsoleServlet servlet;

	App(final Model model, final ConsoleServlet servlet)
	{
		this.model = requireNonNull(model);
		this.servlet = requireNonNull(servlet);
	}

	void connect()
	{
		servlet.connect();
	}

	List<Query<?>> getCustomQueryConstraints()
	{
		return servlet.getCustomQueryConstraints(); // TODO cache
	}

	boolean isStable(final TypeField<?> typeField)
	{
		return servlet.isStable(typeField);
	}

	boolean isStable(final FeatureField<?> featureField)
	{
		return servlet.isStable(featureField);
	}

	boolean suppressNumberIsNotZero(final NumberField<?> field)
	{
		return servlet.suppressNumberIsNotZero(field);
	}

	boolean suppressNumberIsNotNegative(final NumberField<?> field)
	{
		return servlet.suppressNumberIsNotNegative(field);
	}

	boolean suppressFieldValidator(final StringField field)
	{
		return servlet.suppressFieldValidator(field);
	}
}
