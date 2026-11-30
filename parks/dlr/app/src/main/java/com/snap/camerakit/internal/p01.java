package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class p01 extends AtomicReference implements ik3 {
    public final /* synthetic */ oa1 a;

    public p01(oa1 oa1Var) {
        this.a = oa1Var;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        d04.a(this);
        oa1 oa1Var = this.a;
        d04.a(oa1Var.b);
        ik3 ik3Var = oa1Var.a;
        gu3 gu3Var = oa1Var.d;
        if (oa1Var.getAndIncrement() == 0) {
            gu3Var.d(ik3Var);
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        d04.c(this, gc0Var);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        oa1 oa1Var = this.a;
        d04.a(oa1Var.b);
        jp.a(oa1Var.a, th, oa1Var, oa1Var.d);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        oa1 oa1Var = this.a;
        d04.a(oa1Var.b);
        ik3 ik3Var = oa1Var.a;
        gu3 gu3Var = oa1Var.d;
        if (oa1Var.getAndIncrement() == 0) {
            gu3Var.d(ik3Var);
        }
    }
}
