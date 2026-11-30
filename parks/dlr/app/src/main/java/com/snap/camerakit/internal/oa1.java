package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class oa1 extends AtomicInteger implements ik3, gc0 {
    public final ik3 a;
    public final AtomicReference b = new AtomicReference();
    public final p01 c = new p01(this);
    public final gu3 d = new gu3();

    public oa1(ik3 ik3Var) {
        this.a = ik3Var;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        ik3 ik3Var = this.a;
        gu3 gu3Var = this.d;
        if (get() == 0 && compareAndSet(0, 1)) {
            ik3Var.a(obj);
            if (decrementAndGet() != 0) {
                gu3Var.d(ik3Var);
            }
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        d04.c(this.b, gc0Var);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return d04.a((gc0) this.b.get());
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        d04.a(this.b);
        d04.a(this.c);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        d04.a(this.c);
        jp.a(this.a, th, this, this.d);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        d04.a(this.c);
        ik3 ik3Var = this.a;
        gu3 gu3Var = this.d;
        if (getAndIncrement() == 0) {
            gu3Var.d(ik3Var);
        }
    }
}
