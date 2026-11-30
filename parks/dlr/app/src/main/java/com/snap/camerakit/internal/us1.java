package com.snap.camerakit.internal;

import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class us1 implements z04 {
    public final z04[] a;

    public us1(z04... z04VarArr) {
        vc0.j(z04VarArr, "resourceResolvers");
        this.a = z04VarArr;
    }

    @Override // com.snap.camerakit.internal.z04
    public final bd4 a(xm0 xm0Var) {
        vc0.j(xm0Var, "payload");
        z04[] z04VarArr = this.a;
        ArrayList arrayList = new ArrayList(z04VarArr.length);
        for (z04 z04Var : z04VarArr) {
            arrayList.add(z04Var.a(xm0Var).a0(j16.a).v0(i52.a));
        }
        return bd4.k(arrayList, yi1.a);
    }

    @Override // com.snap.camerakit.internal.z04
    public final gr b(xm0 xm0Var) {
        gr grVarB = ea4.a;
        for (z04 z04Var : this.a) {
            grVarB = z04Var.b(xm0Var);
            if (!vc0.f(grVarB, ea4.a)) {
                return grVarB;
            }
        }
        return grVarB;
    }

    @Override // com.snap.camerakit.internal.z04
    public final wj0 c(fl2 fl2Var) {
        vc0.j(fl2Var, "request");
        z04[] z04VarArr = this.a;
        ArrayList arrayList = new ArrayList(z04VarArr.length);
        for (z04 z04Var : z04VarArr) {
            arrayList.add(z04Var.c(fl2Var).m(wo0.a).h(qi1.a).y());
        }
        return new gf(arrayList).g(u81.a);
    }
}
