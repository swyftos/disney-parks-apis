package com.snap.camerakit.internal;

import android.os.Looper;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ez extends bd4 {
    public final hi1 a;

    public ez(hi1 hi1Var) {
        vc0.j(hi1Var, "view");
        this.a = hi1Var;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.snap.camerakit.internal.sc2, java.lang.Object] */
    @Override // com.snap.camerakit.internal.bd4
    public final void d0(ik3 ik3Var) {
        vc0.j(ik3Var, "observer");
        Object obj = ne.a;
        if (vc0.f(Looper.myLooper(), (Looper) ne.a.getValue())) {
            no noVar = new no(this.a, ik3Var);
            ik3Var.c(noVar);
            this.a.e = noVar;
        } else {
            ik3Var.c(gc0.d());
            ik3Var.a(new IllegalStateException("Expected to be called on the main thread but was " + Thread.currentThread().getName()));
        }
    }
}
