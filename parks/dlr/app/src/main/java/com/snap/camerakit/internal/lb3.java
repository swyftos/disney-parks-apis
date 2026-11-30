package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lb3 implements pq2 {
    public final /* synthetic */ nw3 a;
    public final /* synthetic */ wb0 b;

    public lb3(nw3 nw3Var, wb0 wb0Var) {
        this.a = nw3Var;
        this.b = wb0Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        vc0.j((u92) obj, "it");
        nw3 nw3Var = this.a;
        d05 d05VarI = nw3Var.d.I(((a5) nw3Var.a).g);
        wb0 wb0Var = this.b;
        tb0 tb0Var = wb0Var.a;
        return d05VarI.q0(new n13(this.a, wb0Var));
    }
}
