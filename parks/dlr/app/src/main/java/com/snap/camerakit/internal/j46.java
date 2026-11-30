package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class j46 extends wo4 {
    public final pq2 c;
    public final int d;
    public final int e;

    public j46(ae2 ae2Var, pq2 pq2Var, int i, int i2) {
        super(ae2Var);
        this.c = pq2Var;
        this.d = i;
        this.e = i2;
    }

    @Override // com.snap.camerakit.internal.ae2
    public final void B(ku3 ku3Var) {
        if (c11.a(this.b, ku3Var, this.c)) {
            return;
        }
        this.b.u(new mu5(ku3Var, this.c, this.d, this.e));
    }
}
