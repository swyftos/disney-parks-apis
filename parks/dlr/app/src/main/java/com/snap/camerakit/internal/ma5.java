package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ma5 implements d03 {
    public final bd4 a;
    public final la1 b;
    public final sc3 c;

    public ma5(bd4 bd4Var, la1 la1Var, sc3 sc3Var) {
        this.a = bd4Var;
        this.b = la1Var;
        this.c = sc3Var;
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        return rf2.a(this);
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        nj1 nj1Var = new nj1();
        fk1 fk1VarT0 = ((bd4) this.b.d.getValue()).e(n05.a).q0(new pq2() { // from class: com.snap.camerakit.internal.i46
            @Override // com.snap.camerakit.internal.pq2
            public final /* synthetic */ Object a(Object obj) {
                return lu5.b.a(obj);
            }
        }).f0().t0();
        iz0 iz0VarM = this.a.M(fk1VarT0.e(nq4.a));
        d05 d05VarI = k93.b(iz0VarM, fk1VarT0).I(((a5) this.c).k);
        lt3 lt3Var = lt3.a;
        mv3 mv3Var = oi4.e;
        jw1 jw1Var = oi4.c;
        nj1Var.a(d05VarI.i(lt3Var, mv3Var, jw1Var));
        nj1Var.a(iz0VarM.I(((a5) this.c).k).v0(o44.a).v0(og4.a).i(this.b.c, mv3Var, jw1Var));
        return nj1Var;
    }
}
