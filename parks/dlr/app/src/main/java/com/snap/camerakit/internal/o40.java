package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class o40 implements yd1 {
    public final pm0 a;
    public final yd1 b;

    public o40(pm0 pm0Var, yd1 yd1Var) {
        this.a = pm0Var;
        this.b = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        wj3 wj3Var = (wj3) this.a.a;
        qr4 qr4Var = (qr4) this.b.get();
        vc0.j(wj3Var, "watermarkEnabled");
        vc0.j(qr4Var, "lensAdjustmentsComponent");
        return new jk3(wj3Var, new w54(new ds5(qr4Var)));
    }
}
