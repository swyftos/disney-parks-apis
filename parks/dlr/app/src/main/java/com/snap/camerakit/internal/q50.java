package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class q50 implements yd1 {
    public final yd1 a;
    public final g56 b;

    public q50(yd1 yd1Var, g56 g56Var) {
        this.a = yd1Var;
        this.b = g56Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        bd4 bd4Var = (bd4) this.a.get();
        cs1 cs1Var = (cs1) this.b.get();
        vc0.j(bd4Var, "lensLoadingLatency");
        return new un0(new s6(bd4Var, cs1Var));
    }
}
