package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class na5 extends wo4 {
    public final b31 c;

    public na5(ae2 ae2Var, b31 b31Var) {
        super(ae2Var);
        this.c = b31Var;
    }

    @Override // com.snap.camerakit.internal.ae2
    public final void B(ku3 ku3Var) {
        if (ku3Var instanceof o91) {
            this.b.u(new oq4((o91) ku3Var, this.c));
        } else {
            this.b.u(new o05(ku3Var, this.c));
        }
    }
}
