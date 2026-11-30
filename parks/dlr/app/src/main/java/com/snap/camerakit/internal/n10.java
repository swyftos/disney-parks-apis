package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class n10 implements cc4 {
    public final /* synthetic */ i42 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ gi4 c;
    public final /* synthetic */ et4 d;

    public n10(i42 i42Var, String str, gi4 gi4Var, et4 et4Var) {
        this.a = i42Var;
        this.b = str;
        this.c = gi4Var;
        this.d = et4Var;
    }

    @Override // com.snap.camerakit.internal.cc4
    public final nd0 a(rp3 rp3Var, v41 v41Var, m53 m53Var) {
        vc0.j(rp3Var, "method");
        vc0.j(v41Var, "callOptions");
        vc0.j(m53Var, "next");
        return new ar(rp3Var, this.a, this.b, this.c, this.d, m53Var.e(rp3Var, v41Var));
    }
}
