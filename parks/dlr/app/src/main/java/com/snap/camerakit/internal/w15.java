package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class w15 {
    public static final uh4 a() {
        return new uh4() { // from class: com.snap.camerakit.internal.v15
            @Override // com.snap.camerakit.internal.hx
            public final Object a(Object obj) {
                return w15.d((List) obj);
            }
        };
    }

    public static final uh4 b(final Iterable iterable) {
        return new uh4() { // from class: com.snap.camerakit.internal.u15
            @Override // com.snap.camerakit.internal.hx
            public final Object a(Object obj) {
                return w15.c(iterable, (List) obj);
            }
        };
    }

    public static final List c(Iterable iterable, List list) {
        vc0.j(iterable, "$lensesListTransformers");
        vc0.j(list, "source");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            list = (List) ((uh4) it.next()).a(list);
        }
        return list;
    }

    public static final List d(List list) {
        vc0.j(list, "source");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (((gp0) obj).l) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        return wy4.j(e(arrayList), e(arrayList2));
    }

    public static ArrayList e(List list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : list) {
            if (((gp0) obj).m != -1) {
                arrayList2.add(obj);
            } else {
                arrayList3.add(obj);
            }
        }
        arrayList.addAll(arrayList3);
        for (gp0 gp0Var : wy4.n(arrayList2, new tr4())) {
            arrayList.add(Math.min(gp0Var.m, arrayList.size()), gp0Var);
        }
        return arrayList;
    }
}
