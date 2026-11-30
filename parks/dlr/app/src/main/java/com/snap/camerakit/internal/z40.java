package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class z40 implements gc0 {
    public final AtomicReference a;

    public z40() {
        this.a = new AtomicReference();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        d04.a(this.a);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return d04.a((gc0) this.a.get());
    }

    public z40(m16 m16Var) {
        this.a = new AtomicReference(m16Var);
    }
}
