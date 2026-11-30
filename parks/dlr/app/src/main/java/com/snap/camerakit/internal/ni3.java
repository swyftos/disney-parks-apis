package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ni3 implements yd1 {
    public final yd1 a;

    public ni3(yd1 yd1Var) {
        this.a = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        nj1 nj1Var = (nj1) this.a.get();
        vc0.j(nj1Var, "disposeOnClose");
        return new y14(nj1Var);
    }
}
