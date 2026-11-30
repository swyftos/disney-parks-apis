package com.disney.wdpro.ticketcommerce.util;

import android.widget.TextView;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.support.calendar.DisneyCalendarView;
import h80.g;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes28.dex */
public final class CalendarHeaderDateHelper {
    public static final String MIN_APP_VERSION_FOR_SPANISH_SUPPORT = "minAppVersionForSpanishSupport";
    private static final String MONTH_HEADER_PATTERN = "MMMM";
    private static final String YEAR_HEADER_PATTERN = "yyyy";

    private CalendarHeaderDateHelper() {
    }

    public static void applyMonthYearHeader(DisneyCalendarView disneyCalendarView, Calendar calendar, RemoteConfiguration remoteConfiguration, a aVar) {
        if (disneyCalendarView == null || calendar == null) {
            return;
        }
        Locale displayLocale = getDisplayLocale(remoteConfiguration, aVar);
        TextView textView = (TextView) disneyCalendarView.findViewById(g.calendar_month_header);
        TextView textView2 = (TextView) disneyCalendarView.findViewById(g.calendar_year_header);
        if (textView != null) {
            textView.setText(new SimpleDateFormat(MONTH_HEADER_PATTERN, displayLocale).format(calendar.getTime()));
        }
        if (textView2 != null) {
            textView2.setText(new SimpleDateFormat(YEAR_HEADER_PATTERN, displayLocale).format(calendar.getTime()));
        }
    }

    public static Locale getDisplayLocale(RemoteConfiguration remoteConfiguration, a aVar) {
        return isSpanishSupportEnabled(remoteConfiguration, aVar) ? Locale.getDefault() : Locale.US;
    }

    public static boolean isSpanishSupportEnabled(RemoteConfiguration remoteConfiguration, a aVar) {
        return aVar.b((String) remoteConfiguration.getAsType(MIN_APP_VERSION_FOR_SPANISH_SUPPORT, String.class), false);
    }
}
