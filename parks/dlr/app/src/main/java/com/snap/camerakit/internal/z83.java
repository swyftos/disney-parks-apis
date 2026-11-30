package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class z83 extends bd4 {
    public final y22 a;
    public final long b;
    public final TimeUnit c;

    public z83(long j, TimeUnit timeUnit, y22 y22Var) {
        this.b = j;
        this.c = timeUnit;
        this.a = y22Var;
    }

    @Override // com.snap.camerakit.internal.bd4
    public final void d0(ik3 ik3Var) {
        fz2 fz2Var = new fz2(ik3Var);
        ik3Var.c(fz2Var);
        gc0 gc0VarB = this.a.b(fz2Var, this.b, this.c);
        if (a0.d1.a(fz2Var, (Object) null, gc0VarB) || fz2Var.get() != d04.DISPOSED) {
            return;
        }
        gc0VarB.c();
    }
}
