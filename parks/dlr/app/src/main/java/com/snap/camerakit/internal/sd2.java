package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sd2 implements yd1 {
    public final yd1 a;

    public sd2(yd1 yd1Var) {
        this.a = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        qb4 qb4Var = (qb4) this.a.get();
        vc0.j(qb4Var, "defaultLensMediaProcessor");
        return bd4.j0(qb4Var);
    }
}
