package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ad implements yd1 {
    public final pm0 a;

    public ad(pm0 pm0Var) {
        this.a = pm0Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        i42 i42Var = (i42) this.a.a;
        vc0.j(i42Var, "applicationInfo");
        if (i42Var.l) {
            return new rd0(a.a);
        }
        return null;
    }
}
