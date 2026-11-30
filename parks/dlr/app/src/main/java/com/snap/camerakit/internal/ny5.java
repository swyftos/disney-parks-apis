package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ny5 implements pq2 {
    public final /* synthetic */ we a;
    public final /* synthetic */ gb2 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ rq4 d;
    public final /* synthetic */ hc e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ hx g;

    public ny5(gb2 gb2Var, long j, rq4 rq4Var, hc hcVar, we weVar, Object obj, hx hxVar) {
        this.b = gb2Var;
        this.c = j;
        this.d = rq4Var;
        this.e = hcVar;
        this.f = obj;
        this.g = hxVar;
        this.a = weVar;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        vc0.j((u92) obj, "it");
        return ep4.a(new ho5(this.b, this.c, this.d, this.e, this.a, this.f, this.g));
    }
}
