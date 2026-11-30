package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class uq2 implements yd1 {
    public final yd1 a;

    public uq2(yd1 yd1Var) {
        this.a = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        ek0.b bVar;
        AtomicReference atomicReference = (AtomicReference) this.a.get();
        vc0.j(atomicReference, "lensesComponent");
        Object obj = atomicReference.get();
        u26 u26Var = obj instanceof u26 ? (u26) obj : null;
        if (u26Var == null || (bVar = (ek0.b) ((wg0) u26Var).q1.get()) == null) {
            bVar = ek0.b.b.a;
        }
        return new AtomicReference(bVar);
    }
}
