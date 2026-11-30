package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xw5 implements yd1 {
    public final pm0 a;
    public final yd1 b;

    public xw5(pm0 pm0Var, yd1 yd1Var) {
        this.a = pm0Var;
        this.b = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        wh0 wh0Var = (wh0) this.a.a;
        nj1 nj1Var = (nj1) this.b.get();
        vc0.j(wh0Var, "session");
        vc0.j(nj1Var, "disposeOnClose");
        ca3 ca3Var = new ca3(wh0Var);
        nj1Var.a(ki1.b(ca3Var));
        return ca3Var;
    }
}
