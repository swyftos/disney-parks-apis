package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class n95 implements yd1 {
    public final pm0 a;
    public final yd1 b;

    public n95(pm0 pm0Var, yd1 yd1Var) {
        this.a = pm0Var;
        this.b = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        hx hxVar = (hx) this.a.a;
        bd4 bd4Var = (bd4) this.b.get();
        vc0.j(hxVar, "lensRepositoryTransformer");
        vc0.j(bd4Var, "adjustmentToLensBindings");
        return (b56) vi0.c((b56) hxVar.a(new nn2(bd4Var.q0(tx2.a).n(sv3.LATEST))));
    }
}
