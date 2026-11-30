package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cp3 implements pq2 {
    public final /* synthetic */ fk1 a;
    public final /* synthetic */ gm4 b;

    public cp3(fk1 fk1Var, gm4 gm4Var) {
        this.a = fk1Var;
        this.b = gm4Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        c55 c55Var = (c55) obj;
        vc0.j(c55Var, "request");
        if (c55Var instanceof bv4) {
            return this.a.v0(new e43(c55Var, this.b)).X();
        }
        if (c55Var instanceof el4) {
            return this.a.v0(new ge3(c55Var));
        }
        throw new vh3();
    }
}
