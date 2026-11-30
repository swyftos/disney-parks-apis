package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes31.dex */
public final class ww1 implements yd1 {
    public final pm0 a;

    public ww1(pm0 pm0Var) {
        this.a = pm0Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        wl0.t tVarD;
        AtomicReference atomicReference = (AtomicReference) this.a.a;
        vc0.j(atomicReference, "externalOptions");
        pb1 pb1Var = (pb1) atomicReference.get();
        if (pb1Var == null || (tVarD = pb1Var.h) == null) {
            tVarD = wl0.t.a.a.d();
        }
        return (wl0.t) vi0.c(tVarD);
    }
}
