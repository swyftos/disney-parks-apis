package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xl3 implements yd1 {
    public final yd1 a;

    public xl3(yd1 yd1Var) {
        this.a = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        em0 em0Var = (em0) this.a.get();
        vc0.j(em0Var, "defaultLegalProcessor");
        return em0Var;
    }
}
