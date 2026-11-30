package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class r66 implements yd1 {
    public final pm0 a;
    public final yd1 b;

    public r66(pm0 pm0Var, yd1 yd1Var) {
        this.a = pm0Var;
        this.b = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        hc hcVar = (hc) this.a.a;
        ca3 ca3Var = (ca3) this.b.get();
        vc0.j(ca3Var, "networkStatusComponent");
        if (hcVar == null) {
            hcVar = (hc) ca3Var.g.get();
        }
        return (hc) vi0.c(hcVar);
    }
}
