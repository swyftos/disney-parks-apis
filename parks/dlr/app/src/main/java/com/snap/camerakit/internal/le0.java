package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class le0 implements yd1 {
    public final yd1 a;

    public le0(yd1 yd1Var) {
        this.a = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        qr4 qr4Var = (qr4) this.a.get();
        vc0.j(qr4Var, "lensAdjustmentsComponent");
        return qr4Var;
    }
}
