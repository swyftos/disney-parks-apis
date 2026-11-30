package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gd2 implements pq2 {
    public final /* synthetic */ fv5 a;

    public gd2(fv5 fv5Var) {
        this.a = fv5Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        List list = (List) obj;
        vc0.j(list, "lenses");
        fv5 fv5Var = this.a;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (vc0.f(((gp0) obj2).a, ((dl5) fv5Var).a)) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }
}
