package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class o60 extends dz0 {
    public final n3 b;
    public final qo2 c;

    public o60(n3 n3Var, bd4 bd4Var, qo2 qo2Var) {
        super(bd4Var);
        this.b = n3Var;
        this.c = qo2Var;
    }

    @Override // com.snap.camerakit.internal.bd4
    public final void d0(ik3 ik3Var) {
        jz0 jz0Var = new jz0(ik3Var);
        rl rlVar = new rl(jz0Var, this.b);
        jz0Var.c(rlVar);
        this.c.d(new gw(rlVar));
        this.a.d(rlVar);
    }
}
