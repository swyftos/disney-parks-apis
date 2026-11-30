package com.snap.camerakit.internal;

import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fp3 implements cc4 {
    public final /* synthetic */ Set a;

    public fp3(Set set) {
        this.a = set;
    }

    @Override // com.snap.camerakit.internal.cc4
    public final nd0 a(rp3 rp3Var, v41 v41Var, m53 m53Var) {
        vc0.j(rp3Var, "method");
        vc0.j(v41Var, "callOptions");
        vc0.j(m53Var, "next");
        if (this.a.contains(rp3Var)) {
            nk0 nk0VarA = v41.a(v41Var);
            nk0VarA.d = "gzip";
            v41Var = new v41(nk0VarA);
        }
        return new le3(m53Var.e(rp3Var, v41Var));
    }
}
