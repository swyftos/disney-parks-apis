package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class c2 implements yd1 {
    public final qb5 a;
    public final yd1 b;

    public c2(qb5 qb5Var, yd1 yd1Var) {
        this.a = qb5Var;
        this.b = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        lk lkVar = (lk) this.a.get();
        z04 z04Var = (z04) this.b.get();
        vc0.j(z04Var, "resourceResolver");
        return (m42) vi0.c(ce2.a(new h2(lkVar), new fm0(z04Var, bg5.a, tv.a)));
    }
}
