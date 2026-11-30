package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class v05 extends wo4 {
    public final pq2 c;

    public v05(ae2 ae2Var, pq2 pq2Var) {
        super(ae2Var);
        this.c = pq2Var;
    }

    @Override // com.snap.camerakit.internal.ae2
    public final void B(ku3 ku3Var) {
        if (ku3Var instanceof o91) {
            this.b.u(new wg4((o91) ku3Var, this.c));
        } else {
            this.b.u(new xq4(ku3Var, this.c));
        }
    }
}
