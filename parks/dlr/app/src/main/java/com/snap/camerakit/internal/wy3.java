package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wy3 implements yd1 {
    public final yd1 a;
    public final qv1 b;
    public final pm0 c;

    public wy3(yd1 yd1Var, qv1 qv1Var, pm0 pm0Var) {
        this.a = yd1Var;
        this.b = qv1Var;
        this.c = pm0Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        la1 la1Var = (la1) this.a.get();
        bd4 bd4Var = (bd4) this.b.get();
        boolean zBooleanValue = ((Boolean) this.c.a).booleanValue();
        vc0.j(la1Var, "useCase");
        return new y52(la1Var, bd4Var, zBooleanValue);
    }
}
