package com.venuenext.vncoredata.utils;

import android.annotation.SuppressLint;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@SuppressLint({"SimpleDateFormat"})
public final class ISO8601 {
    public static String fromCalendar(Calendar calendar) {
        String str = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ").format(calendar.getTime());
        return str.substring(0, 22) + ":" + str.substring(22);
    }

    public static String now() {
        return fromCalendar(Calendar.getInstance());
    }

    public static Calendar toCalendar(String str) throws ParseException {
        Calendar calendar = Calendar.getInstance();
        String strReplace = str.replace("Z", "+00:00");
        try {
            calendar.setTime(new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ").parse(strReplace.substring(0, 22) + strReplace.substring(23)));
            return calendar;
        } catch (IndexOutOfBoundsException unused) {
            throw new ParseException("Invalid length", 0);
        }
    }
}
