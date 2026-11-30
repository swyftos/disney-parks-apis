package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class s64 implements yd1 {
    public final yd1 a;
    public final yd1 b;

    public s64(yd1 yd1Var, yd1 yd1Var2) {
        this.a = yd1Var;
        this.b = yd1Var2;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        em0 em0Var = (em0) this.a.get();
        nj1 nj1Var = (nj1) this.b.get();
        vc0.j(em0Var, "defaultLegalProcessor");
        vc0.j(nj1Var, "disposeOnClose");
        z40 z40Var = new z40(m16.INSTANCE);
        nj1Var.a(z40Var);
        fk1 fk1VarB0 = bd4.T(em0Var).v0(gc.a).O(new rm(z40Var)).r0().B0();
        return fk1VarB0.v0(new n2(fk1VarB0, z40Var));
    }
}
