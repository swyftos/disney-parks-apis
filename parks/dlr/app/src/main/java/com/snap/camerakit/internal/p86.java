package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class p86 extends AtomicReference implements k41 {
    public final wy5 a;
    public final int b;

    public p86(wy5 wy5Var, int i) {
        this.a = wy5Var;
        this.b = i;
    }

    @Override // com.snap.camerakit.internal.k41
    public final void a(Throwable th) {
        wy5 wy5Var = this.a;
        int i = this.b;
        if (wy5Var.getAndSet(0) <= 0) {
            ud0.g(th);
            return;
        }
        wy5Var.a(i);
        wy5Var.d = null;
        wy5Var.a.a(th);
    }

    @Override // com.snap.camerakit.internal.k41
    public final void b(Object obj) {
        wy5 wy5Var = this.a;
        int i = this.b;
        Object[] objArr = wy5Var.d;
        if (objArr != null) {
            objArr[i] = obj;
        }
        if (wy5Var.decrementAndGet() == 0) {
            try {
                Object objA = wy5Var.b.a(objArr);
                wy5Var.d = null;
                wy5Var.a.b(objA);
            } catch (Throwable th) {
                lc4.a(th);
                wy5Var.d = null;
                wy5Var.a.a(th);
            }
        }
    }

    @Override // com.snap.camerakit.internal.k41
    public final void c(gc0 gc0Var) {
        d04.c(this, gc0Var);
    }

    @Override // com.snap.camerakit.internal.k41
    public final void a() {
        wy5 wy5Var = this.a;
        int i = this.b;
        if (wy5Var.getAndSet(0) > 0) {
            wy5Var.a(i);
            wy5Var.d = null;
            wy5Var.a.a();
        }
    }
}
