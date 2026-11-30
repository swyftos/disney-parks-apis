package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ga5 implements yd1 {
    public final yd1 a;
    public final z1 b;
    public final yd1 c;

    public ga5(z1 z1Var, yd1 yd1Var, yd1 yd1Var2) {
        this.a = yd1Var;
        this.b = z1Var;
        this.c = yd1Var2;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        ml5 ml5Var = (ml5) this.a.get();
        yq5 yq5Var = (yq5) this.b.get();
        bd4 bd4Var = (bd4) this.c.get();
        vc0.j(ml5Var, "okHttpLensWebSocketHandler");
        vc0.j(bd4Var, "lensCore");
        return new rr3(yq5Var, ml5Var, bd4Var);
    }
}
