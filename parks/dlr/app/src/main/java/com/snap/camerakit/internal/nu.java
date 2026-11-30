package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nu extends ep4 {
    public final ep4 a;
    public final long b;
    public final TimeUnit c;
    public final y22 d;

    public nu(ep4 ep4Var, long j, TimeUnit timeUnit, y22 y22Var) {
        this.a = ep4Var;
        this.b = j;
        this.c = timeUnit;
        this.d = y22Var;
    }

    @Override // com.snap.camerakit.internal.ep4
    public final void o(j73 j73Var) {
        nj1 nj1Var = new nj1();
        j73Var.c(nj1Var);
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        nj1Var.a(this.d.b(new t9(this, atomicBoolean, nj1Var, j73Var), this.b, this.c));
        this.a.m(new xj(nj1Var, atomicBoolean, j73Var));
    }
}
