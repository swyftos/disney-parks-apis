package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ju2 implements cc4 {
    public final /* synthetic */ i43 a;

    public ju2(i43 i43Var) {
        this.a = i43Var;
    }

    @Override // com.snap.camerakit.internal.cc4
    public final nd0 a(rp3 rp3Var, v41 v41Var, m53 m53Var) {
        vc0.j(rp3Var, "method");
        vc0.j(v41Var, "callOptions");
        vc0.j(m53Var, "next");
        c66 c66Var = (c66) this.a.a();
        nk0 nk0VarA = v41.a(v41Var);
        nk0VarA.a = c66Var;
        return new ak2(m53Var.e(rp3Var, new v41(nk0VarA)));
    }
}
