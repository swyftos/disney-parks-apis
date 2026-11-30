package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gh4 extends AtomicReference implements gc0, Runnable {
    public final p1 a;

    public gh4(p1 p1Var) {
        this.a = p1Var;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        d04.a((AtomicReference) this);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return d04.a((gc0) get());
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.b(0L);
    }
}
