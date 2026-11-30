package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rn4 implements pq2 {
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
        Iterator it = arrayList.iterator();
        float f = 0.0f;
        float fFloatValue = 0.0f;
        while (it.hasNext()) {
            fFloatValue += ((Number) it.next()).floatValue();
        }
        float size = fFloatValue / arrayList.size();
        if (size >= 0.0f) {
            f = 1.0f;
            if (size <= 1.0f) {
                f = size;
            }
        }
        return Float.valueOf(f);
    }
}
