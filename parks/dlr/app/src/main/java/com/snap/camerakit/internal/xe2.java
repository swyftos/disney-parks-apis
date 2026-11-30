package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xe2 implements pq2 {
    public static final xe2 a = new xe2();

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        Object[] objArr = (Object[]) obj;
        vc0.j(objArr, "lensesLists");
        ArrayList<List> arrayList = new ArrayList();
        for (Object obj2 : objArr) {
            if (obj2 instanceof List) {
                arrayList.add(obj2);
            }
        }
        List listJ = y7.a;
        for (List list : arrayList) {
            if (!list.isEmpty()) {
                listJ = wy4.j(listJ, list);
            }
        }
        return listJ;
    }
}
