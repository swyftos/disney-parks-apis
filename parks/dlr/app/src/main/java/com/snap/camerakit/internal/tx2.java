package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tx2 implements pq2 {
    public static final tx2 a = new tx2();

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        Map map = (Map) obj;
        vc0.j(map, "mapping");
        Collection collectionValues = map.values();
        ArrayList arrayList = new ArrayList(t26.e(collectionValues, 10));
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList.add(((e91) it.next()).a);
        }
        return arrayList;
    }
}
