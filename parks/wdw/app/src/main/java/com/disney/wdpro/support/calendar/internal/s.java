package com.disney.wdpro.support.calendar.internal;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes12.dex */
class s {
    static final int DAYS_IN_A_WEEK = 7;
    private final Calendar firstDayOfMonth;
    private final int offset;
    private final TimeZone timeZone;
    private final Calendar today;
    private final int total;

    s(Calendar calendar) {
        this.timeZone = calendar.getTimeZone();
        this.today = com.disney.wdpro.support.calendar.d.g(new GregorianCalendar(calendar.getTimeZone()));
        Calendar calendarG = com.disney.wdpro.support.calendar.d.g(new GregorianCalendar(calendar.getTimeZone()));
        this.firstDayOfMonth = calendarG;
        calendarG.set(calendar.get(1), calendar.get(2), 1);
        calendarG.setFirstDayOfWeek(calendar.getFirstDayOfWeek());
        int iAbs = Math.abs(calendarG.getFirstDayOfWeek() - calendarG.get(DAYS_IN_A_WEEK));
        this.total = e(iAbs + DAYS_IN_A_WEEK);
        this.offset = iAbs + 6;
    }

    static int d(Calendar calendar, Calendar calendar2) {
        if (!calendar2.before(calendar)) {
            return (((calendar2.get(1) - calendar.get(1)) * 12) + calendar2.get(2)) - calendar.get(2);
        }
        throw new IllegalArgumentException("fromDate: " + calendar.getTime() + " does not precede toDate: " + calendar2.getTime());
    }

    private int e(int i) {
        int actualMaximum = i + this.firstDayOfMonth.getActualMaximum(5);
        return ((actualMaximum / DAYS_IN_A_WEEK) + (actualMaximum % DAYS_IN_A_WEEK == 0 ? 0 : 1)) * DAYS_IN_A_WEEK;
    }

    private Calendar l(int i) {
        Calendar calendar = (Calendar) this.firstDayOfMonth.clone();
        int i2 = this.firstDayOfMonth.get(2);
        if (i(calendar)) {
            calendar.set(2, i2 - 1);
            calendar.set(5, calendar.getActualMaximum(5) - (this.offset - i));
            return calendar;
        }
        if (h(calendar)) {
            m(calendar, i2 + 1, (i - this.firstDayOfMonth.getActualMaximum(5)) + this.offset);
            return calendar;
        }
        m(calendar, i2, i - this.offset);
        return calendar;
    }

    private void m(Calendar calendar, int i, int i2) {
        calendar.set(2, i);
        calendar.set(5, i2);
    }

    Calendar a(int i) {
        return l(i);
    }

    int b(int i) {
        return this.offset + i;
    }

    Calendar c() {
        return this.firstDayOfMonth;
    }

    int f() {
        return this.total;
    }

    boolean g(Calendar calendar) {
        return calendar.before(this.today);
    }

    boolean h(Calendar calendar) {
        Calendar calendar2 = (Calendar) this.firstDayOfMonth.clone();
        calendar2.set(5, calendar2.getActualMaximum(5));
        return calendar.after(calendar2);
    }

    boolean i(Calendar calendar) {
        return calendar.before(this.firstDayOfMonth);
    }

    boolean j(Calendar calendar) {
        return calendar.equals(this.today);
    }

    void k(String[] strArr, String str, Locale locale) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, locale);
        simpleDateFormat.setTimeZone(this.timeZone);
        GregorianCalendar gregorianCalendar = new GregorianCalendar(this.timeZone);
        gregorianCalendar.set(DAYS_IN_A_WEEK, this.firstDayOfMonth.getFirstDayOfWeek());
        for (int i = 0; i < DAYS_IN_A_WEEK; i++) {
            strArr[i] = simpleDateFormat.format(gregorianCalendar.getTime());
            gregorianCalendar.add(DAYS_IN_A_WEEK, 1);
        }
    }
}
