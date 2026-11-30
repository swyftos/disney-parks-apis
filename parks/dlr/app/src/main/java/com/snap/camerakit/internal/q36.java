package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class q36 implements yd1 {
    public final yd1 a;

    public q36(yd1 yd1Var) {
        this.a = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        yd1 yd1Var = this.a;
        vc0.j(yd1Var, "lensesContentComponent");
        n81 n81Var = new n81(yd1Var);
        int i = pk5.a;
        return new oa5(new et4(n81Var));
    }
}
