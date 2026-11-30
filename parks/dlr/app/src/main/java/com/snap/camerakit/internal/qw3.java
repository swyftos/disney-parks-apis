package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qw3 implements n3 {
    public static final qw3 a = new qw3();

    @Override // com.snap.camerakit.internal.n3
    public final Object a(Object obj, Object obj2) {
        List<fl2> list = (List) obj;
        List list2 = (List) obj2;
        vc0.j(list, "prev");
        vc0.j(list2, "new");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (fl2 fl2Var : list) {
            xm0 xm0Var = !fl2Var.b.equals(f12.c) ? fl2Var.a : null;
            if (xm0Var != null) {
                linkedHashSet.add(xm0Var);
            }
        }
        ArrayList arrayList = new ArrayList(list2.size());
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((fl2) it.next()).a);
        }
        linkedHashSet.removeAll(wy4.r(arrayList));
        ArrayList arrayList2 = new ArrayList(linkedHashSet.size());
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new fl2((xm0) it2.next(), f12.c, false));
        }
        return wy4.j(list2, arrayList2);
    }
}
