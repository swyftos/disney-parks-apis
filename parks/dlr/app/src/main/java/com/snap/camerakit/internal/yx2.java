package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yx2 implements yd1 {
    public final yd1 a;

    public yx2(yd1 yd1Var) {
        this.a = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        jg5 jg5Var = (jg5) this.a.get();
        vc0.j(jg5Var, "defaultLaunchParamsProvider");
        return jg5Var;
    }
}
