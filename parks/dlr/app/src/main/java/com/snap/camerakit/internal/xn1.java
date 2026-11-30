package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xn1 implements pq2 {
    public final /* synthetic */ a5 a;
    public final /* synthetic */ qy2 b;

    public xn1(a5 a5Var, qy2 qy2Var) {
        this.a = a5Var;
        this.b = qy2Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        bd4 bd4Var = (bd4) obj;
        vc0.j(bd4Var, "lifecycle");
        return bd4Var.P(l0.class).c0(new rd1(this.a, bd4Var, this.b));
    }
}
