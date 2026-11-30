package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sn2 implements yd1 {
    public final pm0 a;
    public final yd1 b;

    public sn2(pm0 pm0Var, yd1 yd1Var) {
        this.a = pm0Var;
        this.b = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        fr3 fr3Var = (fr3) this.a.a;
        jg5 jg5Var = (jg5) this.b.get();
        vc0.j(jg5Var, "defaultLaunchParamsProvider");
        return fr3Var == null ? jg5Var : fr3Var;
    }
}
