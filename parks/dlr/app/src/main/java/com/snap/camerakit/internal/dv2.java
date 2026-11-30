package com.snap.camerakit.internal;

import java.util.concurrent.ScheduledThreadPoolExecutor;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dv2 extends ec2 implements hc {
    public final /* synthetic */ ff3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dv2(ff3 ff3Var) {
        super(0);
        this.b = ff3Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        this.b.getClass();
        this.b.getClass();
        return new ScheduledThreadPoolExecutor(1, new n91("camerakit-single-cpu", 10));
    }
}
