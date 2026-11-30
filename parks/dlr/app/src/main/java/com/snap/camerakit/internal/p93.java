package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class p93 implements pq2 {
    public final /* synthetic */ jp2 a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ hc c;
    public final /* synthetic */ hx d;

    public p93(jp2 jp2Var, long j, Object obj, hc hcVar, hx hxVar) {
        this.a = jp2Var;
        this.b = obj;
        this.c = hcVar;
        this.d = hxVar;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        vc0.j(obj, "it");
        return this.a.b(new y56(this.b, obj), this.c, this.d);
    }
}
