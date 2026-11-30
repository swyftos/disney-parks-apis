package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class j36 implements yd1 {
    public final yd1 a;
    public final yd1 b;
    public final yd1 c;

    public j36(yd1 yd1Var, yd1 yd1Var2, yd1 yd1Var3) {
        this.a = yd1Var;
        this.b = yd1Var2;
        this.c = yd1Var3;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        zh0 zh0Var = (zh0) this.a.get();
        hx hxVar = (hx) this.b.get();
        bd4 bd4Var = (bd4) this.c.get();
        vc0.j(zh0Var, "persistenceRepository");
        vc0.j(hxVar, "launchParamsProvider");
        vc0.j(bd4Var, "userDataObservable");
        return new up4(zh0Var, hxVar, bd4Var);
    }
}
