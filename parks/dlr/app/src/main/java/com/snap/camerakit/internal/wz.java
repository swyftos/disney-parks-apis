package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wz implements pq2 {
    public final /* synthetic */ we a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ hc d;
    public final /* synthetic */ hx e;

    public wz(we weVar, long j, Object obj, hc hcVar, hx hxVar) {
        this.a = weVar;
        this.b = j;
        this.c = obj;
        this.d = hcVar;
        this.e = hxVar;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        vc0.j(obj, "it");
        we weVar = this.a;
        long j = this.b;
        y56 y56Var = new y56(this.c, obj);
        hc hcVar = this.d;
        hx hxVar = this.e;
        weVar.getClass();
        vc0.j(hcVar, "onStarted");
        vc0.j(hxVar, "onFinished");
        if (!weVar.d.i) {
            return wj3.o(new w4(weVar.d, j, hcVar, weVar, y56Var, hxVar));
        }
        ar4 ar4VarM = wj3.m(y7.a);
        gb2.c(weVar.d, j);
        return ar4VarM;
    }
}
