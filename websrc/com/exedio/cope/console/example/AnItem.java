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

package com.exedio.cope.console.example;

import com.exedio.cope.ConstraintViolationException;
import com.exedio.cope.CopeSchemaValue;
import com.exedio.cope.DateField;
import com.exedio.cope.DayField;
import com.exedio.cope.EnumField;
import com.exedio.cope.Feature;
import com.exedio.cope.Field;
import com.exedio.cope.FieldValidator;
import com.exedio.cope.IntegerField;
import com.exedio.cope.Item;
import com.exedio.cope.StringField;
import com.exedio.cope.instrument.WrapInterim;
import com.exedio.cope.pattern.Dispatcher;
import com.exedio.cope.util.Day;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicBoolean;

@SuppressWarnings({"unused", "UnusedReturnValue"})
class AnItem extends Item
{
	static final StringField aField = new StringField();

	enum Letter
	{
		A, @CopeSchemaValue(15) B, C, @CopeSchemaValue(25) D
	}

	static final EnumField<Letter> letter = EnumField.create(Letter.class);
	static final EnumField<Letter> secondLetter = EnumField.create(Letter.class);

	enum Color
	{
		red, green, yellow, @CopeSchemaValue(35) blue35, pink
	}

	static final EnumField<Color> color = EnumField.create(Color.class);

	static final IntegerField superInteger = new IntegerField().defaultTo(3);

	static final StringField validated = new StringField().optional().validate(new FieldValidator<>()
	{
		@Override
		public ConstraintViolationException validate(
				final String value,
				final Item exceptionItem,
				final Field<String> field)
		{
			//noinspection AnonymousInnerClassMayBeStatic,serial
			return validatorEnabled.get() && "FAIL".equals(value)
					? new ConstraintViolationException(exceptionItem, null)
					{
						@Override
						public Feature getFeature()
						{
							return field;
						}
						@Override
						protected String getMessage(final boolean withFeature)
						{
							return "ConstraintViolationException message";
						}
					}
					: null;
		}
		@Override
		public String toString()
		{
			return "validator";
		}
	});
	@WrapInterim
	static final AtomicBoolean validatorEnabled = new AtomicBoolean(true);


	// for default to now
	static final DateField defaultNoneDate = new DateField().optional();
	static final DayField  defaultNoneDay  = new DayField ().optional();
	static final DateField defaultGoodDate = new DateField().defaultTo(new Date(19028589127l));
	static final DayField  defaultGoodDay  = new DayField ().defaultTo(new Day(2005, 8, 23));
	static final DateField defaultBadDate  = new DateField().defaultTo(new Date());
	static final DayField  defaultBadDay   = new DayField ().defaultTo(new Day(TimeZone.getDefault()));
	static final SuspicionFeature suspicionFeature = new SuspicionFeature();


	// for serialization check
	@SuppressWarnings("TransientFieldNotInitialized")
	transient int transientField = 0;
	int nonTransientField = 0;
	Map<String, List<Integer>> nonTransientField2 = null;
	Item serializable = null;

	static final Dispatcher dispatcher = Dispatcher.create(AnItem::dispatch);

	@WrapInterim(methodBody=false)
	@SuppressWarnings("EmptyMethod") // OK: just a dummy
	private void dispatch() {}


	/**
	 * Creates a new AnItem with all the fields initially needed.
	 * @param aField the initial value for field {@link #aField}.
	 * @param letter the initial value for field {@link #letter}.
	 * @param secondLetter the initial value for field {@link #secondLetter}.
	 * @param color the initial value for field {@link #color}.
	 * @throws com.exedio.cope.MandatoryViolationException if aField, letter, secondLetter, color is null.
	 * @throws com.exedio.cope.StringLengthViolationException if aField violates its length constraint.
	 */
	@com.exedio.cope.instrument.Generated // customize with @WrapperType(constructor=...) and @WrapperInitial
	@java.lang.SuppressWarnings({"RedundantArrayCreation","RedundantSuppression"})
	AnItem(
				@javax.annotation.Nonnull final java.lang.String aField,
				@javax.annotation.Nonnull final Letter letter,
				@javax.annotation.Nonnull final Letter secondLetter,
				@javax.annotation.Nonnull final Color color)
			throws
				com.exedio.cope.MandatoryViolationException,
				com.exedio.cope.StringLengthViolationException
	{
		this(new com.exedio.cope.SetValue<?>[]{
			com.exedio.cope.SetValue.map(AnItem.aField,aField),
			com.exedio.cope.SetValue.map(AnItem.letter,letter),
			com.exedio.cope.SetValue.map(AnItem.secondLetter,secondLetter),
			com.exedio.cope.SetValue.map(AnItem.color,color),
		});
	}

	/**
	 * Creates a new AnItem and sets the given fields initially.
	 */
	@com.exedio.cope.instrument.Generated // customize with @WrapperType(genericConstructor=...)
	protected AnItem(final com.exedio.cope.SetValue<?>... setValues){super(setValues);}

	/**
	 * Returns the value of {@link #aField}.
	 */
	@com.exedio.cope.instrument.Generated // customize with @Wrapper(wrap="get")
	@java.lang.SuppressWarnings({"FinalMethodInFinalClass","RedundantSuppression","UnnecessarilyQualifiedStaticUsage"})
	@javax.annotation.Nonnull
	final java.lang.String getAField()
	{
		return AnItem.aField.get(this);
	}

	/**
	 * Sets a new value for {@link #aField}.
	 */
	@com.exedio.cope.instrument.Generated // customize with @Wrapper(wrap="set")
	@java.lang.SuppressWarnings({"FinalMethodInFinalClass","RedundantSuppression","UnnecessarilyQualifiedStaticUsage"})
	final void setAField(@javax.annotation.Nonnull final java.lang.String aField)
			throws
				com.exedio.cope.MandatoryViolationException,
				com.exedio.cope.StringLengthViolationException
	{
		AnItem.aField.set(this,aField);
	}

	/**
	 * Returns the value of {@link #letter}.
	 */
	@com.exedio.cope.instrument.Generated // customize with @Wrapper(wrap="get")
	@java.lang.SuppressWarnings({"FinalMethodInFinalClass","RedundantSuppression","UnnecessarilyQualifiedStaticUsage"})
	@javax.annotation.Nonnull
	final Letter getLetter()
	{
		return AnItem.letter.get(this);
	}

	/**
	 * Sets a new value for {@link #letter}.
	 */
	@com.exedio.cope.instrument.Generated // customize with @Wrapper(wrap="set")
	@java.lang.SuppressWarnings({"FinalMethodInFinalClass","RedundantSuppression","UnnecessarilyQualifiedStaticUsage"})
	final void setLetter(@javax.annotation.Nonnull final Letter letter)
			throws
				com.exedio.cope.MandatoryViolationException
	{
		AnItem.letter.set(this,letter);
	}

	/**
	 * Returns the value of {@link #secondLetter}.
	 */
	@com.exedio.cope.instrument.Generated // customize with @Wrapper(wrap="get")
	@java.lang.SuppressWarnings({"FinalMethodInFinalClass","RedundantSuppression","UnnecessarilyQualifiedStaticUsage"})
	@javax.annotation.Nonnull
	final Letter getSecondLetter()
	{
		return AnItem.secondLetter.get(this);
	}

	/**
	 * Sets a new value for {@link #secondLetter}.
	 */
	@com.exedio.cope.instrument.Generated // customize with @Wrapper(wrap="set")
	@java.lang.SuppressWarnings({"FinalMethodInFinalClass","RedundantSuppression","UnnecessarilyQualifiedStaticUsage"})
	final void setSecondLetter(@javax.annotation.Nonnull final Letter secondLetter)
			throws
				com.exedio.cope.MandatoryViolationException
	{
		AnItem.secondLetter.set(this,secondLetter);
	}

	/**
	 * Returns the value of {@link #color}.
	 */
	@com.exedio.cope.instrument.Generated // customize with @Wrapper(wrap="get")
	@java.lang.SuppressWarnings({"FinalMethodInFinalClass","RedundantSuppression","UnnecessarilyQualifiedStaticUsage"})
	@javax.annotation.Nonnull
	final Color getColor()
	{
		return AnItem.color.get(this);
	}

	/**
	 * Sets a new value for {@link #color}.
	 */
	@com.exedio.cope.instrument.Generated // customize with @Wrapper(wrap="set")
	@java.lang.SuppressWarnings({"FinalMethodInFinalClass","RedundantSuppression","UnnecessarilyQualifiedStaticUsage"})
	final void setColor(@javax.annotation.Nonnull final Color color)
			throws
				com.exedio.cope.MandatoryViolationException
	{
		AnItem.color.set(this,color);
	}

	/**
	 * Returns the value of {@link #superInteger}.
	 */
	@com.exedio.cope.instrument.Generated // customize with @Wrapper(wrap="get")
	@java.lang.SuppressWarnings({"FinalMethodInFinalClass","RedundantSuppression","UnnecessarilyQualifiedStaticUsage"})
	final int getSuperInteger()
	{
		return AnItem.superInteger.getMandatory(this);
	}

	/**
	 * Sets a new value for {@link #superInteger}.
	 */
	@com.exedio.cope.instrument.Generated // customize with @Wrapper(wrap="set")
	@java.lang.SuppressWarnings({"FinalMethodInFinalClass","RedundantSuppression","UnnecessarilyQualifiedStaticUsage"})
	final void setSuperInteger(final int superInteger)
	{
		AnItem.superInteger.set(this,superInteger);
	}

	/**
	 * Returns the value of {@link #validated}.
	 */
	@com.exedio.cope.instrument.Generated // customize with @Wrapper(wrap="get")
	@java.lang.SuppressWarnings({"FinalMethodInFinalClass","RedundantSuppression","UnnecessarilyQualifiedStaticUsage"})
	@javax.annotation.Nullable
	final java.lang.String getValidated()
	{
		return AnItem.validated.get(this);
	}

	/**
	 * Sets a new value for {@link #validated}.
	 */
	@com.exedio.cope.instrument.Generated // customize with @Wrapper(wrap="set")
	@java.lang.SuppressWarnings({"FinalMethodInFinalClass","RedundantSuppression","UnnecessarilyQualifiedStaticUsage"})
	final void setValidated(@javax.annotation.Nullable final java.lang.String validated)
			throws
				com.exedio.cope.StringLengthViolationException
	{
		AnItem.validated.set(this,validated);
	}

	/**
	 * Returns the value of {@link #defaultNoneDate}.
	 */
	@com.exedio.cope.instrument.Generated // customize with @Wrapper(wrap="get")
	@java.lang.SuppressWarnings({"FinalMethodInFinalClass","RedundantSuppression","UnnecessarilyQualifiedStaticUsage"})
	@javax.annotation.Nullable
	final java.util.Date getDefaultNoneDate()
	{
		return AnItem.defaultNoneDate.get(this);
	}

	/**
	 * Sets a new value for {@link #defaultNoneDate}.
	 */
	@com.exedio.cope.instrument.Generated // customize with @Wrapper(wrap="set")
	@java.lang.SuppressWarnings({"FinalMethodInFinalClass","RedundantSuppression","UnnecessarilyQualifiedStaticUsage"})
	final void setDefaultNoneDate(@javax.annotation.Nullable final java.util.Date defaultNoneDate)
	{
		AnItem.defaultNoneDate.set(this,defaultNoneDate);
	}

	/**
	 * Sets the current date for the date field {@link #defaultNoneDate}.
	 */
	@com.exedio.cope.instrument.Generated // customize with @Wrapper(wrap="touch")
	@java.lang.SuppressWarnings({"FinalMethodInFinalClass","RedundantSuppression","UnnecessarilyQualifiedStaticUsage"})
	final void touchDefaultNoneDate()
	{
		AnItem.defaultNoneDate.touch(this);
	}

	/**
	 * Returns the value of {@link #defaultNoneDay}.
	 */
	@com.exedio.cope.instrument.Generated // customize with @Wrapper(wrap="get")
	@java.lang.SuppressWarnings({"FinalMethodInFinalClass","RedundantSuppression","UnnecessarilyQualifiedStaticUsage"})
	@javax.annotation.Nullable
	final com.exedio.cope.util.Day getDefaultNoneDay()
	{
		return AnItem.defaultNoneDay.get(this);
	}

	/**
	 * Sets a new value for {@link #defaultNoneDay}.
	 */
	@com.exedio.cope.instrument.Generated // customize with @Wrapper(wrap="set")
	@java.lang.SuppressWarnings({"FinalMethodInFinalClass","RedundantSuppression","UnnecessarilyQualifiedStaticUsage"})
	final void setDefaultNoneDay(@javax.annotation.Nullable final com.exedio.cope.util.Day defaultNoneDay)
	{
		AnItem.defaultNoneDay.set(this,defaultNoneDay);
	}

	/**
	 * Sets today for the date field {@link #defaultNoneDay}.
	 */
	@com.exedio.cope.instrument.Generated // customize with @Wrapper(wrap="touch")
	@java.lang.SuppressWarnings({"FinalMethodInFinalClass","RedundantSuppression","UnnecessarilyQualifiedStaticUsage"})
	final void touchDefaultNoneDay(@javax.annotation.Nonnull final java.util.TimeZone zone)
	{
		AnItem.defaultNoneDay.touch(this,zone);
	}

	/**
	 * Returns the value of {@link #defaultGoodDate}.
	 */
	@com.exedio.cope.instrument.Generated // customize with @Wrapper(wrap="get")
	@java.lang.SuppressWarnings({"FinalMethodInFinalClass","RedundantSuppression","UnnecessarilyQualifiedStaticUsage"})
	@javax.annotation.Nonnull
	final java.util.Date getDefaultGoodDate()
	{
		return AnItem.defaultGoodDate.get(this);
	}

	/**
	 * Sets a new value for {@link #defaultGoodDate}.
	 */
	@com.exedio.cope.instrument.Generated // customize with @Wrapper(wrap="set")
	@java.lang.SuppressWarnings({"FinalMethodInFinalClass","RedundantSuppression","UnnecessarilyQualifiedStaticUsage"})
	final void setDefaultGoodDate(@javax.annotation.Nonnull final java.util.Date defaultGoodDate)
			throws
				com.exedio.cope.MandatoryViolationException
	{
		AnItem.defaultGoodDate.set(this,defaultGoodDate);
	}

	/**
	 * Sets the current date for the date field {@link #defaultGoodDate}.
	 */
	@com.exedio.cope.instrument.Generated // customize with @Wrapper(wrap="touch")
	@java.lang.SuppressWarnings({"FinalMethodInFinalClass","RedundantSuppression","UnnecessarilyQualifiedStaticUsage"})
	final void touchDefaultGoodDate()
	{
		AnItem.defaultGoodDate.touch(this);
	}

	/**
	 * Returns the value of {@link #defaultGoodDay}.
	 */
	@com.exedio.cope.instrument.Generated // customize with @Wrapper(wrap="get")
	@java.lang.SuppressWarnings({"FinalMethodInFinalClass","RedundantSuppression","UnnecessarilyQualifiedStaticUsage"})
	@javax.annotation.Nonnull
	final com.exedio.cope.util.Day getDefaultGoodDay()
	{
		return AnItem.defaultGoodDay.get(this);
	}

	/**
	 * Sets a new value for {@link #defaultGoodDay}.
	 */
	@com.exedio.cope.instrument.Generated // customize with @Wrapper(wrap="set")
	@java.lang.SuppressWarnings({"FinalMethodInFinalClass","RedundantSuppression","UnnecessarilyQualifiedStaticUsage"})
	final void setDefaultGoodDay(@javax.annotation.Nonnull final com.exedio.cope.util.Day defaultGoodDay)
			throws
				com.exedio.cope.MandatoryViolationException
	{
		AnItem.defaultGoodDay.set(this,defaultGoodDay);
	}

	/**
	 * Sets today for the date field {@link #defaultGoodDay}.
	 */
	@com.exedio.cope.instrument.Generated // customize with @Wrapper(wrap="touch")
	@java.lang.SuppressWarnings({"FinalMethodInFinalClass","RedundantSuppression","UnnecessarilyQualifiedStaticUsage"})
	final void touchDefaultGoodDay(@javax.annotation.Nonnull final java.util.TimeZone zone)
	{
		AnItem.defaultGoodDay.touch(this,zone);
	}

	/**
	 * Returns the value of {@link #defaultBadDate}.
	 */
	@com.exedio.cope.instrument.Generated // customize with @Wrapper(wrap="get")
	@java.lang.SuppressWarnings({"FinalMethodInFinalClass","RedundantSuppression","UnnecessarilyQualifiedStaticUsage"})
	@javax.annotation.Nonnull
	final java.util.Date getDefaultBadDate()
	{
		return AnItem.defaultBadDate.get(this);
	}

	/**
	 * Sets a new value for {@link #defaultBadDate}.
	 */
	@com.exedio.cope.instrument.Generated // customize with @Wrapper(wrap="set")
	@java.lang.SuppressWarnings({"FinalMethodInFinalClass","RedundantSuppression","UnnecessarilyQualifiedStaticUsage"})
	final void setDefaultBadDate(@javax.annotation.Nonnull final java.util.Date defaultBadDate)
			throws
				com.exedio.cope.MandatoryViolationException
	{
		AnItem.defaultBadDate.set(this,defaultBadDate);
	}

	/**
	 * Sets the current date for the date field {@link #defaultBadDate}.
	 */
	@com.exedio.cope.instrument.Generated // customize with @Wrapper(wrap="touch")
	@java.lang.SuppressWarnings({"FinalMethodInFinalClass","RedundantSuppression","UnnecessarilyQualifiedStaticUsage"})
	final void touchDefaultBadDate()
	{
		AnItem.defaultBadDate.touch(this);
	}

	/**
	 * Returns the value of {@link #defaultBadDay}.
	 */
	@com.exedio.cope.instrument.Generated // customize with @Wrapper(wrap="get")
	@java.lang.SuppressWarnings({"FinalMethodInFinalClass","RedundantSuppression","UnnecessarilyQualifiedStaticUsage"})
	@javax.annotation.Nonnull
	final com.exedio.cope.util.Day getDefaultBadDay()
	{
		return AnItem.defaultBadDay.get(this);
	}

	/**
	 * Sets a new value for {@link #defaultBadDay}.
	 */
	@com.exedio.cope.instrument.Generated // customize with @Wrapper(wrap="set")
	@java.lang.SuppressWarnings({"FinalMethodInFinalClass","RedundantSuppression","UnnecessarilyQualifiedStaticUsage"})
	final void setDefaultBadDay(@javax.annotation.Nonnull final com.exedio.cope.util.Day defaultBadDay)
			throws
				com.exedio.cope.MandatoryViolationException
	{
		AnItem.defaultBadDay.set(this,defaultBadDay);
	}

	/**
	 * Sets today for the date field {@link #defaultBadDay}.
	 */
	@com.exedio.cope.instrument.Generated // customize with @Wrapper(wrap="touch")
	@java.lang.SuppressWarnings({"FinalMethodInFinalClass","RedundantSuppression","UnnecessarilyQualifiedStaticUsage"})
	final void touchDefaultBadDay(@javax.annotation.Nonnull final java.util.TimeZone zone)
	{
		AnItem.defaultBadDay.touch(this,zone);
	}

	/**
	 * Dispatch by {@link #dispatcher}.
	 */
	@com.exedio.cope.instrument.Generated // customize with @Wrapper(wrap="dispatch")
	@java.lang.SuppressWarnings({"FinalMethodInFinalClass","RedundantSuppression","UnnecessarilyQualifiedStaticUsage"})
	static final void dispatchDispatcher(@javax.annotation.Nonnull final com.exedio.cope.pattern.Dispatcher.Config config,@javax.annotation.Nonnull final com.exedio.cope.util.JobContext ctx)
	{
		AnItem.dispatcher.dispatch(AnItem.class,config,ctx);
	}

	/**
	 * Dispatch by {@link #dispatcher}.
	 */
	@com.exedio.cope.instrument.Generated // customize with @Wrapper(wrap="dispatch")
	@java.lang.SuppressWarnings({"FinalMethodInFinalClass","RedundantSuppression","UnnecessarilyQualifiedStaticUsage"})
	static final void dispatchDispatcher(@javax.annotation.Nonnull final com.exedio.cope.pattern.Dispatcher.Config config,@javax.annotation.Nonnull final java.lang.Runnable probe,@javax.annotation.Nonnull final com.exedio.cope.util.JobContext ctx)
	{
		AnItem.dispatcher.dispatch(AnItem.class,config,probe,ctx);
	}

	/**
	 * Returns, whether this item is yet to be dispatched by {@link #dispatcher}.
	 */
	@com.exedio.cope.instrument.Generated // customize with @Wrapper(wrap="isPending")
	@java.lang.SuppressWarnings({"FinalMethodInFinalClass","RedundantSuppression","UnnecessarilyQualifiedStaticUsage"})
	final boolean isDispatcherPending()
	{
		return AnItem.dispatcher.isPending(this);
	}

	/**
	 * Sets whether this item is yet to be dispatched by {@link #dispatcher}.
	 */
	@com.exedio.cope.instrument.Generated // customize with @Wrapper(wrap="setPending")
	@java.lang.SuppressWarnings({"FinalMethodInFinalClass","RedundantSuppression","UnnecessarilyQualifiedStaticUsage"})
	final void setDispatcherPending(final boolean pending)
	{
		AnItem.dispatcher.setPending(this,pending);
	}

	/**
	 * Returns, whether this item is allowed to be purged by {@link #dispatcher}.
	 */
	@com.exedio.cope.instrument.Generated // customize with @Wrapper(wrap="isNoPurge")
	@java.lang.SuppressWarnings({"FinalMethodInFinalClass","RedundantSuppression","UnnecessarilyQualifiedStaticUsage"})
	final boolean isDispatcherNoPurge()
	{
		return AnItem.dispatcher.isNoPurge(this);
	}

	/**
	 * Sets whether this item is allowed to be purged by {@link #dispatcher}.
	 */
	@com.exedio.cope.instrument.Generated // customize with @Wrapper(wrap="setNoPurge")
	@java.lang.SuppressWarnings({"FinalMethodInFinalClass","RedundantSuppression","UnnecessarilyQualifiedStaticUsage"})
	final void setDispatcherNoPurge(final boolean noPurge)
	{
		AnItem.dispatcher.setNoPurge(this,noPurge);
	}

	/**
	 * Returns the date, this item was last successfully dispatched by {@link #dispatcher}.
	 */
	@com.exedio.cope.instrument.Generated // customize with @Wrapper(wrap="getLastSuccessDate")
	@java.lang.SuppressWarnings({"FinalMethodInFinalClass","RedundantSuppression","UnnecessarilyQualifiedStaticUsage"})
	@javax.annotation.Nullable
	final java.util.Date getDispatcherLastSuccessDate()
	{
		return AnItem.dispatcher.getLastSuccessDate(this);
	}

	/**
	 * Returns the milliseconds, this item needed to be last successfully dispatched by {@link #dispatcher}.
	 */
	@com.exedio.cope.instrument.Generated // customize with @Wrapper(wrap="getLastSuccessElapsed")
	@java.lang.SuppressWarnings({"FinalMethodInFinalClass","RedundantSuppression","UnnecessarilyQualifiedStaticUsage"})
	@javax.annotation.Nullable
	final java.lang.Long getDispatcherLastSuccessElapsed()
	{
		return AnItem.dispatcher.getLastSuccessElapsed(this);
	}

	/**
	 * Returns the attempts to dispatch this item by {@link #dispatcher}.
	 */
	@com.exedio.cope.instrument.Generated // customize with @Wrapper(wrap="getRuns")
	@java.lang.SuppressWarnings({"FinalMethodInFinalClass","RedundantSuppression","UnnecessarilyQualifiedStaticUsage"})
	@javax.annotation.Nonnull
	final java.util.List<com.exedio.cope.pattern.Dispatcher.Run> getDispatcherRuns()
	{
		return AnItem.dispatcher.getRuns(this);
	}

	/**
	 * Returns the failed attempts to dispatch this item by {@link #dispatcher}.
	 */
	@com.exedio.cope.instrument.Generated // customize with @Wrapper(wrap="getFailures")
	@java.lang.SuppressWarnings({"FinalMethodInFinalClass","RedundantSuppression","UnnecessarilyQualifiedStaticUsage"})
	@javax.annotation.Nonnull
	final java.util.List<com.exedio.cope.pattern.Dispatcher.Run> getDispatcherFailures()
	{
		return AnItem.dispatcher.getFailures(this);
	}

	@com.exedio.cope.instrument.Generated // customize with @Wrapper(wrap="purge")
	@java.lang.SuppressWarnings({"FinalMethodInFinalClass","RedundantSuppression","UnnecessarilyQualifiedStaticUsage"})
	static final void purgeDispatcher(@javax.annotation.Nonnull final com.exedio.cope.pattern.DispatcherPurgeProperties properties,@javax.annotation.Nonnull final com.exedio.cope.util.JobContext ctx)
	{
		AnItem.dispatcher.purge(properties,ctx);
	}

	@com.exedio.cope.instrument.Generated // customize with @Wrapper(wrap="purge")
	@java.lang.SuppressWarnings({"FinalMethodInFinalClass","RedundantSuppression","UnnecessarilyQualifiedStaticUsage"})
	static final void purgeDispatcher(@javax.annotation.Nonnull final com.exedio.cope.pattern.DispatcherPurgeProperties properties,@javax.annotation.Nonnull final com.exedio.cope.Condition restriction,@javax.annotation.Nonnull final com.exedio.cope.util.JobContext ctx)
	{
		AnItem.dispatcher.purge(properties,restriction,ctx);
	}

	/**
	 * Returns the parent field of the run type of {@link #dispatcher}.
	 */
	@com.exedio.cope.instrument.Generated // customize with @Wrapper(wrap="RunParent")
	@java.lang.SuppressWarnings({"FinalMethodInFinalClass","RedundantSuppression","UnnecessarilyQualifiedStaticUsage"})
	@javax.annotation.Nonnull
	static final com.exedio.cope.ItemField<AnItem> dispatcherRunParent()
	{
		return AnItem.dispatcher.getRunParent(AnItem.class);
	}

	@com.exedio.cope.instrument.Generated
	@java.io.Serial
	private static final long serialVersionUID = 1L;

	/**
	 * The persistent type information for anItem.
	 */
	@com.exedio.cope.instrument.Generated // customize with @WrapperType(type=...)
	static final com.exedio.cope.Type<AnItem> TYPE = com.exedio.cope.TypesBound.newType(AnItem.class,AnItem::new);

	/**
	 * Activation constructor. Used for internal purposes only.
	 * @see com.exedio.cope.Item#Item(com.exedio.cope.ActivationParameters)
	 */
	@com.exedio.cope.instrument.Generated
	protected AnItem(final com.exedio.cope.ActivationParameters ap){super(ap);}
}
