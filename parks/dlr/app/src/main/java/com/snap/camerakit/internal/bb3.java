package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bb3 extends AtomicInteger implements ku3, at0 {
    public final pi0 a;
    public final gu3 b = new gu3();
    public final AtomicLong c = new AtomicLong();
    public final AtomicReference d = new AtomicReference();
    public final AtomicBoolean e = new AtomicBoolean();
    public volatile boolean f;

    public bb3(pi0 pi0Var) {
        this.a = pi0Var;
    }

    @Override // com.snap.camerakit.internal.at0
    public final void a(long j) {
        if (j > 0) {
            xc1.a(this.d, this.c, j);
        } else {
            b();
            a((Throwable) new IllegalArgumentException(jx.a("§3.9 violated: positive request amount required but it was ", j)));
        }
    }

    @Override // com.snap.camerakit.internal.at0
    public final void b() {
        if (this.f) {
            return;
        }
        xc1.a(this.d);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        if (this.e.compareAndSet(false, true)) {
            this.a.d(this);
            xc1.a(this.d, this.c, at0Var);
        } else {
            at0Var.b();
            b();
            a((Throwable) new IllegalStateException("§2.12 violated: onSubscribe must be called at most once"));
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        pi0 pi0Var = this.a;
        gu3 gu3Var = this.b;
        if (get() == 0 && compareAndSet(0, 1)) {
            pi0Var.a(obj);
            if (decrementAndGet() == 0) {
                return;
            }
            gu3Var.b(pi0Var);
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        this.f = true;
        pi0 pi0Var = this.a;
        gu3 gu3Var = this.b;
        if (gu3Var.e(th) && getAndIncrement() == 0) {
            gu3Var.b(pi0Var);
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        this.f = true;
        pi0 pi0Var = this.a;
        gu3 gu3Var = this.b;
        if (getAndIncrement() == 0) {
            gu3Var.b(pi0Var);
        }
    }
}
