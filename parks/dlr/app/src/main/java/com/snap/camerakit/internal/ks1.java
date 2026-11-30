package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ks1 implements b31 {
    public final /* synthetic */ qe2 a;

    public ks1(qe2 qe2Var) {
        this.a = qe2Var;
    }

    @Override // com.snap.camerakit.internal.b31
    public final boolean b(Object obj) {
        sz0 sz0Var = (sz0) obj;
        vc0.j(sz0Var, "it");
        return (sz0Var instanceof gk) && vc0.f(((gk) sz0Var).a, this.a.a());
    }
}
