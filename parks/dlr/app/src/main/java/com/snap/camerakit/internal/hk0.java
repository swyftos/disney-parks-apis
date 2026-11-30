package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hk0 extends ec2 implements hc {
    public final /* synthetic */ sv0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hk0(sv0 sv0Var) {
        super(0);
        this.b = sv0Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        yc5 yc5Var = this.b.f;
        yc5Var.getClass();
        return new z50(yc5Var).L(0L, TimeUnit.MILLISECONDS, ((a5) this.b.d).g);
    }
}
