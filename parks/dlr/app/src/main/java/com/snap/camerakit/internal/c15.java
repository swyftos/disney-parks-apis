package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class c15 implements pq2 {
    public static final c15 a = new c15();

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        Set set = (Set) obj;
        vc0.j(set, "resolvedRequests");
        ArrayList arrayList = new ArrayList(set.size());
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(((hr5) ((y56) it.next()).b).b());
        }
        return wy4.r(arrayList);
    }
}
