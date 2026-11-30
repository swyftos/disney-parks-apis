package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xu1 extends AtomicReference implements gc0 {
    public final p1 a;

    public xu1(p1 p1Var, j52 j52Var) {
        this.a = p1Var;
        lazySet(j52Var);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        j52 j52Var = (j52) getAndSet(null);
        if (j52Var != null) {
            j52Var.E(this);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return get() == null;
    }
}
