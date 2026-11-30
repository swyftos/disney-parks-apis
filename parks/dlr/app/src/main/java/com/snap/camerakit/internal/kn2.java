package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kn2 extends AtomicBoolean implements j73, gc0 {
    public final nj1 a;
    public final j73 b;
    public final AtomicInteger c;

    public kn2(j73 j73Var, nj1 nj1Var, AtomicInteger atomicInteger) {
        this.b = j73Var;
        this.a = nj1Var;
        this.c = atomicInteger;
    }

    @Override // com.snap.camerakit.internal.j73
    public final void a(Throwable th) {
        this.a.c();
        if (compareAndSet(false, true)) {
            this.b.a(th);
        } else {
            ud0.g(th);
        }
    }

    @Override // com.snap.camerakit.internal.j73
    public final void c(gc0 gc0Var) {
        this.a.a(gc0Var);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.a.b;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.a.c();
        set(true);
    }

    @Override // com.snap.camerakit.internal.j73
    public final void a() {
        if (this.c.decrementAndGet() == 0) {
            this.b.a();
        }
    }
}
