package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class w05 implements pq2 {
    public final /* synthetic */ tb0 a;
    public final /* synthetic */ long b;

    public w05(tb0 tb0Var, long j) {
        this.a = tb0Var;
        this.b = j;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        gk gkVar = (gk) obj;
        vc0.j(gkVar, "it");
        return new u46(this.a, gkVar.a() - this.b);
    }
}
