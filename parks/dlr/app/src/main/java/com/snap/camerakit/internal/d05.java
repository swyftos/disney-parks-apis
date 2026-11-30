package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class d05 extends dz0 {
    public final y22 b;
    public final int c;

    public d05(bd4 bd4Var, y22 y22Var, int i) {
        super(bd4Var);
        this.b = y22Var;
        this.c = i;
    }

    @Override // com.snap.camerakit.internal.bd4
    public final void d0(ik3 ik3Var) {
        y22 y22Var = this.b;
        if (y22Var instanceof fo3) {
            this.a.d(ik3Var);
        } else {
            this.a.d(new dq4(ik3Var, y22Var.k(), this.c));
        }
    }
}
