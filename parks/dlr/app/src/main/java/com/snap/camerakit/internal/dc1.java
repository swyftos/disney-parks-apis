package com.snap.camerakit.internal;

import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dc1 extends ec2 implements hc {
    public static final dc1 b = new dc1();

    public dc1() {
        super(0);
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("GMT-8"));
        vc0.i(calendar, "getInstance(TimeZone.get…ne(DEFAULT_TIME_ZONE_ID))");
        return calendar;
    }
}
