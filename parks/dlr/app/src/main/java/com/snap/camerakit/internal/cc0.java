package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cc0 implements pq2 {
    public final /* synthetic */ l61 a;
    public final /* synthetic */ in3 b;

    public cc0(l61 l61Var, in3 in3Var) {
        this.a = l61Var;
        this.b = in3Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        qy2 qy2Var = (qy2) obj;
        vc0.j(qy2Var, "lensCore");
        return qy2Var.h().c().P(k50.class).y(new a20(this.a, qy2Var, this.b));
    }
}
