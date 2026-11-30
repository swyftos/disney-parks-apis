package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xc2 implements yd1 {
    public final yd1 a;
    public final yd1 b;
    public final z1 c;

    public xc2(z1 z1Var, yd1 yd1Var, yd1 yd1Var2) {
        this.a = yd1Var;
        this.b = yd1Var2;
        this.c = z1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        zh0 zh0Var = (zh0) this.a.get();
        bd4 bd4Var = (bd4) this.b.get();
        yq5 yq5Var = (yq5) this.c.get();
        vc0.j(zh0Var, "persistenceRepository");
        vc0.j(bd4Var, "lensCore");
        return new ye5(new a40(yq5Var, zh0Var, bd4Var));
    }
}
