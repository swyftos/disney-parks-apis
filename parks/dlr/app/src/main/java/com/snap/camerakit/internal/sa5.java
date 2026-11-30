package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sa5 implements yd1 {
    public final pm0 a;
    public final yd1 b;

    public sa5(pm0 pm0Var, yd1 yd1Var) {
        this.a = pm0Var;
        this.b = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        z04 z04Var = (z04) this.a.a;
        sc3 sc3Var = (sc3) this.b.get();
        vc0.j(z04Var, "resourceResolver");
        vc0.j(sc3Var, "qualifiedSchedulers");
        return new ku5(new tn1(z04Var, sc3Var));
    }
}
