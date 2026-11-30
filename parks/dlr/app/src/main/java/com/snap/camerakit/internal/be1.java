package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class be1 implements pq2 {
    public final /* synthetic */ hu0 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ hc d;
    public final /* synthetic */ hx e;

    public be1(hu0 hu0Var, long j, Object obj, hc hcVar, hx hxVar) {
        this.a = hu0Var;
        this.b = j;
        this.c = obj;
        this.d = hcVar;
        this.e = hxVar;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        vc0.j(obj, "it");
        hu0 hu0Var = this.a;
        long j = this.b;
        y56 y56Var = new y56(this.c, obj);
        hc hcVar = this.d;
        hx hxVar = this.e;
        hu0Var.getClass();
        vc0.j(hcVar, "onStarted");
        vc0.j(hxVar, "onFinished");
        if (!hu0Var.d.i) {
            return wj3.o(new tj0(hu0Var.d, j, hcVar, hu0Var, y56Var, hxVar));
        }
        ar4 ar4VarM = wj3.m(Boolean.FALSE);
        gb2.c(hu0Var.d, j);
        return ar4VarM;
    }
}
