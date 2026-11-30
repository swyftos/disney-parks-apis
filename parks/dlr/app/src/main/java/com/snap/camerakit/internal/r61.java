package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class r61 implements pq2 {
    public final /* synthetic */ bd4 a;
    public final /* synthetic */ tb0 b;

    public r61(bd4 bd4Var, tb0 tb0Var) {
        this.a = bd4Var;
        this.b = tb0Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        ca caVar = (ca) obj;
        vc0.j(caVar, "initiated");
        return new rq0(this.a.P(k50.class).e(new qm0(this.b))).q0(new yw0(caVar.a()));
    }
}
