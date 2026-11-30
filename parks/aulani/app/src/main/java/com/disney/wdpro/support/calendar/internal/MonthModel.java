package com.disney.wdpro.support.calendar.internal;

import com.disney.wdpro.support.calendar.DisneyCalendarUtils;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
class MonthModel {
    static final int DAYS_IN_A_WEEK = 7;
    private final Calendar firstDayOfMonth;
    private final int offset;
    private final TimeZone timeZone;
    private final Calendar today;
    private final int total;

    MonthModel(Calendar month) {
        this.timeZone = month.getTimeZone();
        this.today = DisneyCalendarUtils.sanitizeTime(new GregorianCalendar(month.getTimeZone()));
        Calendar calendarSanitizeTime = DisneyCalendarUtils.sanitizeTime(new GregorianCalendar(month.getTimeZone()));
        this.firstDayOfMonth = calendarSanitizeTime;
        calendarSanitizeTime.set(month.get(1), month.get(2), 1);
        calendarSanitizeTime.setFirstDayOfWeek(month.getFirstDayOfWeek());
        int iAbs = Math.abs(calendarSanitizeTime.getFirstDayOfWeek() - calendarSanitizeTime.get(7));
        this.total = getTotalDays(iAbs + 7);
        this.offset = iAbs + 6;
    }

    static int getMonthsSinceDate(Calendar fromDate, Calendar toDate) {
        if (toDate.before(fromDate)) {
            throw new IllegalArgumentException("fromDate: " + fromDate.getTime() + " does not precede toDate: " + toDate.getTime());
        }
        return (((toDate.get(1) - fromDate.get(1)) * 12) + toDate.get(2)) - fromDate.get(2);
    }

    void loadDayHeaders(String[] dayLabels, String dayHeaderFormat, Locale locale) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(dayHeaderFormat, locale);
        simpleDateFormat.setTimeZone(this.timeZone);
        GregorianCalendar gregorianCalendar = new GregorianCalendar(this.timeZone);
        gregorianCalendar.set(7, this.firstDayOfMonth.getFirstDayOfWeek());
        for (int i = 0; i < 7; i++) {
            dayLabels[i] = simpleDateFormat.format(gregorianCalendar.getTime());
            gregorianCalendar.add(7, 1);
        }
    }

    private int getTotalDays(int offset) {
        int actualMaximum = offset + this.firstDayOfMonth.getActualMaximum(5);
        return ((actualMaximum / 7) + (actualMaximum % 7 == 0 ? 0 : 1)) * 7;
    }

    private Calendar updateDate(int position) {
        Calendar calendar = (Calendar) this.firstDayOfMonth.clone();
        int i = this.firstDayOfMonth.get(2);
        if (isDateFromPreviousMonth(calendar)) {
            calendar.set(2, i - 1);
            calendar.set(5, calendar.getActualMaximum(5) - (this.offset - position));
            return calendar;
        }
        if (isDateFromNextMonth(calendar)) {
            updateDates(calendar, i + 1, (position - this.firstDayOfMonth.getActualMaximum(5)) + this.offset);
            return calendar;
        }
        updateDates(calendar, i, position - this.offset);
        return calendar;
    }

    private void updateDates(Calendar date, int month, int day) {
        date.set(2, month);
        date.set(5, day);
    }

    boolean isDateFromPreviousMonth(Calendar date) {
        return date.before(this.firstDayOfMonth);
    }

    boolean isDateFromNextMonth(Calendar date) {
        Calendar calendar = (Calendar) this.firstDayOfMonth.clone();
        calendar.set(5, calendar.getActualMaximum(5));
        return date.after(calendar);
    }

    boolean isDateBeforeToday(Calendar date) {
        return date.before(this.today);
    }

    int getTotalDaysShown() {
        return this.total;
    }

    Calendar getDate(int position) {
        return updateDate(position);
    }

    int getDayOfMonthPosition(int dayOfMonth) {
        return this.offset + dayOfMonth;
    }

    Calendar getFirstDayOfMonth() {
        return this.firstDayOfMonth;
    }

    boolean isDateToday(Calendar date) {
        return date.equals(this.today);
    }
}
