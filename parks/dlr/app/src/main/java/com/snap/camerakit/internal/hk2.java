package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hk2 implements pq2 {
    public final /* synthetic */ p43 a;

    public hk2(p43 p43Var) {
        this.a = p43Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        qy2 qy2Var = (qy2) obj;
        vc0.j(qy2Var, "lensCore");
        fk1 fk1VarB0 = qy2Var.h().c().q0(vb0.a).f0().r0().B0();
        return new rq0(qy2Var.h().c().e(sg.a)).u0(new fr(fk1VarB0)).v0(new t10(new f02(this.a.b.q0(ia2.a).f0().r0().B0(), qy2Var, fk1VarB0)));
    }
}
