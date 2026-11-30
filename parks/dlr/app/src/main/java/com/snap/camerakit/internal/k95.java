package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class k95 extends AtomicReference implements j73, gc0, Runnable {
    public final j73 a;
    public final lu b = new lu();
    public final ep4 c;

    public k95(j73 j73Var, ep4 ep4Var) {
        this.a = j73Var;
        this.c = ep4Var;
    }

    @Override // com.snap.camerakit.internal.j73
    public final void a(Throwable th) {
        this.a.a(th);
    }

    @Override // com.snap.camerakit.internal.j73
    public final void c(gc0 gc0Var) {
        d04.c(this, gc0Var);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return d04.a((gc0) get());
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.m(this);
    }

    @Override // com.snap.camerakit.internal.j73
    public final void a() {
        this.a.a();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        d04.a((AtomicReference) this);
        lu luVar = this.b;
        luVar.getClass();
        d04.a((AtomicReference) luVar);
    }
}
