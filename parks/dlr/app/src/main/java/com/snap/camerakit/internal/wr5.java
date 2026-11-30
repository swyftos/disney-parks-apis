package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wr5 extends ec2 implements hx {
    public final /* synthetic */ k8 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wr5(k8 k8Var) {
        super(1);
        this.b = k8Var;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        this.b.getClass();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        vc0.j(timeUnit, "timeUnit");
        return ((lv) this.b.a).c(timeUnit.convert(System.currentTimeMillis(), timeUnit) - jLongValue);
    }
}
