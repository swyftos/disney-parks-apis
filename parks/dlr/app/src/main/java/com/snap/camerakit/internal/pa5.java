package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pa5 extends AtomicReference implements j73 {
    public final qk5 a;

    public pa5(qk5 qk5Var) {
        this.a = qk5Var;
    }

    @Override // com.snap.camerakit.internal.j73
    public final void a(Throwable th) {
        qk5 qk5Var = this.a;
        if (!a0.d1.a(qk5Var.d, this, (Object) null)) {
            ud0.g(th);
            return;
        }
        if (qk5Var.c.e(th)) {
            qk5Var.f.c();
            AtomicReference atomicReference = qk5Var.d;
            pa5 pa5Var = qk5.g;
            pa5 pa5Var2 = (pa5) atomicReference.getAndSet(pa5Var);
            if (pa5Var2 != null && pa5Var2 != pa5Var) {
                d04.a(pa5Var2);
            }
            qk5Var.c.c(qk5Var.a);
        }
    }

    @Override // com.snap.camerakit.internal.j73
    public final void c(gc0 gc0Var) {
        d04.c(this, gc0Var);
    }

    @Override // com.snap.camerakit.internal.j73
    public final void a() {
        qk5 qk5Var = this.a;
        if (a0.d1.a(qk5Var.d, this, (Object) null) && qk5Var.e) {
            qk5Var.c.c(qk5Var.a);
        }
    }
}
