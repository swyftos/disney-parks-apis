package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class n35 implements yd1 {
    public final pm0 a;

    public n35(pm0 pm0Var) {
        this.a = pm0Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        bd4 bd4Var = (bd4) this.a.a;
        vc0.j(bd4Var, "downloadPriority");
        return bd4Var.r0().B0();
    }
}
