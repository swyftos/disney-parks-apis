package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lr0 extends AtomicInteger implements ku3, at0 {
    public final ku3 a;
    public final AtomicLong b = new AtomicLong();
    public final AtomicReference c = new AtomicReference();
    public final yg0 e = new yg0(this);
    public final gu3 d = new gu3();

    public lr0(ku3 ku3Var) {
        this.a = ku3Var;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        ku3 ku3Var = this.a;
        gu3 gu3Var = this.d;
        if (get() == 0 && compareAndSet(0, 1)) {
            ku3Var.a(obj);
            if (decrementAndGet() == 0) {
                return;
            }
            gu3Var.b(ku3Var);
        }
    }

    @Override // com.snap.camerakit.internal.at0
    public final void b() {
        xc1.a(this.c);
        xc1.a(this.e);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        xc1.a(this.c, this.b, at0Var);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        xc1.a(this.e);
        ku3 ku3Var = this.a;
        gu3 gu3Var = this.d;
        if (gu3Var.e(th) && getAndIncrement() == 0) {
            gu3Var.b(ku3Var);
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        xc1.a(this.e);
        ku3 ku3Var = this.a;
        gu3 gu3Var = this.d;
        if (getAndIncrement() == 0) {
            gu3Var.b(ku3Var);
        }
    }

    @Override // com.snap.camerakit.internal.at0
    public final void a(long j) {
        xc1.a(this.c, this.b, j);
    }
}
