package com.disney.wdpro.support.calendar;

import android.content.Context;
import android.util.TypedValue;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import com.disney.wdpro.support.calendar.model.DateRange;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class DisneyCalendarUtils {
    public static final int NO_RESOURCE = -1;

    private DisneyCalendarUtils() {
        throw new IllegalStateException("Utility class");
    }

    public static boolean isTheSameDay(Calendar date, Calendar otherDate) {
        return date != null && otherDate != null && date.get(1) == otherDate.get(1) && date.get(2) == otherDate.get(2) && date.get(5) == otherDate.get(5);
    }

    public static boolean isDateInRange(DateRange dateRange, Calendar date) {
        Calendar calendarSanitizeTime = sanitizeTime(date);
        Calendar calendarSanitizeTime2 = sanitizeTime(dateRange.getStart());
        Calendar calendarSanitizeTime3 = sanitizeTime(dateRange.getEnd());
        if (calendarSanitizeTime2.before(calendarSanitizeTime) || calendarSanitizeTime2.getTime().equals(calendarSanitizeTime.getTime())) {
            return calendarSanitizeTime3.after(calendarSanitizeTime) || calendarSanitizeTime3.equals(calendarSanitizeTime);
        }
        return false;
    }

    public static Calendar sanitizeTime(Calendar date) {
        Calendar calendar = (Calendar) date.clone();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar;
    }

    public static Calendar sanitizeDate(Calendar date, TimeZone timeZone, int firstDayOfWeek) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(timeZone);
        gregorianCalendar.setFirstDayOfWeek(firstDayOfWeek);
        gregorianCalendar.set(date.get(1), date.get(2), date.get(5));
        return sanitizeTime(gregorianCalendar);
    }

    public static int calculateDaysBetween(Calendar startDate, Calendar endDate) {
        Calendar calendar = (Calendar) startDate.clone();
        Calendar calendar2 = (Calendar) endDate.clone();
        if (calendar2.get(1) == calendar.get(1)) {
            return Math.abs(calendar2.get(6) - calendar.get(6));
        }
        if (calendar.get(1) <= calendar2.get(1)) {
            calendar2 = calendar;
            calendar = calendar2;
        }
        int i = calendar.get(6);
        int actualMaximum = 0;
        while (calendar.get(1) > calendar2.get(1)) {
            calendar.add(1, -1);
            actualMaximum += calendar.getActualMaximum(6);
        }
        return (actualMaximum - calendar2.get(6)) + i;
    }

    public static ContentDescriptionBuilder getDateSuffix(ContentDescriptionBuilder builder, boolean selectable, boolean isSelected) {
        int i;
        int i2;
        if (selectable) {
            i = R.string.accessibility_button_suffix;
            i2 = R.string.calendar_accessibility_hint_date_selectable;
            if (isSelected) {
                builder.appendWithSeparator(R.string.accessibility_selected);
            }
        } else {
            i = R.string.accessibility_disabled;
            i2 = R.string.calendar_accessibility_hint_date_disabled;
        }
        builder.appendWithSeparator(i);
        builder.append(i2, R.string.accessibility_hint_separator);
        return builder;
    }

    public static boolean isColorResource(Context context, int resource) {
        if (resource == -1) {
            return true;
        }
        TypedValue typedValue = new TypedValue();
        context.getResources().getValue(resource, typedValue, true);
        return typedValue.type >= 28 && typedValue.type <= 31;
    }
}
