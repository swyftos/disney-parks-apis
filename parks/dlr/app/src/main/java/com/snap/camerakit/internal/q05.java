package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class q05 extends dz0 {
    public final pq2 b;
    public final int c;

    public q05(bd4 bd4Var, pq2 pq2Var, int i) {
        super(bd4Var);
        this.b = pq2Var;
        this.c = i;
    }

    @Override // com.snap.camerakit.internal.bd4
    public final void d0(ik3 ik3Var) {
        if (ra.a(this.a, ik3Var, this.b)) {
            return;
        }
        this.a.d(new qq4(ik3Var, this.b, this.c));
    }
}
