package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kl5 extends AtomicReference implements k41 {
    public final mv5 a;
    public volatile Object b;

    public kl5(mv5 mv5Var) {
        this.a = mv5Var;
    }

    @Override // com.snap.camerakit.internal.k41
    public final void a(Throwable th) {
        mv5 mv5Var = this.a;
        if (!a0.d1.a(mv5Var.e, this, (Object) null)) {
            ud0.g(th);
            return;
        }
        if (mv5Var.c.e(th)) {
            mv5Var.f.b();
            AtomicReference atomicReference = mv5Var.e;
            kl5 kl5Var = mv5.j;
            kl5 kl5Var2 = (kl5) atomicReference.getAndSet(kl5Var);
            if (kl5Var2 != null && kl5Var2 != kl5Var) {
                d04.a(kl5Var2);
            }
            mv5Var.c();
        }
    }

    @Override // com.snap.camerakit.internal.k41
    public final void b(Object obj) {
        this.b = obj;
        this.a.c();
    }

    @Override // com.snap.camerakit.internal.k41
    public final void c(gc0 gc0Var) {
        d04.c(this, gc0Var);
    }

    @Override // com.snap.camerakit.internal.k41
    public final void a() {
        mv5 mv5Var = this.a;
        if (a0.d1.a(mv5Var.e, this, (Object) null)) {
            mv5Var.c();
        }
    }
}
