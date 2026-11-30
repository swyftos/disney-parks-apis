package com.disney.wdpro.commons;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicates;
import com.google.common.collect.FluentIterable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class Time {
    private static final String DEFAULT_TIME_FORMAT = "hh:mm aaa";
    private static final String DISPLAY_DATE_PATTERN = "EEEE, MMM d";
    private static final String DISPLAY_SHORT_DATE_PATTERN = "EEE MMM dd";
    private static final String FULL_LONG_DATE_TIME_FORMAT = "EEEE, MMMM dd, yyyy h:mm:aa";
    private static final String FULL_LONG_TIME_FORMAT = "EEEE, MMMM dd, yyyy";
    private static final String FULL_LONG_TIME_ZULU_FORMAT = "EEE, d MMM yyyy z";
    private static final int HOURS_DAY = 24;
    private static final int HOUR_OF_DAY = 1;
    private static final int LAST_DAY_WEEK = 6;
    private static final String LAST_UPDATED_FORMAT_DATE = "MMM d";
    private static final String LONG_DATE_FORMAT = "EEE, MMM d, yyyy";
    private static final String LONG_DATE_TIME_FORMAT = "MM/dd/yyyy HH:mm:ss";
    private static final String LONG_DAY = "EEE,";
    private static final String MED_DATE_FORMAT = "EEEE, MMMM d";
    private static final int MILLISECOND = 4;
    private static final long MILLIS_SECONDS = 1000;
    private static final int MINUTE = 2;
    private static final int MINUTES_HOUR = 60;
    public static final String MM_DD_YYYY = "MM/dd/yyyy";
    private static final String MONTH_DAY = "MMMM d";
    private static final String MONTH_DAY_YEAR = "MMMM d, yyyy";
    public static final long NO_EXPIRE = 0;
    private static final String RESERVATION_DINING_TIME_FORMAT = "yyyy-MM-dd'T'HH:mm:ss";
    private static final int SECOND = 3;
    private static final int SECONDS_MINUTES = 60;
    private static final String SERVICE_TIME = "HH:mm:ss";
    private static final String SERVICE_YEAR_DAY_MONTH = "yyyy-MM-dd";
    private static final String SF_TIMESTAMP = "yyyy-MM-dd'T'HH:mm:ss'Z'";
    private static final String SHORT_DATE_PATTERN = "MMM dd";
    private static final String SHORT_TIME = "h:mm a";
    private static final String SHORT_TIME_2_HOUR_DIGIT = "hh:mm a";
    private static final String TICKET_DISPLAY_TARGET_FORMAT = "MMM dd, yyyy";
    private final Locale locale;
    private final TimeZone timezone;

    public static long seconds(long j) {
        return j * 1000;
    }

    public Time() {
        this.timezone = TimeZone.getDefault();
        this.locale = Locale.getDefault();
    }

    public Time(TimeZone timeZone) {
        this.timezone = timeZone;
        this.locale = Locale.getDefault();
    }

    public Time(Locale locale) {
        this.timezone = TimeZone.getDefault();
        this.locale = locale;
    }

    public Time(TimeZone timeZone, Locale locale) {
        this.timezone = timeZone;
        this.locale = locale;
    }

    public TimeZone getTimeZone() {
        return this.timezone;
    }

    public Locale getLocale() {
        return this.locale;
    }

    public static String formatDate(String str, SimpleDateFormat simpleDateFormat, SimpleDateFormat simpleDateFormat2) {
        Preconditions.checkNotNull(str);
        try {
            return simpleDateFormat2.format(simpleDateFormat.parse(str));
        } catch (ParseException unused) {
            return str;
        }
    }

    public String formatDate(Date date, String str) {
        return createFormatter(str).format(date);
    }

    public SimpleDateFormat getDefaultFormatter() {
        return getFullDateFormatter();
    }

    public SimpleDateFormat getFullDateFormatter() {
        return createFormatter(MONTH_DAY_YEAR);
    }

    public SimpleDateFormat getShortTimeFormatter() {
        return createFormatter(SHORT_TIME);
    }

    public SimpleDateFormat getShortTimeWith2HourDigitFormatter() {
        return createFormatter(SHORT_TIME_2_HOUR_DIGIT);
    }

    public SimpleDateFormat getShortDateFormatter() {
        return createFormatter(MONTH_DAY);
    }

    public SimpleDateFormat getLongDayFormatter() {
        return createFormatter(LONG_DAY);
    }

    public SimpleDateFormat getMedDateFormatter() {
        return createFormatter(MED_DATE_FORMAT);
    }

    public SimpleDateFormat getServiceDateFormatter() {
        return createFormatter(SERVICE_YEAR_DAY_MONTH);
    }

    public SimpleDateFormat getServiceTimeFormatter() {
        return createFormatter(SERVICE_TIME);
    }

    public SimpleDateFormat getDefaultTimeFormatter() {
        return createFormatter(DEFAULT_TIME_FORMAT);
    }

    public SimpleDateFormat getLongTimeFormatter() {
        return createFormatter(LONG_DATE_FORMAT);
    }

    public SimpleDateFormat getFullLongTimeFormatter() {
        return createFormatter(FULL_LONG_TIME_FORMAT);
    }

    public SimpleDateFormat getFullLongTimeWithTimezoneFormatter() {
        return createFormatter(FULL_LONG_TIME_ZULU_FORMAT);
    }

    public SimpleDateFormat getZuluFormatter() {
        return createFormatter(SF_TIMESTAMP);
    }

    public SimpleDateFormat getLongDateTimeFormatter() {
        return createFormatter(LONG_DATE_TIME_FORMAT);
    }

    public SimpleDateFormat getLastUpdatedDateFormatter() {
        return createFormatter(LAST_UPDATED_FORMAT_DATE);
    }

    public SimpleDateFormat getDisplayDateFormatter() {
        return createFormatter(DISPLAY_DATE_PATTERN);
    }

    public SimpleDateFormat getDisplayShortDateFormatter() {
        return createFormatter(DISPLAY_SHORT_DATE_PATTERN);
    }

    public SimpleDateFormat getTicketTargetFormatter() {
        return createFormatter(TICKET_DISPLAY_TARGET_FORMAT);
    }

    public SimpleDateFormat getFullLongDateTimeFormatter() {
        return createFormatter(FULL_LONG_DATE_TIME_FORMAT);
    }

    public SimpleDateFormat getDiningReservationTimeFormatter() {
        return createFormatter("yyyy-MM-dd'T'HH:mm:ss");
    }

    public String getShortDate(Date date) {
        return createFormatter(SHORT_DATE_PATTERN).format(date);
    }

    public SimpleDateFormat createFormatter(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, this.locale);
        simpleDateFormat.setTimeZone(this.timezone);
        return simpleDateFormat;
    }

    public static SimpleDateFormat getGMTServiceDateFormatter() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(SERVICE_YEAR_DAY_MONTH, Locale.getDefault());
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return simpleDateFormat;
    }

    public int getMinuteOfDay(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        return (calendar.get(11) * 60) + calendar.get(12);
    }

    public static long days(int i) {
        return hours(i * HOURS_DAY);
    }

    public static long hours(int i) {
        return minutes(i * 60);
    }

    public static long minutes(int i) {
        return seconds(i * 60);
    }

    public static Date getNow() {
        return new Date();
    }

    public Date getNowTrimed() {
        return getNowTrimedCalendar().getTime();
    }

    public Calendar getNowTrimedCalendar() {
        Calendar calendar = Calendar.getInstance(this.timezone);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar;
    }

    public Calendar getCalendar() {
        return Calendar.getInstance(this.timezone);
    }

    public Date getDate(long j) {
        Calendar calendar = Calendar.getInstance(this.timezone);
        calendar.setTimeInMillis(j);
        return calendar.getTime();
    }

    public Date roundToMinutes(long j, int i) {
        Calendar calendar = getCalendar();
        calendar.setTime(new Date(j));
        int i2 = calendar.get(12) % i;
        calendar.add(12, i2 <= 10 ? i - i2 : i + (i - i2));
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTime();
    }

    public long roundToCloserHour(long j) {
        Calendar calendar = getCalendar();
        calendar.setTimeInMillis(j);
        calendar.add(11, 1);
        calendar.set(12, 0);
        return calendar.getTimeInMillis();
    }

    public boolean isSameDay(Date date, Date date2) {
        if (date != null && date2 != null) {
            return isSameDay(date.getTime(), date2.getTime());
        }
        return Objects.equals(date, date2);
    }

    public boolean isSameDay(long j, long j2) {
        Calendar calendar = getCalendar();
        calendar.setTimeInMillis(j);
        Calendar calendar2 = getCalendar();
        calendar2.setTimeInMillis(j2);
        return calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6);
    }

    public Date addToDate(Date date, int i, int i2) {
        Preconditions.checkNotNull(date);
        Calendar calendar = getCalendar();
        calendar.setTime(date);
        calendar.add(i, i2);
        return calendar.getTime();
    }

    public Date trimTime(Date date) {
        Preconditions.checkNotNull(date);
        Calendar calendar = getCalendar();
        Calendar calendar2 = getCalendar();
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

    public Calendar trimTime(Calendar calendar) {
        Preconditions.checkNotNull(calendar);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar;
    }

    public Date trimToHourAndMinute(Date date) {
        Calendar calendar = getCalendar();
        calendar.setTime(date);
        calendar.set(1, 0);
        calendar.set(2, 0);
        calendar.set(5, 1);
        return calendar.getTime();
    }

    public int daysBetween(Date date, Date date2) {
        Calendar calendar = getCalendar();
        Calendar calendar2 = getCalendar();
        calendar.setTime(date);
        calendar2.setTime(date2);
        return daysBetween(calendar, calendar2);
    }

    private int daysBetween(Calendar calendar, Calendar calendar2) {
        int i;
        boolean zBefore = calendar.before(calendar2);
        int i2 = zBefore ? 1 : -1;
        Calendar calendar3 = (Calendar) calendar.clone();
        int i3 = 0;
        int i4 = 4;
        while (true) {
            if (!(zBefore && calendar3.before(calendar2)) && (zBefore || !calendar2.before(calendar3))) {
                break;
            }
            if (i4 == 1) {
                i = 11;
            } else if (i4 == 2) {
                i = 12;
            } else if (i4 != 3) {
                i = i4 != 4 ? 5 : 14;
            } else {
                i = 13;
            }
            int i5 = calendar3.get(5);
            calendar3.add(i, i2);
            int i6 = calendar3.get(5);
            if (i5 == i6 && calendar3.get(i) == calendar2.get(i)) {
                i4--;
            }
            if (i5 != i6) {
                i3 += i2;
            }
        }
        return i3;
    }

    public static Calendar getFirstDayOfWeek(Calendar calendar) {
        Calendar calendar2 = (Calendar) calendar.clone();
        calendar2.set(7, calendar2.getFirstDayOfWeek());
        return calendar2;
    }

    public static Calendar getLastDayOfWeek(Calendar calendar) {
        Calendar firstDayOfWeek = getFirstDayOfWeek(calendar);
        firstDayOfWeek.add(5, 6);
        return firstDayOfWeek;
    }

    public int getDayOfTheWeek(Date date) {
        if (date == null) {
            return 0;
        }
        Calendar calendar = getCalendar();
        calendar.setTime(date);
        return calendar.get(7);
    }

    public boolean isToday(long j) {
        return isSameDay(j, getNow().getTime());
    }

    public boolean isYesterday(long j) {
        Calendar calendar = getCalendar();
        calendar.add(5, -1);
        return isSameDay(j, calendar.getTime().getTime());
    }

    public boolean isTomorrow(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, 1);
        return isSameDay(j, calendar.getTime().getTime());
    }

    public int getNumberOfDifferentDays(List<Date> list) {
        if (list == null) {
            return 0;
        }
        final Calendar calendar = getCalendar();
        return FluentIterable.from(list).filter(Predicates.notNull()).index(new Function<Date, String>() { // from class: com.disney.wdpro.commons.Time.1
            public String apply(Date date) {
                calendar.setTime(date);
                return new StringBuilder().append(calendar.get(1)).append(calendar.get(6)).toString();
            }
        }).keySet().size();
    }
}
