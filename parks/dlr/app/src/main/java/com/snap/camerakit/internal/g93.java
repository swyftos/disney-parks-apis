package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class g93 implements pq2 {
    public final /* synthetic */ List a;

    public g93(List list) {
        this.a = list;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        lv2 lv2Var = (lv2) obj;
        vc0.j(lv2Var, "priority");
        if (!(lv2Var instanceof cl2)) {
            return y7.a;
        }
        List list = this.a;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (vc0.f(((cl2) lv2Var).a, ((gp0) obj2).a)) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }
}
