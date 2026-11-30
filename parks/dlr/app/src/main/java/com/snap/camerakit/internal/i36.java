package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class i36 extends AtomicReference implements j73, gc0 {
    public final j73 a;
    public final ht5 b = new ht5(this);
    public final AtomicBoolean c = new AtomicBoolean();

    public i36(j73 j73Var) {
        this.a = j73Var;
    }

    @Override // com.snap.camerakit.internal.j73
    public final void a() {
        if (this.c.compareAndSet(false, true)) {
            d04.a(this.b);
            this.a.a();
        }
    }

    @Override // com.snap.camerakit.internal.j73
    public final void c(gc0 gc0Var) {
        d04.c(this, gc0Var);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.c.get();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        if (this.c.compareAndSet(false, true)) {
            d04.a((AtomicReference) this);
            d04.a(this.b);
        }
    }

    @Override // com.snap.camerakit.internal.j73
    public final void a(Throwable th) {
        if (this.c.compareAndSet(false, true)) {
            d04.a(this.b);
            this.a.a(th);
        } else {
            ud0.g(th);
        }
    }
}
