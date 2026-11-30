package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ea1 extends wo4 {
    public final ra3 c;
    public final uy0 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ea1(ae2 ae2Var) {
        super(ae2Var);
        ra3 ra3Var = oi4.a;
        uy0 uy0Var = s81.a;
        this.c = ra3Var;
        this.d = uy0Var;
    }

    @Override // com.snap.camerakit.internal.ae2
    public final void B(ku3 ku3Var) {
        if (ku3Var instanceof o91) {
            this.b.u(new iq0((o91) ku3Var, this.c, this.d));
        } else {
            this.b.u(new g01(ku3Var, this.c, this.d));
        }
    }
}
