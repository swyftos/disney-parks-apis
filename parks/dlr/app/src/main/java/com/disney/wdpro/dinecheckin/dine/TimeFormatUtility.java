package com.disney.wdpro.dinecheckin.dine;

import android.content.Context;
import com.disney.wdpro.commons.x;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class TimeFormatUtility {
    private static final long DAY_IN_MILLIS = 86400000;
    private static final String DEFAULT_TIME_FORMAT = "h:mm aaa";
    private static final String FULL_DAY_NAME = "EEEE";
    private static final String PULL_TO_REFRESH_FORMAT = "MMM d, yyyy 'at' HH:mm a";
    private static final String SERVICE_YEAR_MONTH_DAY_WITH_SLASH = "yyyy/MM/dd";
    private static final String SHORT_DAY_NAME = "EEE";
    private static final String SHORT_MONTH_DAY_YEAR = "MMM d, yyyy";
    private static final String TODAY = "Today";
    private static final String TOMORROW = "Tomorrow";
    private static final String TWENTY_FOUR_HOURS_FORMAT = "HH:mm";

    private TimeFormatUtility() {
    }

    public static Calendar convertToCalendar(x xVar, Date date) {
        Calendar calendarI = xVar.i();
        calendarI.setTime(date);
        return calendarI;
    }

    public static SimpleDateFormat getDefaultTimeFormatter(x xVar) {
        return xVar.b(DEFAULT_TIME_FORMAT);
    }

    public static SimpleDateFormat getFullDayNameFormatter(x xVar) {
        return xVar.b(FULL_DAY_NAME);
    }

    private static String getPresentationDay(x xVar, Date date, DateFormat dateFormat) {
        if (xVar.L(date.getTime())) {
            return TODAY;
        }
        return isTomorrow(xVar, date) ? TOMORROW : dateFormat.format(date);
    }

    public static String getPresentationDayFullName(x xVar, Date date) {
        return getPresentationDay(xVar, date, getFullDayNameFormatter(xVar));
    }

    public static String getPresentationShortDayName(x xVar, Date date) {
        return getPresentationDay(xVar, date, getShortDayNameFormatter(xVar));
    }

    public static SimpleDateFormat getPtrTimeFormat() {
        return new SimpleDateFormat(PULL_TO_REFRESH_FORMAT, Locale.US);
    }

    public static SimpleDateFormat getServiceDateWithSlashFormatter(x xVar) {
        return xVar.b("yyyy/MM/dd");
    }

    public static SimpleDateFormat getShortDayNameFormatter(x xVar) {
        return xVar.b(SHORT_DAY_NAME);
    }

    public static SimpleDateFormat getShortMonthDateFormatter(x xVar) {
        return xVar.b(SHORT_MONTH_DAY_YEAR);
    }

    public static SimpleDateFormat getShortTimeFormatterBasedOnSystemSettings(Context context, x xVar) {
        return android.text.format.DateFormat.is24HourFormat(context) ? xVar.b(TWENTY_FOUR_HOURS_FORMAT) : xVar.C();
    }

    public static SimpleDateFormat getShortTwentyFourHoursTimeFormatter(x xVar) {
        return xVar.b(TWENTY_FOUR_HOURS_FORMAT);
    }

    public static boolean isLessThanADay(x xVar, Date date) {
        return Math.abs(date.getTime() - xVar.i().getTime().getTime()) < DAY_IN_MILLIS;
    }

    public static boolean isTomorrow(x xVar, Date date) {
        if (date != null) {
            Calendar calendarI = xVar.i();
            calendarI.add(5, 1);
            Calendar calendarI2 = xVar.i();
            calendarI2.setTime(date);
            if (calendarI.get(1) == calendarI2.get(1) && calendarI.get(6) == calendarI2.get(6)) {
                return true;
            }
        }
        return false;
    }

    public static Date parse(SimpleDateFormat simpleDateFormat, String str) {
        try {
            return simpleDateFormat.parse(str);
        } catch (ParseException e) {
            throw new IllegalArgumentException(e);
        }
    }
}
