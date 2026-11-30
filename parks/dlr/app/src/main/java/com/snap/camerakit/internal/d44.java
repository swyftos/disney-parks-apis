package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class d44 implements pq2 {
    public final /* synthetic */ fg4 a;
    public final /* synthetic */ hc b;
    public final /* synthetic */ hx c;

    public d44(fg4 fg4Var, hc hcVar, hx hxVar) {
        this.a = fg4Var;
        this.b = hcVar;
        this.c = hxVar;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        st1 st1Var = (st1) obj;
        vc0.j(st1Var, "request");
        return this.a.a.f().b(st1Var, this.b, this.c);
    }
}
