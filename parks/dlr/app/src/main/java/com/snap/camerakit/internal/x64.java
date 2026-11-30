package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class x64 implements b56 {
    public final g91 a = new g91(new ys4());

    @Override // com.snap.camerakit.internal.b56
    public final ae2 a(fv5 fv5Var) {
        vc0.j(fv5Var, "queryCriteria");
        if (fv5Var instanceof dl5) {
            return this.a.A(new zv3(fv5Var));
        }
        if (fv5Var instanceof eb5) {
            return this.a;
        }
        throw new vh3();
    }
}
