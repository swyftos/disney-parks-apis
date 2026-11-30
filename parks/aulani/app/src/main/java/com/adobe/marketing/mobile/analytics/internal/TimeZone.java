package com.adobe.marketing.mobile.analytics.internal;

import java.util.Calendar;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class TimeZone {
    public static final String TIMESTAMP_TIMEZONE_OFFSET;

    TimeZone() {
    }

    static {
        Calendar calendar = Calendar.getInstance();
        TIMESTAMP_TIMEZONE_OFFSET = "00/00/0000 00:00:00 0 " + TimeUnit.MILLISECONDS.toMinutes(((long) (calendar.get(15) * (-1))) - ((long) calendar.get(16)));
    }
}
