package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ac0 implements pq2 {
    public final /* synthetic */ fm0 a;

    public ac0(fm0 fm0Var) {
        this.a = fm0Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        List<gp0> list = (List) obj;
        vc0.j(list, "lenses");
        if (list.isEmpty()) {
            w44 w44Var = wk3.a;
            vc0.g(w44Var, "null cannot be cast to non-null type io.reactivex.rxjava3.core.Flowable<kotlin.collections.List<T of com.snap.camerakit.common.Flowables.emptyList>>");
            return w44Var;
        }
        fm0 fm0Var = this.a;
        ArrayList arrayList = new ArrayList(list.size());
        for (gp0 gp0VarA : list) {
            for (d11 d11Var : fm0Var.b) {
                xm0 xm0VarC = d11Var.c(gp0VarA);
                if (xm0VarC != null) {
                    gp0VarA = d11Var.a(gp0VarA, fm0Var.a.b(xm0VarC));
                }
            }
            arrayList.add(gp0VarA);
        }
        return ae2.G(arrayList);
    }
}
