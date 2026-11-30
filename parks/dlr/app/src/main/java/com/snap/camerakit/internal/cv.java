package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cv implements yd1 {
    public final pm0 a;
    public final yd1 b;
    public final yd1 c;

    public cv(pm0 pm0Var, yd1 yd1Var, yd1 yd1Var2) {
        this.a = pm0Var;
        this.b = yd1Var;
        this.c = yd1Var2;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        u26 u26Var = (u26) this.a.a;
        b56 b56Var = (b56) this.b.get();
        z04 z04Var = (z04) this.c.get();
        vc0.j(u26Var, "lensesComponent");
        vc0.j(b56Var, "adjustmentsWithMainLensRepository");
        vc0.j(z04Var, "resourceResolver");
        w63 w63Var = new w63(u26Var, b56Var);
        yh4 yh4Var = new yh4();
        yh4Var.b = w63Var;
        yh4Var.a = z04Var;
        return yh4Var;
    }
}
