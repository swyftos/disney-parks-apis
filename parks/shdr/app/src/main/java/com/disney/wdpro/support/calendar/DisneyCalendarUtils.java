package com.disney.wdpro.support.calendar;

import android.content.Context;
import android.util.TypedValue;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import com.disney.wdpro.support.calendar.model.DateRange;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class DisneyCalendarUtils {
    public static final int NO_RESOURCE = -1;

    public static int calculateDaysBetween(Calendar calendar, Calendar calendar2) {
        Calendar calendar3 = (Calendar) calendar.clone();
        Calendar calendar4 = (Calendar) calendar2.clone();
        if (calendar4.get(1) == calendar3.get(1)) {
            return Math.abs(calendar4.get(6) - calendar3.get(6));
        }
        if (calendar3.get(1) <= calendar4.get(1)) {
            calendar4 = calendar3;
            calendar3 = calendar4;
        }
        int i = calendar3.get(6);
        int actualMaximum = 0;
        while (calendar3.get(1) > calendar4.get(1)) {
            calendar3.add(1, -1);
            actualMaximum += calendar3.getActualMaximum(6);
        }
        return (actualMaximum - calendar4.get(6)) + i;
    }

    public static ContentDescriptionBuilder getDateSuffix(ContentDescriptionBuilder contentDescriptionBuilder, boolean z, boolean z2) {
        int i;
        int i2;
        if (z) {
            i = R.string.accessibility_button_suffix;
            i2 = R.string.calendar_accessibility_hint_date_selectable;
            if (z2) {
                contentDescriptionBuilder.appendWithSeparator(R.string.accessibility_selected);
            }
        } else {
            i = R.string.accessibility_disabled;
            i2 = R.string.calendar_accessibility_hint_date_disabled;
        }
        contentDescriptionBuilder.appendWithSeparator(i);
        contentDescriptionBuilder.append(i2, R.string.accessibility_hint_separator);
        return contentDescriptionBuilder;
    }

    public static boolean isColorResource(Context context, int i) {
        if (i == -1) {
            return true;
        }
        TypedValue typedValue = new TypedValue();
        context.getResources().getValue(i, typedValue, true);
        int i2 = typedValue.type;
        return i2 >= 28 && i2 <= 31;
    }

    public static boolean isDateInRange(DateRange dateRange, Calendar calendar) {
        Calendar calendarSanitizeTime = sanitizeTime(calendar);
        Calendar calendarSanitizeTime2 = sanitizeTime(dateRange.getStart());
        Calendar calendarSanitizeTime3 = sanitizeTime(dateRange.getEnd());
        if (calendarSanitizeTime2.before(calendarSanitizeTime) || calendarSanitizeTime2.getTime().equals(calendarSanitizeTime.getTime())) {
            return calendarSanitizeTime3.after(calendarSanitizeTime) || calendarSanitizeTime3.equals(calendarSanitizeTime);
        }
        return false;
    }

    public static boolean isTheSameDay(Calendar calendar, Calendar calendar2) {
        return calendar != null && calendar2 != null && calendar.get(1) == calendar2.get(1) && calendar.get(2) == calendar2.get(2) && calendar.get(5) == calendar2.get(5);
    }

    public static Calendar sanitizeDate(Calendar calendar, TimeZone timeZone, int i) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(timeZone);
        gregorianCalendar.setFirstDayOfWeek(i);
        gregorianCalendar.set(calendar.get(1), calendar.get(2), calendar.get(5));
        return sanitizeTime(gregorianCalendar);
    }

    public static Calendar sanitizeTime(Calendar calendar) {
        Calendar calendar2 = (Calendar) calendar.clone();
        calendar2.set(11, 0);
        calendar2.set(12, 0);
        calendar2.set(13, 0);
        calendar2.set(14, 0);
        return calendar2;
    }
}
