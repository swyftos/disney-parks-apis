package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fz2 extends AtomicReference implements gc0, Runnable {
    public final ik3 a;

    public fz2(ik3 ik3Var) {
        this.a = ik3Var;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        d04.a((AtomicReference) this);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return get() == d04.DISPOSED;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (o()) {
            return;
        }
        this.a.a((Object) 0L);
        lazySet(m16.INSTANCE);
        this.a.a();
    }
}
