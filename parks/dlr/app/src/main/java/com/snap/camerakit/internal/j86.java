package com.snap.camerakit.internal;

import java.util.concurrent.ScheduledThreadPoolExecutor;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class j86 extends ec2 implements hc {
    public final /* synthetic */ a5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j86(a5 a5Var) {
        super(0);
        this.b = a5Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        wr0 wr0Var = new wr0((ScheduledThreadPoolExecutor) this.b.b.f.getValue(), this.b.a);
        et4 et4Var = ts1.a;
        y22 y22Var = l40.a;
        return new jo0(wr0Var);
    }
}
