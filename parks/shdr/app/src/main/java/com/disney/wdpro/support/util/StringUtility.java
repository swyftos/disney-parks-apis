package com.disney.wdpro.support.util;

import android.content.Context;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.support.R;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class StringUtility {
    public static String getTodayOrTomorrowDate(Date date, Context context, Time time) {
        if (time.isToday(date.getTime())) {
            return context.getString(R.string.today_text);
        }
        Calendar calendar = time.getCalendar();
        calendar.add(5, 1);
        return time.isSameDay(date, calendar.getTime()) ? context.getString(R.string.tomorrow_text) : "";
    }

    public static String getTodayOrTomorrowDate(Date date, SimpleDateFormat simpleDateFormat, Context context, Time time) {
        String todayOrTomorrowDate = getTodayOrTomorrowDate(date, context, time);
        return "".equals(todayOrTomorrowDate) ? simpleDateFormat.format(date) : todayOrTomorrowDate;
    }
}
