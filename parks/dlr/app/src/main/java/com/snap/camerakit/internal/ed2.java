package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ed2 implements yd1 {
    public final jb5 a;
    public final yd1 b;

    public ed2(jb5 jb5Var, yd1 yd1Var) {
        this.a = jb5Var;
        this.b = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        dk0.t tVar = (dk0.t) this.a.get();
        bd4 bd4Var = (bd4) this.b.get();
        vc0.j(bd4Var, "lensCore");
        return new m71(tVar, bd4Var);
    }
}
