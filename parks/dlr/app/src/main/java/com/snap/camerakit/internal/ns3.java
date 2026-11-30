package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ns3 implements yd1 {
    public final yd1 a;

    public ns3(yd1 yd1Var) {
        this.a = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        yd1 yd1Var = this.a;
        vc0.j(yd1Var, "lensesContentComponent");
        return new dk1(new et4(new qo0(yd1Var)));
    }
}
