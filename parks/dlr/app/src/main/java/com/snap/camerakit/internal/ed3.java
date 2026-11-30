package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ed3 implements yd1 {
    public final pm0 a;
    public final yd1 b;
    public final yd1 c;
    public final yd1 d;

    public ed3(pm0 pm0Var, yd1 yd1Var, yd1 yd1Var2, yd1 yd1Var3) {
        this.a = pm0Var;
        this.b = yd1Var;
        this.c = yd1Var2;
        this.d = yd1Var3;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        bd4 bd4Var = (bd4) this.a.a;
        gm4 gm4Var = (gm4) this.b.get();
        sc3 sc3Var = (sc3) this.c.get();
        zq4 zq4Var = (zq4) this.d.get();
        vc0.j(bd4Var, "hintsViewProvider");
        vc0.j(gm4Var, "hintUseCase");
        vc0.j(sc3Var, "qualifiedSchedulers");
        vc0.j(zq4Var, "viewModelTransformer");
        return new pp5(bd4Var, gm4Var, sc3Var, zq4Var);
    }
}
