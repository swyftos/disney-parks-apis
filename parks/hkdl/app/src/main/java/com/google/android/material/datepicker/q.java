package com.google.android.material.datepicker;

import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
class q {
    private static final q c = new q(null, null);
    private final Long a;
    private final TimeZone b;

    private q(Long l, TimeZone timeZone) {
        this.a = l;
        this.b = timeZone;
    }

    static q c() {
        return c;
    }

    Calendar a() {
        return b(this.b);
    }

    Calendar b(TimeZone timeZone) {
        Calendar calendar = timeZone == null ? Calendar.getInstance() : Calendar.getInstance(timeZone);
        Long l = this.a;
        if (l != null) {
            calendar.setTimeInMillis(l.longValue());
        }
        return calendar;
    }
}
