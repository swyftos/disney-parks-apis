package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class w92 implements pq2 {
    public final /* synthetic */ gm4 a;
    public final /* synthetic */ d83 b;

    public w92(gm4 gm4Var, d83 d83Var) {
        this.a = gm4Var;
        this.b = d83Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        k50 k50Var = (k50) obj;
        vc0.j(k50Var, "turnedOn");
        gm4 gm4Var = this.a;
        ae2 ae2VarA = gm4Var.b.a(new dl5(k50Var.a));
        ae2VarA.getClass();
        bd4 bd4VarV0 = new vj5(ae2VarA).v0(il0.a).v0(new kb0(gm4Var));
        gm4 gm4Var2 = this.a;
        return bd4VarV0.L(gm4Var2.d, gm4Var2.e, ((a5) gm4Var2.c).g).e0(this.b.e(new tz1(k50Var)));
    }
}
