package com.disney.wdpro.ticketcommerce.util;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticketcommerce.mvp.models.CalendarDate;
import com.google.common.base.s;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.OffsetDateTime;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes28.dex */
public final class CalendarUtils {
    public static final int ADD_MONTH = 1;
    public static final String DATE_FORMAT = "MMMM dd, yyyy";
    public static final String DATE_MONTH_PATTERN = "MMM d, yyyy";
    public static final String DATE_PATTERN = "EEE, MMM d, yyyy";
    public static final String DATE_PATTERN_CALENDAR_TRAY = "EEE, MMM d, yyyy";
    public static final String DATE_PATTERN_HUB = "EEE, MMM d, yyyy";
    private static final int DAY_IN_MILLIS = 86400000;
    public static final int DECREASE_MONTH = -1;
    private static final int DEFAULT_MAX_CALENDAR_END_DATE_MONTH_WINDOW = 12;
    public static final String MONTH_PATTERN = "yyyyMM";
    public static final String SERVICE_YEAR_DAY_MONTH = "yyyy-MM-dd";
    public static final String ZULU_TIME_FORMATTER = "yyyy-MM-dd'T'HH:mm:ss'Z'";

    private CalendarUtils() {
    }

    public static String formatDate(String str, x xVar) throws ParseException {
        return new SimpleDateFormat("EEE, MMM d, yyyy").format(new SimpleDateFormat("yyyy-MM-dd").parse(str));
    }

    public static Calendar getCalendar(x xVar) {
        return isSameDate(Calendar.getInstance(), xVar.i()) ? Calendar.getInstance() : xVar.i();
    }

    public static int getCalendarWindow(Date date, Date date2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.set(11, 1);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(date2);
        calendar2.set(11, 0);
        calendar2.set(12, 0);
        calendar2.set(13, 0);
        calendar2.set(14, 0);
        return (int) TimeUnit.DAYS.convert(calendar.getTimeInMillis() - calendar2.getTimeInMillis(), TimeUnit.MILLISECONDS);
    }

    public static Calendar getDefaultMaxCalendarDate(Calendar calendar) {
        Calendar calendar2 = (Calendar) calendar.clone();
        calendar2.add(2, 12);
        calendar2.set(5, calendar2.getActualMaximum(5));
        return calendar2;
    }

    public static Calendar getNowTrimedCalendar(x xVar) {
        if (!isSameDate(Calendar.getInstance(), xVar.i())) {
            return xVar.x();
        }
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar;
    }

    public static int getNumDaysBetween(Date date, Date date2) {
        return (int) ((date.getTime() - date2.getTime()) / 86400000);
    }

    public static Calendar getStartDate(List<CalendarDate> list) {
        Calendar calendar = null;
        for (CalendarDate calendarDate : list) {
            if (calendar == null) {
                calendar = Calendar.getInstance();
                calendar.setTime(calendarDate.getCurrentDate());
            }
            if (calendarDate.getCurrentDate().before(calendar.getTime())) {
                calendar.setTime(calendarDate.getCurrentDate());
            }
        }
        return calendar;
    }

    public static boolean isSameDate(Calendar calendar, Calendar calendar2) {
        return calendar.get(2) == calendar2.get(2) && calendar.get(5) == calendar2.get(5) && calendar.get(1) == calendar2.get(1);
    }

    public static boolean isSameDay(Date date, Date date2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(date2);
        return calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6);
    }

    public static boolean isSameMonth(Calendar calendar, Calendar calendar2) {
        return calendar.get(2) == calendar2.get(2) && calendar.get(1) == calendar2.get(1);
    }

    public static Date trimTime(Date date, TimeZone timeZone) {
        s.s(date);
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance(timeZone);
        calendar2.setTime(date);
        calendar.set(1, calendar2.get(1));
        calendar.set(2, calendar2.get(2));
        calendar.set(5, calendar2.get(5));
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTime();
    }

    public static String trimTime(String str) {
        if (str == null) {
            return null;
        }
        return OffsetDateTime.parse(str).toLocalDate().toString();
    }
}
