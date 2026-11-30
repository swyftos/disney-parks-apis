package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class g73 extends dz0 {
    public final pq2 b;
    public final int c;
    public final v53 d;

    public g73(bd4 bd4Var, pq2 pq2Var, int i, v53 v53Var) {
        super(bd4Var);
        this.b = pq2Var;
        this.d = v53Var;
        this.c = Math.max(8, i);
    }

    @Override // com.snap.camerakit.internal.bd4
    public final void d0(ik3 ik3Var) {
        if (ra.a(this.a, ik3Var, this.b)) {
            return;
        }
        if (this.d == v53.IMMEDIATE) {
            this.a.d(new nx2(new jz0(ik3Var), this.b, this.c));
        } else {
            this.a.d(new ad2(ik3Var, this.b, this.c, this.d == v53.END));
        }
    }
}
