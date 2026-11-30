package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class uf0 implements d03 {
    public final bd4 a;
    public final r42 b;
    public final sc3 c;

    public uf0(bd4 bd4Var, r42 r42Var, sc3 sc3Var) {
        this.a = bd4Var;
        this.b = r42Var;
        this.c = sc3Var;
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        return rf2.a(this);
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        fk1 fk1VarT0 = ((bd4) this.b.d.getValue()).J(100L, TimeUnit.MILLISECONDS, ((a5) this.c).g).q0(w50.a).f0().t0();
        return bd4.u(va1.a, fk1VarT0, this.a.M(fk1VarT0.e(nv.a))).I(((a5) this.c).k).i(sk.a, oi4.e, oi4.c);
    }
}
