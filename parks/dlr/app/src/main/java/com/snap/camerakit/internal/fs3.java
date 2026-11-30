package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fs3 implements yd1 {
    public final pm0 a;
    public final yd1 b;

    public fs3(pm0 pm0Var, yd1 yd1Var) {
        this.a = pm0Var;
        this.b = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        u26 u26Var = (u26) this.a.a;
        z04 z04Var = (z04) this.b.get();
        vc0.j(u26Var, "lensesComponent");
        vc0.j(z04Var, "resourceResolver");
        bl3 bl3Var = new bl3();
        bl3Var.i = u26Var;
        bl3Var.a = z3.a;
        bl3Var.b = e15.a;
        bl3Var.d = bd4.j0(ab2.a);
        bl3Var.e = 0L;
        bl3Var.f = 0L;
        bl3Var.g = Boolean.FALSE;
        qa4 qa4Var = qa4.CHAIN;
        qa4Var.getClass();
        bl3Var.h = qa4Var;
        bl3Var.c = j83.a;
        bl3Var.a = new z46(z04Var, null, hx1.b, l72.b);
        return bl3Var;
    }
}
