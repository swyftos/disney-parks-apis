package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ys0 implements yd1 {
    public final pm0 a;
    public final yd1 b;
    public final yd1 c;

    public ys0(pm0 pm0Var, yd1 yd1Var, yd1 yd1Var2) {
        this.a = pm0Var;
        this.b = yd1Var;
        this.c = yd1Var2;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        bd4 bd4Var = (bd4) this.a.a;
        sc3 sc3Var = (sc3) this.b.get();
        r42 r42Var = (r42) this.c.get();
        vc0.j(bd4Var, "viewProvider");
        vc0.j(sc3Var, "qualifiedSchedulers");
        vc0.j(r42Var, "loadingOverlayUseCase");
        return new uf0(bd4Var, r42Var, sc3Var);
    }
}
