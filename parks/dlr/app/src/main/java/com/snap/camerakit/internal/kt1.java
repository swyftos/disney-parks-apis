package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kt1 implements yd1 {
    public final po3 a;
    public final yd1 b;
    public final yd1 c;
    public final pm0 d;

    public kt1(po3 po3Var, pm0 pm0Var, yd1 yd1Var, yd1 yd1Var2) {
        this.a = po3Var;
        this.b = yd1Var;
        this.c = yd1Var2;
        this.d = pm0Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        po3 po3Var = this.a;
        zq4 zq4Var = (zq4) this.b.get();
        qr4 qr4Var = (qr4) this.c.get();
        qy2 qy2Var = (qy2) this.d.a;
        vc0.j(po3Var, "lensCoreWithImageProcessor");
        vc0.j(zq4Var, "lensCoreObservableTransformer");
        vc0.j(qr4Var, "lensAdjustmentsComponent");
        return (qy2Var != null ? bd4.j0(qy2Var) : ((bd4) po3Var.get()).q0(qt.a)).D(zq4Var).D((uk1) qr4Var.f.get());
    }
}
