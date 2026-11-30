package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class h01 implements qy2 {
    public final qy2 a;
    public final iy2 b;
    public final s72 c;
    public final ao2 d;
    public final px1 e;

    public h01(qy2 qy2Var, iy2 iy2Var, s72 s72Var) {
        vc0.j(qy2Var, "lensCore");
        vc0.j(iy2Var, "filterApplicatorTransformer");
        vc0.j(s72Var, "presetProcessorTransformer");
        this.a = qy2Var;
        this.b = iy2Var;
        this.c = s72Var;
        this.d = (ao2) iy2Var.a(qy2Var.h());
        px1 px1VarL = qy2Var.l();
        vc0.j(px1VarL, "presetProcessor");
        this.e = px1VarL;
    }

    @Override // com.snap.camerakit.internal.qy2
    public final ue1 a() {
        return this.a.a();
    }

    @Override // com.snap.camerakit.internal.qy2
    public final nh2 b() {
        return this.a.b();
    }

    @Override // com.snap.camerakit.internal.qy2
    public final b80 e() {
        return this.a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!h01.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        vc0.g(obj, "null cannot be cast to non-null type com.snap.camerakit.lenses.core.LensCoreWithTransformers");
        h01 h01Var = (h01) obj;
        return vc0.f(this.a, h01Var.a) && vc0.f(this.b, h01Var.b);
    }

    @Override // com.snap.camerakit.internal.qy2
    public final r3 f() {
        return this.a.f();
    }

    @Override // com.snap.camerakit.internal.qy2
    public final t64 g() {
        return this.a.g();
    }

    @Override // com.snap.camerakit.internal.qy2
    public final ao2 h() {
        return this.d;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @Override // com.snap.camerakit.internal.qy2
    public final hm1 i() {
        return this.a.i();
    }

    @Override // com.snap.camerakit.internal.qy2
    public final iu2 k() {
        return this.a.k();
    }

    @Override // com.snap.camerakit.internal.qy2
    public final px1 l() {
        return this.e;
    }

    @Override // com.snap.camerakit.internal.qy2
    public final rw2 n() {
        return this.a.n();
    }

    @Override // com.snap.camerakit.internal.qy2
    public final mx p() {
        return this.a.p();
    }

    @Override // com.snap.camerakit.internal.qy2
    public final yn1 q() {
        return this.a.q();
    }

    @Override // com.snap.camerakit.internal.qy2
    public final k9 r() {
        return this.a.r();
    }

    @Override // com.snap.camerakit.internal.qy2
    public final uk4 s() {
        return this.a.s();
    }

    @Override // com.snap.camerakit.internal.qy2
    public final v35 t() {
        return this.a.t();
    }

    public final String toString() {
        return "LensCoreWithTransformers(lensCore=" + this.a + ", filterApplicatorTransformer=" + this.b + ", presetProcessorTransformer=" + this.c + ')';
    }

    @Override // com.snap.camerakit.internal.qy2
    public final ze5 u() {
        return this.a.u();
    }

    @Override // com.snap.camerakit.internal.qy2
    public final de3 v() {
        return this.a.v();
    }
}
