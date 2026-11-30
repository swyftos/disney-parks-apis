package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ok3 extends wo4 {
    public final y22 c;
    public final boolean d;

    public ok3(ae2 ae2Var, y22 y22Var, boolean z) {
        super(ae2Var);
        this.c = y22Var;
        this.d = z;
    }

    @Override // com.snap.camerakit.internal.ae2
    public final void B(ku3 ku3Var) {
        ms1 ms1VarK = this.c.k();
        q93 q93Var = new q93(ku3Var, ms1VarK, this.b, this.d);
        ku3Var.d(q93Var);
        ms1VarK.c(q93Var);
    }
}
