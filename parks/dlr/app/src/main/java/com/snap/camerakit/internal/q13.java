package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class q13 implements pq2 {
    public static final q13 a = new q13();

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        List list = (List) obj;
        vc0.j(list, "buffered");
        if (list.isEmpty()) {
            return y7.a;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wt.f((Iterable) it.next(), arrayList);
        }
        return wy4.m(new LinkedHashSet(arrayList));
    }
}
