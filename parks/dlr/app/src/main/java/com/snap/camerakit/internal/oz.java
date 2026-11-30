package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class oz implements pq2 {
    public final /* synthetic */ hu0 a;
    public final /* synthetic */ gb2 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ rq4 d;
    public final /* synthetic */ hc e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ hx g;

    public oz(gb2 gb2Var, long j, rq4 rq4Var, hc hcVar, hu0 hu0Var, Object obj, hx hxVar) {
        this.b = gb2Var;
        this.c = j;
        this.d = rq4Var;
        this.e = hcVar;
        this.f = obj;
        this.g = hxVar;
        this.a = hu0Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        vc0.j((u92) obj, "it");
        return ep4.a(new ap(this.b, this.c, this.d, this.e, this.a, this.f, this.g));
    }
}
