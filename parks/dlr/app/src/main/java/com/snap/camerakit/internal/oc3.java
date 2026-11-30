package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class oc3 implements pq2 {
    public final /* synthetic */ List a;
    public final /* synthetic */ sv0 b;

    public oc3(List list, sv0 sv0Var) {
        this.a = list;
        this.b = sv0Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        wj3 wj3VarM;
        Map map = (Map) obj;
        vc0.j(map, "oldDisposables");
        List<st1> list = this.a;
        sv0 sv0Var = this.b;
        ArrayList arrayList = new ArrayList(t26.e(list, 10));
        for (st1 st1Var : list) {
            gr grVar = st1Var.b;
            if (grVar instanceof bq5) {
                wj3VarM = sv0Var.b.b((bq5) grVar).C(new n23(st1Var));
            } else {
                boolean z = st1Var.c;
                m16 m16Var = m16.INSTANCE;
                vc0.i(m16Var, "disposed()");
                wj3VarM = wj3.m(new y56(st1Var, new k1(grVar, z, m16Var)));
            }
            arrayList.add(wj3VarM);
        }
        return new gv1(arrayList, new qs2(map));
    }
}
