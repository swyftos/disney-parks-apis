package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class g54 extends wj3 {
    public final wj3 a;
    public final long b;
    public final TimeUnit c;
    public final y22 d;

    public g54(wj3 wj3Var, long j, TimeUnit timeUnit, y22 y22Var) {
        this.a = wj3Var;
        this.b = j;
        this.c = timeUnit;
        this.d = y22Var;
    }

    @Override // com.snap.camerakit.internal.wj3
    public final void v(p1 p1Var) {
        fu3 fu3Var = new fu3(p1Var, this.b, this.c);
        p1Var.c(fu3Var);
        d04.a(fu3Var.b, this.d.b(fu3Var, this.b, this.c));
        this.a.d(fu3Var);
    }
}
