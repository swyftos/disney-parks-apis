package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ru extends dz0 {
    public final pq2 b;
    public final int c;
    public final int d;

    public ru(bd4 bd4Var, pq2 pq2Var, int i, int i2) {
        super(bd4Var);
        this.b = pq2Var;
        this.c = i;
        this.d = i2;
    }

    @Override // com.snap.camerakit.internal.bd4
    public final void d0(ik3 ik3Var) {
        if (ra.a(this.a, ik3Var, this.b)) {
            return;
        }
        this.a.d(new bk(ik3Var, this.b, this.c, this.d));
    }
}
