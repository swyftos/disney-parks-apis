package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bi3 implements b56 {
    public final et4 a;

    public bi3(ps1 ps1Var, y22 y22Var, boolean z) {
        vc0.j(y22Var, "scheduler");
        this.a = new et4(new fx2(ps1Var, y22Var, z));
    }

    @Override // com.snap.camerakit.internal.b56
    public final ae2 a(fv5 fv5Var) {
        vc0.j(fv5Var, "queryCriteria");
        return ((wj3) this.a.getValue()).A(new y63(fv5Var));
    }
}
