package com.snap.camerakit.internal;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fu3 extends AtomicReference implements p1, Runnable, gc0 {
    public final p1 a;
    public final AtomicReference b = new AtomicReference();
    public final long c;
    public final TimeUnit d;

    public fu3(p1 p1Var, long j, TimeUnit timeUnit) {
        this.a = p1Var;
        this.c = j;
        this.d = timeUnit;
    }

    @Override // com.snap.camerakit.internal.p1
    public final void a(Throwable th) {
        gc0 gc0Var = (gc0) get();
        d04 d04Var = d04.DISPOSED;
        if (gc0Var == d04Var || !a0.d1.a(this, gc0Var, d04Var)) {
            ud0.g(th);
        } else {
            d04.a(this.b);
            this.a.a(th);
        }
    }

    @Override // com.snap.camerakit.internal.p1
    public final void b(Object obj) {
        gc0 gc0Var = (gc0) get();
        d04 d04Var = d04.DISPOSED;
        if (gc0Var == d04Var || !a0.d1.a(this, gc0Var, d04Var)) {
            return;
        }
        d04.a(this.b);
        this.a.b(obj);
    }

    @Override // com.snap.camerakit.internal.p1
    public final void c(gc0 gc0Var) {
        d04.c(this, gc0Var);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return d04.a((gc0) get());
    }

    @Override // java.lang.Runnable
    public final void run() {
        gc0 gc0Var = (gc0) get();
        d04 d04Var = d04.DISPOSED;
        if (gc0Var == d04Var || !a0.d1.a(this, gc0Var, d04Var)) {
            return;
        }
        if (gc0Var != null) {
            gc0Var.c();
        }
        p1 p1Var = this.a;
        long j = this.c;
        TimeUnit timeUnit = this.d;
        er3 er3Var = z14.a;
        p1Var.a(new TimeoutException("The source did not signal an event for " + j + Constants.SINGLE_SPACE + timeUnit.toString().toLowerCase() + " and has been terminated."));
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        d04.a((AtomicReference) this);
        d04.a(this.b);
    }
}
