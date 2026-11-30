package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class iz0 extends bd4 {
    public final bd4 a;
    public final bd4 b;

    public iz0(bd4 bd4Var, bd4 bd4Var2) {
        this.a = bd4Var;
        this.b = bd4Var2;
    }

    @Override // com.snap.camerakit.internal.bd4
    public final void d0(ik3 ik3Var) {
        lu luVar = new lu();
        ik3Var.c(luVar);
        this.b.d(new hp0(this, luVar, ik3Var));
    }
}
