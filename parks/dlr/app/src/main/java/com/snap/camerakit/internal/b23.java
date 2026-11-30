package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class b23 implements d03 {
    public final bd4 a;
    public final ro b;
    public final sc3 c;

    public b23(bd4 bd4Var, ro roVar, sc3 sc3Var) {
        this.a = bd4Var;
        this.b = roVar;
        this.c = sc3Var;
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        return rf2.a(this);
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        nj1 nj1Var = new nj1();
        d05 d05VarI = k93.b(this.a, bd4.E(bd4.j0(mp.a), ((bd4) this.b.d.getValue()).q0(new pq2() { // from class: com.snap.camerakit.internal.xm3
            @Override // com.snap.camerakit.internal.pq2
            public final /* synthetic */ Object a(Object obj) {
                return yb3.b.a(obj);
            }
        }))).I(((a5) this.c).k);
        es2 es2Var = es2.a;
        mv3 mv3Var = oi4.e;
        nj1Var.a(d05VarI.i(es2Var, mv3Var, oi4.c));
        nj1Var.a(wj3.m(ru4.a).g(this.b.b(), mv3Var));
        return nj1Var;
    }
}
