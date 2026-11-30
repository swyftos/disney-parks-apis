package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ej3 extends AtomicReference implements j73 {
    public final ys3 a;

    public ej3(ys3 ys3Var) {
        this.a = ys3Var;
    }

    @Override // com.snap.camerakit.internal.j73
    public final void a(Throwable th) {
        ys3 ys3Var = this.a;
        d04.a(ys3Var.b);
        jp.a(ys3Var.a, th, ys3Var, ys3Var.d);
    }

    @Override // com.snap.camerakit.internal.j73
    public final void c(gc0 gc0Var) {
        d04.c(this, gc0Var);
    }

    @Override // com.snap.camerakit.internal.j73
    public final void a() {
        ys3 ys3Var = this.a;
        ys3Var.f = true;
        if (ys3Var.e) {
            ik3 ik3Var = ys3Var.a;
            gu3 gu3Var = ys3Var.d;
            if (ys3Var.getAndIncrement() == 0) {
                gu3Var.d(ik3Var);
            }
        }
    }
}
