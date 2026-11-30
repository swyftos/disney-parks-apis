package com.disney.wdpro.dine.model;

import android.content.Context;
import com.disney.wdpro.commons.x;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Calendar;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public interface DineTime extends Serializable {

    @Retention(RetentionPolicy.SOURCE)
    public @interface TimeType {
        public static final int MEAL_PERIOD = 0;
        public static final int NOW = 2;
        public static final int TIME_INTERVAL = 1;
    }

    Calendar getCalendarTime();

    String getFormattedTime(Context context, x xVar);

    int getHourOfDay();

    int getMinutes();

    int getTimeType();

    String getTimeTypeValue(x xVar);

    boolean isValidAtTime(Calendar calendar);
}
