package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hr4 implements pq2 {
    public final /* synthetic */ h15 a;

    public hr4(h15 h15Var) {
        this.a = h15Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        qy2 qy2Var = (qy2) obj;
        vc0.j(qy2Var, "lensCore");
        bd4 bd4VarC = qy2Var.h().c();
        bd4 bd4Var = this.a.b;
        Boolean bool = Boolean.FALSE;
        bd4 bd4VarE = bd4.E(bd4.j0(bool), bd4Var);
        vc0.k(bd4VarC, "source1");
        return bd4.u(va1.a, bd4VarE, bd4VarC).f(bool, new h54(this.a)).f0().w0(new hh4(this.a, qy2Var));
    }
}
