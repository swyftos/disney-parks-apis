package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class a4 implements yd1 {
    public final pm0 a;
    public final yd1 b;
    public final yd1 c;

    public a4(pm0 pm0Var, yd1 yd1Var, yd1 yd1Var2) {
        this.a = pm0Var;
        this.b = yd1Var;
        this.c = yd1Var2;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        bd4 bd4Var = (bd4) this.a.a;
        sy syVar = (sy) this.b.get();
        sc3 sc3Var = (sc3) this.c.get();
        vc0.j(bd4Var, "viewProvider");
        vc0.j(syVar, "useCase");
        vc0.j(sc3Var, "qualifiedSchedulers");
        return new si0(bd4Var, syVar, sc3Var);
    }
}
