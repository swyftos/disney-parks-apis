package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nk3 implements f72 {
    public final /* synthetic */ gb2 a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ jp2 c;
    public final /* synthetic */ hc d;
    public final /* synthetic */ hx e;
    public final /* synthetic */ lh4 f;

    public nk3(gb2 gb2Var, Object obj, jp2 jp2Var, hc hcVar, hx hxVar, lh4 lh4Var) {
        this.a = gb2Var;
        this.b = obj;
        this.c = jp2Var;
        this.d = hcVar;
        this.e = hxVar;
        this.f = lh4Var;
    }

    @Override // com.snap.camerakit.internal.f72
    public final Object get() {
        gr grVarB;
        wj3 wj3VarM;
        jd1 jd1Var = (jd1) this.b;
        if (jd1Var instanceof cj0) {
            grVarB = ((cj0) jd1Var).b();
        } else {
            grVarB = jd1Var instanceof nt0 ? ((nt0) jd1Var).a : null;
        }
        if (grVarB instanceof i06) {
            i06 i06Var = (i06) grVarB;
            wj3VarM = wj3.k(new lw(this.f, i06Var)).f(new qg0(this.f, i06Var));
        } else {
            wj3VarM = wj3.m(d30.a);
        }
        return wj3VarM.s(new dr0(this.f)).q(new rz2(this.a, Long.MIN_VALUE)).f(new p93(this.c, Long.MIN_VALUE, this.b, this.d, this.e));
    }
}
