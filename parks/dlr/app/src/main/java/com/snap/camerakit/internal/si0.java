package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class si0 implements d03 {
    public final bd4 a;
    public final sy b;
    public final sc3 c;

    public si0(bd4 bd4Var, sy syVar, sc3 sc3Var) {
        this.a = bd4Var;
        this.b = syVar;
        this.c = sc3Var;
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        return rf2.a(this);
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        fu0.a.a("DefaultTextInputPresenter", "attach", new Object[0]);
        nj1 nj1Var = new nj1();
        fk1 fk1VarT0 = this.b.d.q0(s80.a).f0().t0();
        iz0 iz0VarM = this.a.M(fk1VarT0.e(jy.a));
        s32 s32VarF0 = iz0VarM.I(((a5) this.c).k).v0(p3.a).q0(od.a).f0();
        mo2 mo2VarB = this.b.b();
        mv3 mv3Var = oi4.e;
        jw1 jw1Var = oi4.c;
        nj1Var.a(s32VarF0.i(mo2VarB, mv3Var, jw1Var));
        nj1Var.a(k93.b(iz0VarM, fk1VarT0).I(((a5) this.c).k).i(un.a, mv3Var, jw1Var));
        return nj1Var;
    }
}
