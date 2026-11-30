package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class k34 implements yd1 {
    public final yd1 a;
    public final yd1 b;
    public final pu3 c;
    public final rh4 d;
    public final yd1 e;

    public k34(yd1 yd1Var, yd1 yd1Var2, pu3 pu3Var, rh4 rh4Var, yd1 yd1Var3) {
        this.a = yd1Var;
        this.b = yd1Var2;
        this.c = pu3Var;
        this.d = rh4Var;
        this.e = yd1Var3;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        t34 t34Var = (t34) this.a.get();
        bd4 bd4Var = (bd4) this.b.get();
        cs1 cs1Var = (cs1) this.c.get();
        yq5 yq5Var = (yq5) this.d.get();
        nj1 nj1Var = (nj1) this.e.get();
        vc0.j(t34Var, "lensAdjustmentsProcessor");
        vc0.j(bd4Var, "adjustmentToLensBindings");
        vc0.j(nj1Var, "disposeOnClose");
        return new cs(t34Var, bd4Var, cs1Var, new a5(new l2("LensAdjustmentsComponent.Module#adjustmentsProcessor"), yq5Var.a), ki1.a(nj1Var, new gc0[0]));
    }
}
