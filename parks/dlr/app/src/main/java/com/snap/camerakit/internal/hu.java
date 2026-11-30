package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hu implements yd1 {
    public final yd1 a;
    public final yd1 b;
    public final pm0 c;

    public hu(pm0 pm0Var, yd1 yd1Var, yd1 yd1Var2) {
        this.a = yd1Var;
        this.b = yd1Var2;
        this.c = pm0Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        zh0 zh0Var = (zh0) this.a.get();
        lk lkVar = (lk) this.b.get();
        bd4 bd4Var = (bd4) this.c.a;
        vc0.j(zh0Var, "persistenceRepository");
        vc0.j(lkVar, "configurationRepository");
        vc0.j(bd4Var, "appInBackground");
        return new ib3(bd4Var, new qy4(zh0Var, lkVar));
    }
}
