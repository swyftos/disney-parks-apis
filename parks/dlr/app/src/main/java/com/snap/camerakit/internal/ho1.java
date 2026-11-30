package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ho1 implements f72 {
    public final /* synthetic */ gb2 a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ hu0 c;
    public final /* synthetic */ hc d;
    public final /* synthetic */ hx e;
    public final /* synthetic */ sv0 f;

    public ho1(gb2 gb2Var, Object obj, hu0 hu0Var, hc hcVar, hx hxVar, sv0 sv0Var) {
        this.a = gb2Var;
        this.b = obj;
        this.c = hu0Var;
        this.d = hcVar;
        this.e = hxVar;
        this.f = sv0Var;
    }

    @Override // com.snap.camerakit.internal.f72
    public final Object get() {
        long jA = gb2.a(this.a);
        st1 st1Var = (st1) this.b;
        fu0.a.a("DefaultFilterApplicator", "requesting uri for " + st1Var, new Object[0]);
        return wj3.k(new d84(this.f, st1Var)).f(new fu4(this.f, st1Var)).q(new a41(this.a, jA)).f(new be1(this.c, jA, this.b, this.d, this.e));
    }
}
