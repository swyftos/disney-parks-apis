package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class at4 implements yd1 {
    public final yd1 a;

    public at4(yd1 yd1Var) {
        this.a = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        wj3 wj3Var = (wj3) this.a.get();
        vc0.j(wj3Var, "sessionConfiguration");
        return wj3Var.C(u2.a);
    }
}
