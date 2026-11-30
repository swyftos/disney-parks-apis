package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xj implements j73 {
    public final nj1 a;
    public final AtomicBoolean b;
    public final j73 c;

    public xj(nj1 nj1Var, AtomicBoolean atomicBoolean, j73 j73Var) {
        this.a = nj1Var;
        this.b = atomicBoolean;
        this.c = j73Var;
    }

    @Override // com.snap.camerakit.internal.j73
    public final void a(Throwable th) {
        if (!this.b.compareAndSet(false, true)) {
            ud0.g(th);
        } else {
            this.a.c();
            this.c.a(th);
        }
    }

    @Override // com.snap.camerakit.internal.j73
    public final void c(gc0 gc0Var) {
        this.a.a(gc0Var);
    }

    @Override // com.snap.camerakit.internal.j73
    public final void a() {
        if (this.b.compareAndSet(false, true)) {
            this.a.c();
            this.c.a();
        }
    }
}
