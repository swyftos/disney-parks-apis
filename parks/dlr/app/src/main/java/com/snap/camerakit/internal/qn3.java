package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qn3 implements yd1 {
    public final lh0 a;
    public final pm0 b;

    public qn3(lh0 lh0Var, pm0 pm0Var) {
        this.a = lh0Var;
        this.b = pm0Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        bd4 bd4Var = (bd4) this.a.get();
        bd4 bd4Var2 = (bd4) this.b.a;
        vc0.j(bd4Var2, "consumeTouchesWhen");
        return new ro(bd4Var, bd4Var2);
    }
}
