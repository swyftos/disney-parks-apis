package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class q93 extends AtomicReference implements ku3, at0, Runnable {
    public final ku3 a;
    public final ms1 b;
    public final AtomicReference c = new AtomicReference();
    public final AtomicLong d = new AtomicLong();
    public final boolean e;
    public mx3 f;

    public q93(ku3 ku3Var, ms1 ms1Var, mx3 mx3Var, boolean z) {
        this.a = ku3Var;
        this.b = ms1Var;
        this.f = mx3Var;
        this.e = !z;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        this.a.a(obj);
    }

    @Override // com.snap.camerakit.internal.at0
    public final void b() {
        xc1.a(this.c);
        this.b.c();
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        if (xc1.a(this.c, at0Var)) {
            long andSet = this.d.getAndSet(0L);
            if (andSet != 0) {
                if (this.e || Thread.currentThread() == get()) {
                    at0Var.a(andSet);
                } else {
                    this.b.c(new sz2(at0Var, andSet));
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        lazySet(Thread.currentThread());
        mx3 mx3Var = this.f;
        this.f = null;
        mx3Var.b(this);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        this.a.a(th);
        this.b.c();
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        this.a.a();
        this.b.c();
    }

    @Override // com.snap.camerakit.internal.at0
    public final void a(long j) {
        if (xc1.b(j)) {
            at0 at0Var = (at0) this.c.get();
            if (at0Var != null) {
                if (!this.e && Thread.currentThread() != get()) {
                    this.b.c(new sz2(at0Var, j));
                    return;
                } else {
                    at0Var.a(j);
                    return;
                }
            }
            vl3.b(this.d, j);
            at0 at0Var2 = (at0) this.c.get();
            if (at0Var2 != null) {
                long andSet = this.d.getAndSet(0L);
                if (andSet != 0) {
                    if (!this.e && Thread.currentThread() != get()) {
                        this.b.c(new sz2(at0Var2, andSet));
                    } else {
                        at0Var2.a(andSet);
                    }
                }
            }
        }
    }
}
