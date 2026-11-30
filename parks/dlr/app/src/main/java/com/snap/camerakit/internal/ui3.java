package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ui3 implements yd1 {
    public final yd1 a;

    public ui3(yd1 yd1Var) {
        this.a = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        qr4 qr4Var = (qr4) this.a.get();
        vc0.j(qr4Var, "lensAdjustmentsComponent");
        return (hx) vi0.c((hx) qr4Var.j.get());
    }
}
