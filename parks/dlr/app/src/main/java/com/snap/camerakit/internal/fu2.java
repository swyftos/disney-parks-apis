package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fu2 implements pq2 {
    public final /* synthetic */ d83 a;
    public final /* synthetic */ bd4 b;
    public final /* synthetic */ gm4 c;
    public final /* synthetic */ d83 d;

    public fu2(d83 d83Var, bd4 bd4Var, gm4 gm4Var, d83 d83Var2) {
        this.a = d83Var;
        this.b = bd4Var;
        this.c = gm4Var;
        this.d = d83Var2;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        ca caVar = (ca) obj;
        vc0.j(caVar, "initiated");
        return this.a.v0(new w92(this.c, this.d)).e0(this.b.e(new wj2(caVar)));
    }
}
