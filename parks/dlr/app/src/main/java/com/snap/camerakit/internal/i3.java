package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class i3 implements yd1 {
    public final pm0 a;
    public final yd1 b;

    public i3(pm0 pm0Var, yd1 yd1Var) {
        this.a = pm0Var;
        this.b = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        gs5 gs5Var = (gs5) this.a.a;
        ca3 ca3Var = (ca3) this.b.get();
        vc0.j(ca3Var, "networkStatusComponent");
        if (gs5Var == null) {
            gs5Var = (gs5) ca3Var.h.get();
        }
        return (gs5) vi0.c(gs5Var);
    }
}
