package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qg1 implements pq2 {
    public final /* synthetic */ tb0 a;

    public qg1(tb0 tb0Var) {
        this.a = tb0Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        bd4 bd4Var = (bd4) obj;
        vc0.j(bd4Var, "events");
        return bd4Var.P(ca.class).e(new ic0(this.a)).v0(new r61(bd4Var, this.a));
    }
}
