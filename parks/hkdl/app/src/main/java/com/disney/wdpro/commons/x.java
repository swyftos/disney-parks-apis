package com.disney.wdpro.commons;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class x {
    private final Locale locale;
    private final TimeZone timezone;

    public x() {
        this.timezone = TimeZone.getDefault();
        this.locale = Locale.getDefault();
    }

    public static long B(int i) {
        return C(i * 60);
    }

    public static long C(long j) {
        return j * 1000;
    }

    private int d(Calendar calendar, Calendar calendar2) {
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

    public static String f(String str, SimpleDateFormat simpleDateFormat, SimpleDateFormat simpleDateFormat2) {
        com.google.common.base.p.s(str);
        try {
            return simpleDateFormat2.format(simpleDateFormat.parse(str));
        } catch (ParseException unused) {
            return str;
        }
    }

    public static Date n() {
        return new Date();
    }

    public static long w(int i) {
        return B(i * 60);
    }

    public boolean A(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, 1);
        return x(j, calendar.getTime().getTime());
    }

    public Date D(Date date) {
        com.google.common.base.p.s(date);
        Calendar calendarH = h();
        Calendar calendarH2 = h();
        calendarH2.setTime(date);
        calendarH.set(1, calendarH2.get(1));
        calendarH.set(2, calendarH2.get(2));
        calendarH.set(5, calendarH2.get(5));
        calendarH.set(11, 0);
        calendarH.set(12, 0);
        calendarH.set(13, 0);
        calendarH.set(14, 0);
        return calendarH.getTime();
    }

    public Date E(Date date) {
        Calendar calendarH = h();
        calendarH.setTime(date);
        calendarH.set(1, 0);
        calendarH.set(2, 0);
        calendarH.set(5, 1);
        return calendarH.getTime();
    }

    public Date a(Date date, int i, int i2) {
        com.google.common.base.p.s(date);
        Calendar calendarH = h();
        calendarH.setTime(date);
        calendarH.add(i, i2);
        return calendarH.getTime();
    }

    public SimpleDateFormat b(String str) {
        return c(str, this.locale);
    }

    public SimpleDateFormat c(String str, Locale locale) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, locale);
        simpleDateFormat.setTimeZone(this.timezone);
        return simpleDateFormat;
    }

    public int e(Date date, Date date2) {
        Calendar calendarH = h();
        Calendar calendarH2 = h();
        calendarH.setTime(date);
        calendarH2.setTime(date2);
        return d(calendarH, calendarH2);
    }

    public String g(Date date, String str) {
        return b(str).format(date);
    }

    public Calendar h() {
        return Calendar.getInstance(this.timezone);
    }

    public Date i(long j) {
        Calendar calendar = Calendar.getInstance(this.timezone);
        calendar.setTimeInMillis(j);
        return calendar.getTime();
    }

    public SimpleDateFormat j() {
        return b("MMMM d, yyyy");
    }

    public SimpleDateFormat k() {
        return b("EEE, d MMM yyyy z");
    }

    public Locale l() {
        return this.locale;
    }

    public int m(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        return (calendar.get(11) * 60) + calendar.get(12);
    }

    public Date o() {
        return p().getTime();
    }

    public Calendar p() {
        Calendar calendar = Calendar.getInstance(this.timezone);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar;
    }

    public SimpleDateFormat q() {
        return b("yyyy-MM-dd");
    }

    public SimpleDateFormat r() {
        return b("HH:mm:ss");
    }

    public SimpleDateFormat s() {
        return b("h:mm a");
    }

    public TimeZone t() {
        return this.timezone;
    }

    public SimpleDateFormat u() {
        return b("yyyy-MM-dd'T'HH:mm:ss'Z'");
    }

    public SimpleDateFormat v() {
        return b("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
    }

    public boolean x(long j, long j2) {
        Calendar calendarH = h();
        calendarH.setTimeInMillis(j);
        Calendar calendarH2 = h();
        calendarH2.setTimeInMillis(j2);
        return calendarH.get(1) == calendarH2.get(1) && calendarH.get(6) == calendarH2.get(6);
    }

    public boolean y(Date date, Date date2) {
        return (date == null || date2 == null) ? Objects.equals(date, date2) : x(date.getTime(), date2.getTime());
    }

    public boolean z(long j) {
        return x(j, n().getTime());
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
