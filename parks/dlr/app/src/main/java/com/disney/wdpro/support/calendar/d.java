package com.disney.wdpro.support.calendar;

import android.content.Context;
import android.util.TypedValue;
import com.disney.wdpro.commons.utils.m;
import h70.l;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class d {
    public static final int NO_RESOURCE = -1;

    public static int a(Calendar calendar, Calendar calendar2) {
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

    public static com.disney.wdpro.support.accessibility.d b(com.disney.wdpro.support.accessibility.d dVar, boolean z, boolean z2) {
        String strA;
        String strA2;
        if (z) {
            strA = m.a("accessibility.buttonType");
            strA2 = m.a("calendar.calendarAccessibilityHintDateSelectable");
            if (z2) {
                dVar.m(m.a("new.accessibilitySelected"));
            }
        } else {
            strA = m.a("accessibility.accessibilityDisabled");
            strA2 = m.a("calendar.calendarAccessibilityHintDateDisabled");
        }
        dVar.m(strA);
        dVar.d(strA2, l.accessibility_hint_separator);
        return dVar;
    }

    public static boolean c(Context context, int i) {
        if (i == -1) {
            return true;
        }
        TypedValue typedValue = new TypedValue();
        context.getResources().getValue(i, typedValue, true);
        int i2 = typedValue.type;
        return i2 >= 28 && i2 <= 31;
    }

    public static boolean d(n70.e eVar, Calendar calendar) {
        Calendar calendarG = g(calendar);
        Calendar calendarG2 = g(eVar.b());
        Calendar calendarG3 = g(eVar.a());
        if (calendarG2.before(calendarG) || calendarG2.getTime().equals(calendarG.getTime())) {
            return calendarG3.after(calendarG) || calendarG3.getTime().equals(calendarG.getTime());
        }
        return false;
    }

    public static boolean e(Calendar calendar, Calendar calendar2) {
        return calendar != null && calendar2 != null && calendar.get(1) == calendar2.get(1) && calendar.get(2) == calendar2.get(2) && calendar.get(5) == calendar2.get(5);
    }

    public static Calendar f(Calendar calendar, TimeZone timeZone, int i) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(timeZone);
        gregorianCalendar.setFirstDayOfWeek(i);
        gregorianCalendar.set(calendar.get(1), calendar.get(2), calendar.get(5));
        return g(gregorianCalendar);
    }

    public static Calendar g(Calendar calendar) {
        Calendar calendar2 = (Calendar) calendar.clone();
        calendar2.set(11, 0);
        calendar2.set(12, 0);
        calendar2.set(13, 0);
        calendar2.set(14, 0);
        return calendar2;
    }
}
