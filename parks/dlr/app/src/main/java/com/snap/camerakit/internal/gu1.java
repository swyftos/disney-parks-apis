package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gu1 extends wo4 {
    public final mo2 c;
    public final ig2 d;
    public final jz4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gu1(ae2 ae2Var, mo2 mo2Var, jz4 jz4Var) {
        super(ae2Var);
        ig2 ig2Var = oi4.f;
        this.c = mo2Var;
        this.d = ig2Var;
        this.e = jz4Var;
    }

    @Override // com.snap.camerakit.internal.ae2
    public final void B(ku3 ku3Var) {
        this.b.u(new kk1(ku3Var, this.c, this.d, this.e));
    }
}
