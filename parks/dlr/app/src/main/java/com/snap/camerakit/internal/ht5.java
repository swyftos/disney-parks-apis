package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ht5 extends AtomicReference implements j73 {
    public final i36 a;

    public ht5(i36 i36Var) {
        this.a = i36Var;
    }

    @Override // com.snap.camerakit.internal.j73
    public final void a() {
        i36 i36Var = this.a;
        if (i36Var.c.compareAndSet(false, true)) {
            d04.a((AtomicReference) i36Var);
            i36Var.a.a();
        }
    }

    @Override // com.snap.camerakit.internal.j73
    public final void c(gc0 gc0Var) {
        d04.c(this, gc0Var);
    }

    @Override // com.snap.camerakit.internal.j73
    public final void a(Throwable th) {
        i36 i36Var = this.a;
        if (i36Var.c.compareAndSet(false, true)) {
            d04.a((AtomicReference) i36Var);
            i36Var.a.a(th);
        } else {
            ud0.g(th);
        }
    }
}
