package com.disney.wdpro.commons;

import com.google.common.base.Preconditions;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class Time {
    private final TimeZone timezone = TimeZone.getDefault();
    private final Locale locale = Locale.getDefault();

    public static long seconds(long j) {
        return j * 1000;
    }

    public static String formatDate(String str, SimpleDateFormat simpleDateFormat, SimpleDateFormat simpleDateFormat2) {
        Preconditions.checkNotNull(str);
        try {
            return simpleDateFormat2.format(simpleDateFormat.parse(str));
        } catch (ParseException unused) {
            return str;
        }
    }

    public SimpleDateFormat getFullDateFormatter() {
        return createFormatter("MMMM d, yyyy");
    }

    public SimpleDateFormat getServiceDateFormatter() {
        return createFormatter("yyyy-MM-dd");
    }

    public SimpleDateFormat createFormatter(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, this.locale);
        simpleDateFormat.setTimeZone(this.timezone);
        return simpleDateFormat;
    }

    public static long hours(int i) {
        return minutes(i * 60);
    }

    public static long minutes(int i) {
        return seconds(i * 60);
    }

    public static Date getNow() {
        return new Date();
    }
}
