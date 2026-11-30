package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ze2 extends AtomicReference implements p1, gc0, Runnable {
    public final p1 a;
    public final lu b = new lu();
    public final wj3 c;

    public ze2(p1 p1Var, wj3 wj3Var) {
        this.a = p1Var;
        this.c = wj3Var;
    }

    @Override // com.snap.camerakit.internal.p1
    public final void a(Throwable th) {
        this.a.a(th);
    }

    @Override // com.snap.camerakit.internal.p1
    public final void b(Object obj) {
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
        this.c.d(this);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        d04.a((AtomicReference) this);
        lu luVar = this.b;
        luVar.getClass();
        d04.a((AtomicReference) luVar);
    }
}
