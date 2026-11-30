package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xb5 implements d03 {
    public final xr4 a;
    public final yd1 b;

    public xb5(w63 w63Var, z04 z04Var) {
        xr4 xr4Var = new xr4(w63Var);
        this.a = xr4Var;
        this.b = new z02(new yv0(xr4Var, new z02(new n51(new pm0(z04Var), new a25(w63Var)))));
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        return rf2.a(this);
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        return ((d03) this.b.get()).b();
    }
}
