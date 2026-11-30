package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class n42 extends AtomicInteger implements ik3, gc0 {
    public final ik3 a;
    public final lj1 d;
    public final qo2 g;
    public volatile boolean h;
    public final AtomicInteger b = new AtomicInteger();
    public final gu3 c = new gu3();
    public final bu1 e = new bu1(this);
    public final AtomicReference f = new AtomicReference();

    public n42(ik3 ik3Var, lj1 lj1Var, qo2 qo2Var) {
        this.a = ik3Var;
        this.d = lj1Var;
        this.g = qo2Var;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        ik3 ik3Var = this.a;
        gu3 gu3Var = this.c;
        if (get() == 0 && compareAndSet(0, 1)) {
            ik3Var.a(obj);
            if (decrementAndGet() != 0) {
                gu3Var.d(ik3Var);
            }
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        d04.c(this.f, gc0Var);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return d04.a((gc0) this.f.get());
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        d04.a(this.f);
        d04.a(this.e);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        d04.a(this.e);
        jp.a(this.a, th, this, this.c);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        d04.a(this.f, (gc0) null);
        this.h = false;
        this.d.a((Object) 0);
    }
}
