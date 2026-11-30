package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fp4 implements yd1 {
    public final pm0 a;
    public final yd1 b;

    public fp4(pm0 pm0Var, yd1 yd1Var) {
        this.a = pm0Var;
        this.b = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        bd4 bd4Var = (bd4) this.a.a;
        gy gyVar = (gy) this.b.get();
        vc0.j(bd4Var, "appInBackground");
        vc0.j(gyVar, "cameraLifecycle");
        return bd4.u(new rc4(), gyVar, bd4Var);
    }
}
