package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yv0 implements yd1 {
    public final xr4 a;
    public final yd1 b;

    public yv0(xr4 xr4Var, yd1 yd1Var) {
        this.a = xr4Var;
        this.b = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        bd4 bd4Var = (bd4) this.a.get();
        jf3 jf3Var = (jf3) this.b.get();
        vc0.j(jf3Var, "remoteAssetsRepository");
        return new qh4(bd4Var, jf3Var);
    }
}
