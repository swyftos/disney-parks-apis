package com.snap.camerakit.internal;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class u76 implements pq2 {
    public final /* synthetic */ boolean a;

    public u76(boolean z) {
        this.a = z;
    }

    public static final uk4 b(qy2 qy2Var) {
        vc0.j(qy2Var, "$lensCore");
        return qy2Var.s();
    }

    @Override // com.snap.camerakit.internal.pq2
    public final qo2 a(final qy2 qy2Var) {
        vc0.j(qy2Var, "lensCore");
        fk1 fk1VarB0 = new iu1(qy2Var.h().c().f(d30.a, zx5.a)).f0().r0().B0();
        return bd4.s(new Callable() { // from class: com.snap.camerakit.internal.t76
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return u76.b(qy2Var);
            }
        }).w(fk1VarB0.v0(ep2.a)).v0(new un5(fk1VarB0, this.a)).n0(mo5.a).f0();
    }
}
