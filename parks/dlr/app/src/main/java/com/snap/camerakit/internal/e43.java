package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class e43 implements pq2 {
    public final /* synthetic */ c55 a;
    public final /* synthetic */ gm4 b;

    public e43(c55 c55Var, gm4 gm4Var) {
        this.a = c55Var;
        this.b = gm4Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        sz0 sz0Var = (sz0) obj;
        vc0.j(sz0Var, "lifecycle");
        if (!(sz0Var instanceof hf0) || !vc0.f(((hf0) sz0Var).a, this.a.a())) {
            return lt5.a;
        }
        gm4 gm4Var = this.b;
        tb0 tb0VarA = this.a.a();
        tb0 tb0Var = ((bv4) this.a).b;
        ae2 ae2VarA = gm4Var.b.a(new dl5(tb0VarA));
        ae2VarA.getClass();
        return new vj5(ae2VarA).v0(il0.a).q0(new z94(gm4Var, tb0Var)).a0(new wo5(tb0Var, false, 6));
    }
}
