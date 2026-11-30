package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class k53 extends ec2 implements hx {
    public static final k53 b = new k53();

    public k53() {
        super(1);
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        r01 r01Var;
        gp0 gp0Var = (gp0) obj;
        vc0.j(gp0Var, "lens");
        List<qa1> list = gp0Var.j;
        ArrayList arrayList = new ArrayList();
        for (qa1 qa1Var : list) {
            gg0 gg0Var = qa1Var.d;
            n7 n7Var = ((gg0Var == gg0.PRELOAD || gg0Var == gg0.REQUIRED) && ((r01Var = qa1Var.c) == r01.ASSET || r01Var == r01.URL || r01Var == r01.DEVICE_DEPENDENT_ASSET)) ? new n7(qa1Var, sl0.a) : null;
            if (n7Var != null) {
                arrayList.add(n7Var);
            }
        }
        return new sl2(arrayList);
    }
}
