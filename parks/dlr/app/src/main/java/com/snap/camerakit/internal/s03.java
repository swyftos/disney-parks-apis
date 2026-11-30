package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class s03 implements yd1 {
    public final pm0 a;
    public final yd1 b;

    public s03(pm0 pm0Var, yd1 yd1Var) {
        this.a = pm0Var;
        this.b = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        fk1 fk1VarB0;
        androidx.lifecycle.e0 e0Var;
        AtomicReference atomicReference = (AtomicReference) this.a.a;
        yq5 yq5Var = (yq5) this.b.get();
        vc0.j(atomicReference, "externalOptions");
        vc0.j(yq5Var, "schedulersProvider");
        pb1 pb1Var = (pb1) atomicReference.get();
        if (pb1Var == null || (e0Var = pb1Var.a) == null) {
            fk1VarB0 = null;
        } else {
            a5 a5Var = new a5(new l2("DefaultSession.Module#appInBackground"), yq5Var.a);
            androidx.lifecycle.u lifecycle = e0Var.getLifecycle();
            vc0.i(lifecycle, "it.lifecycle");
            fk1VarB0 = bd4.E(bd4.j0(Boolean.FALSE), pv3.a(lifecycle).R(a5Var.k).W(a5Var.k).v0(tv1.a)).f0().r0().B0();
        }
        return fk1VarB0 == null ? bd4.j0(Boolean.FALSE) : fk1VarB0;
    }
}
