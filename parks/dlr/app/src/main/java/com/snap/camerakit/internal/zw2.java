package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zw2 extends ep4 {
    public final vo4 a;
    public final nj1 b;
    public final /* synthetic */ t63 c;

    public zw2(t63 t63Var, vo4 vo4Var, nj1 nj1Var) {
        vc0.j(vo4Var, "action");
        this.c = t63Var;
        this.a = vo4Var;
        this.b = nj1Var;
    }

    @Override // com.snap.camerakit.internal.ep4
    public final void o(j73 j73Var) {
        q80 q80Var;
        vc0.j(j73Var, "actionCompletable");
        tm2 tm2Var = new tm2(j73Var, this.b);
        tm2Var.c(this.a);
        vo4 vo4Var = this.a;
        ms1 ms1Var = this.c.a;
        vo4Var.getClass();
        gc0 gc0Var = (gc0) vo4Var.get();
        if (gc0Var != uy4.b && gc0Var == (q80Var = uy4.a)) {
            gc0 gc0VarA = vo4Var.a(ms1Var, tm2Var);
            if (a0.d1.a(vo4Var, q80Var, gc0VarA)) {
                return;
            }
            gc0VarA.c();
        }
    }
}
