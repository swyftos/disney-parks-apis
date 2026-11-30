package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vx1 implements pq2 {
    public final /* synthetic */ a5 a;

    public vx1(a5 a5Var) {
        this.a = a5Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        qy2 qy2Var = (qy2) obj;
        vc0.j(qy2Var, "lensCore");
        return qy2Var.h().c().s0(new xn1(this.a, qy2Var));
    }
}
