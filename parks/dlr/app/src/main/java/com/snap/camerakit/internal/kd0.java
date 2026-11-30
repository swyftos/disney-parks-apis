package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensRepositoryInjector;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kd0 implements LensRepositoryInjector, b56 {
    private final String a;
    private final nj1 b;
    private final y22 c;
    private final ys4 d;

    public kd0(String str, sc3 sc3Var) {
        vc0.j(str, "groupId");
        vc0.j(sc3Var, "qualifiedSchedulers");
        this.a = str;
        this.b = new nj1();
        this.c = ((a5) sc3Var).h;
        this.d = ys4.J();
    }

    @Override // com.snap.camerakit.internal.b56
    public ae2 a(fv5 fv5Var) {
        vc0.j(fv5Var, "queryCriteria");
        if (fv5Var instanceof eb5) {
            ys4 ys4Var = this.d;
            ys4Var.getClass();
            return new ak3(ys4Var);
        }
        if (fv5Var instanceof dl5) {
            return this.d.A(new m30(fv5Var));
        }
        throw new vh3();
    }
}
