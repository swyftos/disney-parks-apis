package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class y34 implements yd1 {
    public final yd1 a;
    public final yd1 b;

    public y34(yd1 yd1Var, yd1 yd1Var2) {
        this.a = yd1Var;
        this.b = yd1Var2;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        nj1 nj1Var = (nj1) this.a.get();
        e11 e11Var = (e11) this.b.get();
        vc0.j(nj1Var, "disposeOnClose");
        vc0.j(e11Var, "okHttpClient");
        ml5 ml5Var = new ml5(e11Var);
        nj1Var.a(ml5Var);
        return ml5Var;
    }
}
