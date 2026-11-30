package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ym1 implements yd1 {
    public final yd1 a;

    public ym1(yd1 yd1Var) {
        this.a = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        yq5 yq5Var = (yq5) this.a.get();
        vc0.j(yq5Var, "disposableSchedulersProvider");
        return yq5Var;
    }
}
