package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nm3 implements pq2 {
    public static final nm3 a = new nm3();

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        List list = (List) obj;
        vc0.j(list, "assets");
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new fl2(new n7((qa1) it.next(), sl0.a), cr1.c, false));
        }
        return arrayList;
    }
}
