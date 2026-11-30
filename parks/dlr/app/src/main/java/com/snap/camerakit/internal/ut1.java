package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ut1 extends bd4 {
    public final y22 a;
    public final long b;
    public final long c;
    public final TimeUnit d;

    public ut1(long j, long j2, TimeUnit timeUnit, y22 y22Var) {
        this.b = j;
        this.c = j2;
        this.d = timeUnit;
        this.a = y22Var;
    }

    @Override // com.snap.camerakit.internal.bd4
    public final void d0(ik3 ik3Var) {
        xj1 xj1Var = new xj1(ik3Var);
        ik3Var.c(xj1Var);
        y22 y22Var = this.a;
        if (!(y22Var instanceof fo3)) {
            d04.c(xj1Var, y22Var.a(xj1Var, this.b, this.c, this.d));
            return;
        }
        hd3 hd3Var = new hd3();
        d04.c(xj1Var, hd3Var);
        long j = this.b;
        long j2 = this.c;
        TimeUnit timeUnit = this.d;
        lu luVar = new lu();
        lu luVar2 = new lu(luVar);
        Runnable runnableC = ud0.c(xj1Var);
        long nanos = timeUnit.toNanos(j2);
        long jA = ms1.a(TimeUnit.NANOSECONDS);
        gc0 gc0VarB = hd3Var.b(new pi1(hd3Var, timeUnit.toNanos(j) + jA, runnableC, jA, luVar2, nanos), j, timeUnit);
        if (gc0VarB == m16.INSTANCE) {
            return;
        }
        d04.a((AtomicReference) luVar, gc0VarB);
    }
}
