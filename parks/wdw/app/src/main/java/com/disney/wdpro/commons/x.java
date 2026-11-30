package com.disney.wdpro.commons;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes35.dex */
public class x {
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
    public static final String SF_TIMESTAMP_MILLIS = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'";
    private static final String SHORT_DATE_PATTERN = "MMM dd";
    private static final String SHORT_TIME = "h:mm a";
    private static final String SHORT_TIME_2_HOUR_DIGIT = "hh:mm a";
    private static final String TICKET_DISPLAY_TARGET_FORMAT = "MMM dd, yyyy";
    private final Locale locale;
    private final TimeZone timezone;

    public x() {
        this.timezone = TimeZone.getDefault();
        this.locale = Locale.getDefault();
    }

    public static long I(int i) {
        return N(i * 60);
    }

    public static long N(int i) {
        return P(i * 60);
    }

    public static long P(long j) {
        return j * MILLIS_SECONDS;
    }

    public static long d(int i) {
        return I(i * 24);
    }

    private int e(Calendar calendar, Calendar calendar2) {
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

    public static String g(String str, SimpleDateFormat simpleDateFormat, SimpleDateFormat simpleDateFormat2) {
        com.google.common.base.s.s(str);
        try {
            return simpleDateFormat2.format(simpleDateFormat.parse(str));
        } catch (ParseException unused) {
            return str;
        }
    }

    public static Date v() {
        return new Date();
    }

    public String A(Date date) {
        return b(SHORT_DATE_PATTERN).format(date);
    }

    public SimpleDateFormat B() {
        return b(MONTH_DAY);
    }

    public SimpleDateFormat C() {
        return b(SHORT_TIME);
    }

    public SimpleDateFormat D() {
        return b(SHORT_TIME_2_HOUR_DIGIT);
    }

    public SimpleDateFormat E() {
        return b(TICKET_DISPLAY_TARGET_FORMAT);
    }

    public TimeZone F() {
        return this.timezone;
    }

    public SimpleDateFormat G() {
        return b("yyyy-MM-dd'T'HH:mm:ss'Z'");
    }

    public SimpleDateFormat H() {
        return b(SF_TIMESTAMP_MILLIS);
    }

    public boolean J(long j, long j2) {
        Calendar calendarI = i();
        calendarI.setTimeInMillis(j);
        Calendar calendarI2 = i();
        calendarI2.setTimeInMillis(j2);
        return calendarI.get(1) == calendarI2.get(1) && calendarI.get(6) == calendarI2.get(6);
    }

    public boolean K(Date date, Date date2) {
        return (date == null || date2 == null) ? Objects.equals(date, date2) : J(date.getTime(), date2.getTime());
    }

    public boolean L(long j) {
        return J(j, v().getTime());
    }

    public boolean M(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, 1);
        return J(j, calendar.getTime().getTime());
    }

    public Date O(long j, int i) {
        Calendar calendarI = i();
        calendarI.setTime(new Date(j));
        int i2 = calendarI.get(12) % i;
        calendarI.add(12, i2 <= 10 ? i - i2 : i + (i - i2));
        calendarI.set(13, 0);
        calendarI.set(14, 0);
        return calendarI.getTime();
    }

    public Calendar Q(Calendar calendar) {
        com.google.common.base.s.s(calendar);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar;
    }

    public Date R(Date date) {
        com.google.common.base.s.s(date);
        Calendar calendarI = i();
        Calendar calendarI2 = i();
        calendarI2.setTime(date);
        calendarI.set(1, calendarI2.get(1));
        calendarI.set(2, calendarI2.get(2));
        calendarI.set(5, calendarI2.get(5));
        calendarI.set(11, 0);
        calendarI.set(12, 0);
        calendarI.set(13, 0);
        calendarI.set(14, 0);
        return calendarI.getTime();
    }

    public Date S(Date date) {
        Calendar calendarI = i();
        calendarI.setTime(date);
        calendarI.set(1, 0);
        calendarI.set(2, 0);
        calendarI.set(5, 1);
        return calendarI.getTime();
    }

    public Date a(Date date, int i, int i2) {
        com.google.common.base.s.s(date);
        Calendar calendarI = i();
        calendarI.setTime(date);
        calendarI.add(i, i2);
        return calendarI.getTime();
    }

    public SimpleDateFormat b(String str) {
        return c(str, this.locale);
    }

    public SimpleDateFormat c(String str, Locale locale) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, locale);
        simpleDateFormat.setTimeZone(this.timezone);
        return simpleDateFormat;
    }

    public int f(Date date, Date date2) {
        Calendar calendarI = i();
        Calendar calendarI2 = i();
        calendarI.setTime(date);
        calendarI2.setTime(date2);
        return e(calendarI, calendarI2);
    }

    public String h(Date date, String str) {
        return b(str).format(date);
    }

    public Calendar i() {
        return Calendar.getInstance(this.timezone);
    }

    public Date j(long j) {
        Calendar calendar = Calendar.getInstance(this.timezone);
        calendar.setTimeInMillis(j);
        return calendar.getTime();
    }

    public SimpleDateFormat k() {
        return n();
    }

    public SimpleDateFormat l() {
        return b(DEFAULT_TIME_FORMAT);
    }

    public SimpleDateFormat m() {
        return b(RESERVATION_DINING_TIME_FORMAT);
    }

    public SimpleDateFormat n() {
        return b(MONTH_DAY_YEAR);
    }

    public SimpleDateFormat o() {
        return b(FULL_LONG_TIME_FORMAT);
    }

    public SimpleDateFormat p() {
        return b(FULL_LONG_TIME_ZULU_FORMAT);
    }

    public SimpleDateFormat q() {
        return b(LAST_UPDATED_FORMAT_DATE);
    }

    public Locale r() {
        return this.locale;
    }

    public SimpleDateFormat s() {
        return b("EEE, MMM d, yyyy");
    }

    public SimpleDateFormat t() {
        return b(MED_DATE_FORMAT);
    }

    public int u(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        return (calendar.get(11) * 60) + calendar.get(12);
    }

    public Date w() {
        return x().getTime();
    }

    public Calendar x() {
        Calendar calendar = Calendar.getInstance(this.timezone);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar;
    }

    public SimpleDateFormat y() {
        return b("yyyy-MM-dd");
    }

    public SimpleDateFormat z() {
        return b(SERVICE_TIME);
    }

    public x(TimeZone timeZone) {
        this.timezone = timeZone;
        this.locale = Locale.getDefault();
    }

    public x(TimeZone timeZone, Locale locale) {
        this.timezone = timeZone;
        this.locale = locale;
    }
}
