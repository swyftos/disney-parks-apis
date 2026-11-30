package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ou5 extends ep4 {
    public final bd4 a;
    public final pq2 b;

    public ou5(bd4 bd4Var, pq2 pq2Var) {
        this.a = bd4Var;
        this.b = pq2Var;
    }

    @Override // com.snap.camerakit.internal.ep4
    public final void o(j73 j73Var) {
        if (oo4.a(this.a, this.b, j73Var)) {
            return;
        }
        this.a.d(new qk5(j73Var, this.b));
    }
}
