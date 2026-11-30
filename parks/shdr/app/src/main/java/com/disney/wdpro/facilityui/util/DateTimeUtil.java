package com.disney.wdpro.facilityui.util;

import android.content.Context;
import android.text.format.DateFormat;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.myplanrevamp.model.MyPlanAnalyticsConstants;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class DateTimeUtil {
    private static String chineseSanitizer(Context context, Time time, Date date) {
        return chineseSanitizer(time.formatDate(date, get12or24HourStringFormat(context)));
    }

    public static String chineseSanitizer(String str) {
        return Locale.getDefault().getLanguage().equalsIgnoreCase("zh") ? str.replace(MyPlanAnalyticsConstants.ENGLISH_AM, MyPlanAnalyticsConstants.SIMPLIFIED_CHINESE_AM).replace(MyPlanAnalyticsConstants.ENGLISH_PM, MyPlanAnalyticsConstants.SIMPLIFIED_CHINESE_PM) : str;
    }

    public static boolean dateRangeSpans24Hours(long j, long j2) {
        return j2 - j >= Time.hours(23);
    }

    public static String formatDate12or24Hour(Context context, Time time, long j) {
        return formatDate12or24Hour(context, time, new Date(j));
    }

    public static String formatDate12or24Hour(Context context, Time time, Date date) {
        return chineseSanitizer(context, time, date);
    }

    public static String formatDate24Hour(Context context, Time time, long j) {
        return time.formatDate(new Date(j), context.getString(R.string.format_24_hours));
    }

    public static SimpleDateFormat get12or24HourDateFormat(Context context, Time time) {
        return time.createFormatter(get12or24HourStringFormat(context));
    }

    public static String get12or24HourStringFormat(Context context) {
        return context.getString(DateFormat.is24HourFormat(context) ? R.string.format_24_hours : R.string.format_12_hours);
    }

    public static String getShowTimeSeparator(Context context) {
        return context.getString(R.string.show_time_separator);
    }

    public static String getTimeSeparator(Context context) {
        return context.getString(R.string.time_separator);
    }

    public static boolean schedulesSpan24Hours(List<Schedule> list) {
        for (Schedule schedule : list) {
            if (dateRangeSpans24Hours(schedule.getStartDate(), schedule.getEndDate())) {
                return true;
            }
        }
        return false;
    }
}
