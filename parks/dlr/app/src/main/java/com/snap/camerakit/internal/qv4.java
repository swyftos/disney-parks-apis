package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qv4 implements yd1 {
    public final pm0 a;

    public qv4(pm0 pm0Var) {
        this.a = pm0Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        qb4 qb4Var = (qb4) this.a.a;
        vc0.j(qb4Var, "mediaRepository");
        return new la1(qb4Var);
    }
}
