package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nz4 implements yd1 {
    public final yd1 a;
    public final pm0 b;
    public final yd1 c;
    public final yd1 d;

    public nz4(pm0 pm0Var, yd1 yd1Var, yd1 yd1Var2, yd1 yd1Var3) {
        this.a = yd1Var;
        this.b = pm0Var;
        this.c = yd1Var2;
        this.d = yd1Var3;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        uk1 uk1Var = (uk1) this.a.get();
        bd4 bd4Var = (bd4) this.b.a;
        bd4 bd4Var2 = (bd4) this.c.get();
        nj1 nj1Var = (nj1) this.d.get();
        vc0.j(uk1Var, "layerLensCoreTransformer");
        vc0.j(bd4Var, "imageProcessor");
        vc0.j(bd4Var2, "adjustmentToLensBindings");
        vc0.j(nj1Var, "disposeOnClose");
        return new t34(uk1Var, bd4Var, bd4Var2, ki1.a(nj1Var, new gc0[0]));
    }
}
