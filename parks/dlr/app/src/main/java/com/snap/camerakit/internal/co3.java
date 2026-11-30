package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class co3 implements yd1 {
    public final pp2 a;
    public final xz2 b;
    public final yd1 c;

    public co3(pp2 pp2Var, xz2 xz2Var, yd1 yd1Var) {
        this.a = pp2Var;
        this.b = xz2Var;
        this.c = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        bd4 bd4Var = (bd4) this.a.get();
        b56 b56Var = (b56) this.b.get();
        sc3 sc3Var = (sc3) this.c.get();
        vc0.j(sc3Var, "qualifiedSchedulers");
        return new gm4(bd4Var, b56Var, sc3Var);
    }
}
