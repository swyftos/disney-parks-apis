package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kb5 extends wo4 {
    public final pq2 c;
    public final int d;

    public kb5(ae2 ae2Var, pq2 pq2Var, int i) {
        super(ae2Var);
        this.c = pq2Var;
        this.d = i;
    }

    @Override // com.snap.camerakit.internal.ae2
    public final void B(ku3 ku3Var) {
        if (c11.a(this.b, ku3Var, this.c)) {
            return;
        }
        this.b.u(new m15(ku3Var, this.c, this.d));
    }
}
