package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class h95 extends AtomicReference implements Runnable, gc0 {
    public final Object a;
    public final long b;
    public final hj5 c;
    public final AtomicBoolean d = new AtomicBoolean();

    public h95(Object obj, long j, hj5 hj5Var) {
        this.a = obj;
        this.b = j;
        this.c = hj5Var;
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
        if (this.d.compareAndSet(false, true)) {
            hj5 hj5Var = this.c;
            long j = this.b;
            Object obj = this.a;
            if (j == hj5Var.g) {
                hj5Var.a.a(obj);
                d04.a((AtomicReference) this);
            }
        }
    }
}
