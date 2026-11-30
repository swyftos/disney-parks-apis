package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dz4 implements j73 {
    public final d95 a;
    public final j73 b;

    public dz4(d95 d95Var, j73 j73Var) {
        this.a = d95Var;
        this.b = j73Var;
    }

    @Override // com.snap.camerakit.internal.j73
    public final void a() {
        this.b.a();
    }

    @Override // com.snap.camerakit.internal.j73
    public final void c(gc0 gc0Var) {
        d04.a((AtomicReference) this.a, gc0Var);
    }

    @Override // com.snap.camerakit.internal.j73
    public final void a(Throwable th) {
        this.b.a(th);
    }
}
