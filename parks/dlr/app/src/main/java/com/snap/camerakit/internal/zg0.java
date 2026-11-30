package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zg0 implements yd1 {
    public final tv5 a;
    public final yw b;
    public final yd1 c;

    public zg0(tv5 tv5Var, yw ywVar, yd1 yd1Var) {
        this.a = tv5Var;
        this.b = ywVar;
        this.c = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        ou4 ou4Var = (ou4) this.a.get();
        yq5 yq5Var = (yq5) this.b.get();
        z04 z04Var = (z04) this.c.get();
        vc0.j(z04Var, "resourceResolver");
        return new ng1(z04Var, ou4Var, new a5(new l2("DefaultLensContentInfoProvider"), yq5Var.a));
    }
}
