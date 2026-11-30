package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class j30 implements pq2 {
    public final /* synthetic */ sn0 a;

    public j30(sn0 sn0Var) {
        this.a = sn0Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        List list = (List) obj;
        vc0.j(list, "internalLenses");
        p05 p05Var = this.a.b;
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((bd4) p05Var.a((gp0) it.next()));
        }
        rq0 rq0Var = new rq0(bd4.k(arrayList, new hi(list)).e(us.a));
        Boolean bool = Boolean.FALSE;
        y7 y7Var = y7.a;
        return rq0Var.g0(new y56(bool, y7Var)).w(new y56(bool, y7Var));
    }
}
