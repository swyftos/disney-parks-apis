package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class i43 extends ec2 implements hc {
    public final /* synthetic */ TimeUnit b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i43(TimeUnit timeUnit) {
        super(0);
        this.b = timeUnit;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        TimeUnit timeUnit = this.b;
        if (timeUnit != null) {
            return new c66(timeUnit.toNanos(60L));
        }
        iw5 iw5Var = c66.d;
        throw new NullPointerException("units");
    }
}
