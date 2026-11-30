package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class n53 implements pq2 {
    public final /* synthetic */ tk a;

    public n53(tk tkVar) {
        this.a = tkVar;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        Object[] objArr = (Object[]) obj;
        vc0.e(objArr, "it");
        List listAsList = Arrays.asList(objArr);
        vc0.i(listAsList, "asList(this)");
        ArrayList arrayList = new ArrayList(listAsList.size());
        for (Object obj2 : listAsList) {
            if (obj2 == null) {
                throw new q94();
            }
            arrayList.add(obj2);
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((xh) it.next()) instanceof bb6) {
                    return new q44(this.a);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (((xh) it2.next()) != t7.a) {
                    return qg4.a;
                }
            }
        }
        return nt3.a;
    }
}
