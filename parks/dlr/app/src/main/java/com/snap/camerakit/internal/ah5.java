package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class ah5 implements ik3, gc0 {
    public final AtomicReference a = new AtomicReference();

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        qx0.a(this.a, gc0Var, getClass());
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.a.get() == d04.DISPOSED;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        d04.a(this.a);
    }
}
