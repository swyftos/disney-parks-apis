package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ho5 implements h34 {
    public final /* synthetic */ we a;
    public final /* synthetic */ gb2 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ rq4 d;
    public final /* synthetic */ hc e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ hx g;

    public ho5(gb2 gb2Var, long j, rq4 rq4Var, hc hcVar, we weVar, Object obj, hx hxVar) {
        this.b = gb2Var;
        this.c = j;
        this.d = rq4Var;
        this.e = hcVar;
        this.f = obj;
        this.g = hxVar;
        this.a = weVar;
    }

    @Override // com.snap.camerakit.internal.h34
    public final void a(gu guVar) {
        gb2 gb2Var = this.b;
        je5 je5Var = new je5(this.d, this.e, this.a, this.f, this.g);
        gb2Var.getClass();
        d04.b((m9) guVar, gb2Var.b(je5Var));
        gb2.c(this.b, this.c);
    }
}
