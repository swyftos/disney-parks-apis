package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class g60 extends bd4 {
    public final bd4 a;
    public final pq2 b;

    public g60(bd4 bd4Var, pq2 pq2Var) {
        this.a = bd4Var;
        this.b = pq2Var;
    }

    @Override // com.snap.camerakit.internal.bd4
    public final void d0(ik3 ik3Var) {
        if (oo4.b(this.a, this.b, ik3Var)) {
            return;
        }
        this.a.d(new zv(ik3Var, this.b));
    }
}
