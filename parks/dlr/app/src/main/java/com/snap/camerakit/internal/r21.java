package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class r21 implements yd1 {
    public final yd1 a;

    public r21(yd1 yd1Var) {
        this.a = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        x45 x45Var = (x45) this.a.get();
        vc0.j(x45Var, "rankingDataAppendingInterceptor");
        return new jl3(x45Var);
    }
}
