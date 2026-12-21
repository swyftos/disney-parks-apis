package com.disney.wdpro.support.calendar;

import android.content.Context;
import android.util.TypedValue;
import com.disney.wdpro.commons.utils.GlueTextUtilKt;
import com.disney.wdpro.support.R$string;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import com.disney.wdpro.support.calendar.model.DateRange;
import java.util.Calendar;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class DisneyCalendarUtils {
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

    public static ContentDescriptionBuilder getDateSuffix(ContentDescriptionBuilder builder, boolean selectable, boolean isSelected) {
        String strAsGlueText;
        String strAsGlueText2;
        if (selectable) {
            strAsGlueText = GlueTextUtilKt.asGlueText("accessibility.buttonType");
            strAsGlueText2 = GlueTextUtilKt.asGlueText("calendar.calendarAccessibilityHintDateSelectable");
            if (isSelected) {
                builder.appendWithSeparator(GlueTextUtilKt.asGlueText("new.accessibilitySelected"));
            }
        } else {
            strAsGlueText = GlueTextUtilKt.asGlueText("accessibility.accessibilityDisabled");
            strAsGlueText2 = GlueTextUtilKt.asGlueText("calendar.calendarAccessibilityHintDateDisabled");
        }
        builder.appendWithSeparator(strAsGlueText);
        builder.append(strAsGlueText2, R$string.accessibility_hint_separator);
        return builder;
    }

    public static boolean isColorResource(Context context, int resource) {
        if (resource == -1) {
            return true;
        }
        TypedValue typedValue = new TypedValue();
        context.getResources().getValue(resource, typedValue, true);
        int i = typedValue.type;
        return i >= 28 && i <= 31;
    }
}
