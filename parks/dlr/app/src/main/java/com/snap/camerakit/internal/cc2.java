package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class cc2 {
    public static final ArrayList a(List list, Set set) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (set.contains(((gp0) obj).i.a())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(t54.d((gp0) it.next()));
        }
        return arrayList2;
    }
}
