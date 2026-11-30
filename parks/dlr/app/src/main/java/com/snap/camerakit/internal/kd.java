package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kd {
    public static ArrayList a(List list) {
        vc0.j(list, "protocols");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((qj0) obj) != qj0.HTTP_1_0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((qj0) it.next()).toString());
        }
        return arrayList2;
    }

    public static byte[] b(List list) {
        vc0.j(list, "protocols");
        ox3 ox3Var = new ox3();
        for (String str : a(list)) {
            ox3Var.b0(str.length());
            ox3Var.u(str, 0, str.length());
        }
        return ox3Var.d0(ox3Var.b);
    }
}
