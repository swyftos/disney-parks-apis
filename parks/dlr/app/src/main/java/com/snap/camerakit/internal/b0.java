package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class b0 implements d03 {
    public final op3 a;

    public b0(op3 op3Var) {
        this.a = op3Var;
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        return rf2.a(this);
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        bd4 bd4VarE = this.a.e();
        vc0.j(bd4VarE, "<this>");
        bd4 bd4VarV0 = bd4VarE.v0(ep2.a);
        bd4 bd4VarE2 = this.a.e();
        bd4VarE2.getClass();
        return bd4VarV0.t(new rq0(bd4VarE2).h0(new h36(this))).i(oi4.d, oi4.e, oi4.c);
    }
}
