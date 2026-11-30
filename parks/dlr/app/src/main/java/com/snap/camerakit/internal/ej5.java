package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ej5 implements yd1 {
    public final yd1 a;

    public ej5(yd1 yd1Var) {
        this.a = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        bd4 bd4Var = (bd4) this.a.get();
        vc0.j(bd4Var, "cameraLifecycle");
        return bd4Var.v0(ro4.a);
    }
}
