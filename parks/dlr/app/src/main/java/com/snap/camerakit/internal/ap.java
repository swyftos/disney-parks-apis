package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ap implements h34 {
    public final /* synthetic */ hu0 a;
    public final /* synthetic */ gb2 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ rq4 d;
    public final /* synthetic */ hc e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ hx g;

    public ap(gb2 gb2Var, long j, rq4 rq4Var, hc hcVar, hu0 hu0Var, Object obj, hx hxVar) {
        this.b = gb2Var;
        this.c = j;
        this.d = rq4Var;
        this.e = hcVar;
        this.f = obj;
        this.g = hxVar;
        this.a = hu0Var;
    }

    @Override // com.snap.camerakit.internal.h34
    public final void a(gu guVar) {
        gb2 gb2Var = this.b;
        pe peVar = new pe(this.d, this.e, this.a, this.f, this.g);
        gb2Var.getClass();
        d04.b((m9) guVar, gb2Var.b(peVar));
        gb2.c(this.b, this.c);
    }
}
