package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lq0 extends ec2 implements hc {
    public final /* synthetic */ nk1 b;
    public final /* synthetic */ long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lq0(nk1 nk1Var, long j) {
        super(0);
        this.b = nk1Var;
        this.c = j;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        return Long.valueOf(((Number) this.b.b.a(TimeUnit.MILLISECONDS)).longValue() + this.c);
    }
}
