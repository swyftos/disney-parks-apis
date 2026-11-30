package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xj1 extends AtomicReference implements gc0, Runnable {
    public final ik3 a;
    public long b;

    public xj1(ik3 ik3Var) {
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
        if (get() != d04.DISPOSED) {
            ik3 ik3Var = this.a;
            long j = this.b;
            this.b = 1 + j;
            ik3Var.a(Long.valueOf(j));
        }
    }
}
