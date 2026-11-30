package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class y80 implements pq2 {
    public final /* synthetic */ fk1 a;

    public y80(fk1 fk1Var) {
        this.a = fk1Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        List list = (List) obj;
        vc0.j(list, "lenses");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (((gp0) obj2).l) {
                arrayList.add(obj2);
            } else {
                arrayList2.add(obj2);
            }
        }
        return this.a.q0(new py(arrayList2, arrayList, list));
    }
}
