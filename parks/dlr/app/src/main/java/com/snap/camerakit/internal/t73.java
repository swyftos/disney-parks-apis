package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class t73 implements yd1 {
    public final pm0 a;
    public final yd1 b;
    public final yd1 c;
    public final yd1 d;

    public t73(pm0 pm0Var, yd1 yd1Var, yd1 yd1Var2, yd1 yd1Var3) {
        this.a = pm0Var;
        this.b = yd1Var;
        this.c = yd1Var2;
        this.d = yd1Var3;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        return u24.g((u26) this.a.a, this.b, this.c, (nj1) this.d.get());
    }
}
