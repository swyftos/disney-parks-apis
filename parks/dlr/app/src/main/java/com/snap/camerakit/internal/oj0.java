package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class oj0 extends ec2 implements hc {
    public final /* synthetic */ cu0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oj0(cu0 cu0Var) {
        super(0);
        this.b = cu0Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        this.b.getClass();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        vc0.j(timeUnit, "timeUnit");
        return Long.valueOf(timeUnit.convert(System.currentTimeMillis(), timeUnit));
    }
}
