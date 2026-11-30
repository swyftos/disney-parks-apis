package com.adobe.marketing.mobile.analytics.internal;

import java.util.Calendar;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class j {
    public static final String a;

    static {
        Calendar calendar = Calendar.getInstance();
        a = "00/00/0000 00:00:00 0 " + TimeUnit.MILLISECONDS.toMinutes(((long) (calendar.get(15) * (-1))) - ((long) calendar.get(16)));
    }
}
