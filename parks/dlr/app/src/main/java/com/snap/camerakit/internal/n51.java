package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class n51 implements yd1 {
    public final pm0 a;
    public final a25 b;

    public n51(pm0 pm0Var, a25 a25Var) {
        this.a = pm0Var;
        this.b = a25Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        z04 z04Var = (z04) this.a.a;
        b56 b56Var = (b56) this.b.get();
        vc0.j(z04Var, "resourceResolver");
        return new jf3(z04Var, b56Var);
    }
}
