package com.google.android.material.datepicker;

import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: compiled from: TimeSource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final r f31011c = new r(null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Long f31012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TimeZone f31013b;

    private r(Long l10, TimeZone timeZone) {
        this.f31012a = l10;
        this.f31013b = timeZone;
    }

    static r c() {
        return f31011c;
    }

    Calendar a() {
        return b(this.f31013b);
    }

    Calendar b(TimeZone timeZone) {
        Calendar calendar = timeZone == null ? Calendar.getInstance() : Calendar.getInstance(timeZone);
        Long l10 = this.f31012a;
        if (l10 != null) {
            calendar.setTimeInMillis(l10.longValue());
        }
        return calendar;
    }
}
