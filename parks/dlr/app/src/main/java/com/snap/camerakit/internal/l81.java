package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class l81 implements zq4 {
    public final bd4 a;
    public final m50 b;
    public final a5 c;
    public final hx d;

    public l81(bd4 bd4Var, m50 m50Var, a5 a5Var) {
        f40 f40Var = f40.b;
        this.a = bd4Var;
        this.b = m50Var;
        this.c = a5Var;
        this.d = f40Var;
    }

    @Override // com.snap.camerakit.internal.zq4
    public final qo2 a(bd4 bd4Var) {
        vc0.j(bd4Var, "upstream");
        return bd4.A(bd4Var, this.a, bd4.E(bd4.j0(o00.g), this.b).q0(py0.a).f0()).I(this.c.k).q0(new ce0(this)).m(oo0.a);
    }
}
