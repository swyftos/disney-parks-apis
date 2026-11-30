package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nn2 implements b56 {
    public final /* synthetic */ ae2 a;

    public nn2(ae2 ae2Var) {
        this.a = ae2Var;
    }

    @Override // com.snap.camerakit.internal.b56
    public final ae2 a(fv5 fv5Var) {
        vc0.j(fv5Var, "queryCriteria");
        if (fv5Var instanceof eb5) {
            return this.a;
        }
        if (fv5Var instanceof dl5) {
            return this.a.A(new gd2(fv5Var));
        }
        throw new vh3();
    }
}
