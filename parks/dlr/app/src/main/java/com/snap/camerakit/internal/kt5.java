package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kt5 implements yd1 {
    public final yd1 a;

    public kt5(yd1 yd1Var) {
        this.a = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        t34 t34Var = (t34) this.a.get();
        vc0.j(t34Var, "lensAdjustmentsProcessor");
        return new m73(t34Var);
    }
}
