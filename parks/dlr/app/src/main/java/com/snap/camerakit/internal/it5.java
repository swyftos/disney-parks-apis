package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class it5 implements yd1 {
    public final yd1 a;

    public it5(yd1 yd1Var) {
        this.a = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        lr1 lr1Var = (lr1) this.a.get();
        vc0.j(lr1Var, "restartTrackingOnSingleTap");
        return lr1Var;
    }
}
