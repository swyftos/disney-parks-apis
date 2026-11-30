package com.snap.camerakit.internal;

import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lo5 extends ec2 implements hc {
    public final /* synthetic */ a5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lo5(a5 a5Var) {
        super(0);
        this.b = a5Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        ec ecVar = new ec((ThreadPoolExecutor) this.b.b.j.getValue(), this.b.a);
        et4 et4Var = ts1.a;
        y22 y22Var = l40.a;
        return new jo0(ecVar);
    }
}
