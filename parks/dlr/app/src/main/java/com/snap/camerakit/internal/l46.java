package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class l46 extends AtomicReference implements k41 {
    public final g1 a;
    public volatile Object b;

    public l46(g1 g1Var) {
        this.a = g1Var;
    }

    @Override // com.snap.camerakit.internal.k41
    public final void a(Throwable th) {
        g1 g1Var = this.a;
        if (!a0.d1.a(g1Var.d, this, (Object) null)) {
            ud0.g(th);
            return;
        }
        if (g1Var.c.e(th)) {
            g1Var.e.c();
            AtomicReference atomicReference = g1Var.d;
            l46 l46Var = g1.h;
            l46 l46Var2 = (l46) atomicReference.getAndSet(l46Var);
            if (l46Var2 != null && l46Var2 != l46Var) {
                d04.a(l46Var2);
            }
            g1Var.b();
        }
    }

    @Override // com.snap.camerakit.internal.k41
    public final void b(Object obj) {
        this.b = obj;
        this.a.b();
    }

    @Override // com.snap.camerakit.internal.k41
    public final void c(gc0 gc0Var) {
        d04.c(this, gc0Var);
    }

    @Override // com.snap.camerakit.internal.k41
    public final void a() {
        g1 g1Var = this.a;
        if (a0.d1.a(g1Var.d, this, (Object) null)) {
            g1Var.b();
        }
    }
}
