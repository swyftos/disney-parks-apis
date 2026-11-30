package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nf0 implements yd1 {
    public final yd1 a;
    public final yd1 b;
    public final g56 c;

    public nf0(yd1 yd1Var, yd1 yd1Var2, g56 g56Var) {
        this.a = yd1Var;
        this.b = yd1Var2;
        this.c = g56Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        bd4 bd4Var = (bd4) this.a.get();
        bd4 bd4Var2 = (bd4) this.b.get();
        cs1 cs1Var = (cs1) this.c.get();
        vc0.j(bd4Var, "lensCore");
        vc0.j(bd4Var2, "cameraLifecycle");
        return new un0(new p43(bd4Var, bd4Var2, cs1Var));
    }
}
