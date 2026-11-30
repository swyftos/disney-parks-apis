package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kr5 extends AtomicReference implements j73, gc0 {
    @Override // com.snap.camerakit.internal.j73
    public final void a() {
        lazySet(d04.DISPOSED);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        d04.a((AtomicReference) this);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return get() == d04.DISPOSED;
    }

    @Override // com.snap.camerakit.internal.j73
    public final void a(Throwable th) {
        lazySet(d04.DISPOSED);
        ud0.g(new nr0(th));
    }

    @Override // com.snap.camerakit.internal.j73
    public final void c(gc0 gc0Var) {
        d04.c(this, gc0Var);
    }
}
