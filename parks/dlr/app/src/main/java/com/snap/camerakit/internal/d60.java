package com.snap.camerakit.internal;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class d60 extends ec2 implements fv3 {
    public static final d60 b = new d60();

    public d60() {
        super(2);
    }

    @Override // com.snap.camerakit.internal.fv3
    public final Object a(Object obj, Object obj2) {
        sj2 sj2Var = (sj2) obj;
        rz5 rz5Var = (rz5) obj2;
        vc0.j(sj2Var, "result");
        vc0.j(rz5Var, "selectMedia");
        kw0 kw0VarA = (!rz5Var.a.equals(sl0.a) || sj2Var.c.isEmpty()) ? rz5Var.a : ((pz1) wy4.o(sj2Var.c)).a();
        tb0 tb0Var = sj2Var.a;
        List list = sj2Var.c;
        boolean z = sj2Var.d;
        vc0.j(tb0Var, "lensId");
        vc0.j(kw0VarA, "selectedMediaId");
        vc0.j(list, "medias");
        return new sj2(tb0Var, kw0VarA, list, z);
    }
}
