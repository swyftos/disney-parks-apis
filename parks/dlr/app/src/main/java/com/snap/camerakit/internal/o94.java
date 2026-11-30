package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class o94 implements yd1 {
    public final yd1 a;
    public final yd1 b;
    public final yd1 c;

    public o94(yd1 yd1Var, yd1 yd1Var2, yd1 yd1Var3) {
        this.a = yd1Var;
        this.b = yd1Var2;
        this.c = yd1Var3;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        sc3 sc3Var = (sc3) this.a.get();
        bd4 bd4Var = (bd4) this.b.get();
        la1 la1Var = (la1) this.c.get();
        vc0.j(sc3Var, "qualifiedSchedulers");
        vc0.j(bd4Var, "viewProvider");
        vc0.j(la1Var, "useCase");
        return new ma5(bd4Var, la1Var, sc3Var);
    }
}
