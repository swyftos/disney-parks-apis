package com.snap.camerakit.internal;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class t9 implements Runnable {
    public final AtomicBoolean a;
    public final nj1 b;
    public final j73 c;
    public final /* synthetic */ nu d;

    public t9(nu nuVar, AtomicBoolean atomicBoolean, nj1 nj1Var, j73 j73Var) {
        this.d = nuVar;
        this.a = atomicBoolean;
        this.b = nj1Var;
        this.c = j73Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.compareAndSet(false, true)) {
            this.b.k();
            this.d.getClass();
            j73 j73Var = this.c;
            nu nuVar = this.d;
            long j = nuVar.b;
            TimeUnit timeUnit = nuVar.c;
            er3 er3Var = z14.a;
            j73Var.a(new TimeoutException("The source did not signal an event for " + j + Constants.SINGLE_SPACE + timeUnit.toString().toLowerCase() + " and has been terminated."));
        }
    }
}
