package com.snap.camerakit.internal;

import java.util.concurrent.ScheduledThreadPoolExecutor;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pn3 extends ec2 implements hc {
    public final /* synthetic */ a5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pn3(a5 a5Var) {
        super(0);
        this.b = a5Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        return new wr0((ScheduledThreadPoolExecutor) this.b.b.g.getValue(), this.b.a);
    }
}
