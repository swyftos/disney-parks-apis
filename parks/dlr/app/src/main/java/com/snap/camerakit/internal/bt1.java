package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bt1 extends AtomicReference implements j73, gc0 {
    public final /* synthetic */ o32 a;

    public bt1(o32 o32Var) {
        this.a = o32Var;
    }

    @Override // com.snap.camerakit.internal.j73
    public final void a(Throwable th) {
        o32 o32Var = this.a;
        o32Var.d.b(this);
        o32Var.e.b();
        o32Var.d.c();
        if (!o32Var.c.e(th) || o32Var.getAndSet(0) <= 0) {
            return;
        }
        o32Var.c.c(o32Var.a);
    }

    @Override // com.snap.camerakit.internal.j73
    public final void c(gc0 gc0Var) {
        d04.c(this, gc0Var);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return d04.a((gc0) get());
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        d04.a((AtomicReference) this);
    }

    @Override // com.snap.camerakit.internal.j73
    public final void a() {
        o32 o32Var = this.a;
        o32Var.d.b(this);
        if (o32Var.decrementAndGet() == 0) {
            o32Var.c.c(o32Var.a);
        } else if (o32Var.b != Integer.MAX_VALUE) {
            o32Var.e.a(1L);
        }
    }
}
