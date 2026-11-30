package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class l32 extends AtomicReference implements ik3 {
    public final ik3 a;
    public final ad2 b;

    public l32(ik3 ik3Var, ad2 ad2Var) {
        this.a = ik3Var;
        this.b = ad2Var;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        this.a.a(obj);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        d04.a(this, gc0Var);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        ad2 ad2Var = this.b;
        if (ad2Var.d.e(th)) {
            if (!ad2Var.f) {
                ad2Var.h.c();
            }
            ad2Var.i = false;
            ad2Var.b();
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        ad2 ad2Var = this.b;
        ad2Var.i = false;
        ad2Var.b();
    }
}
