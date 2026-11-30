package com.snap.camerakit.internal;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class me2 extends az2 {
    public static final Collection e(Object[] objArr, AbstractCollection abstractCollection) {
        for (Object obj : objArr) {
            if (obj != null) {
                abstractCollection.add(obj);
            }
        }
        return abstractCollection;
    }

    public static final Collection f(Object[] objArr, LinkedHashSet linkedHashSet) {
        for (Object obj : objArr) {
            linkedHashSet.add(obj);
        }
        return linkedHashSet;
    }

    public static List g(Object[] objArr) {
        int length = objArr.length;
        if (length == 0) {
            return y7.a;
        }
        if (length != 1) {
            return new ArrayList(new sv(objArr, false));
        }
        List listSingletonList = Collections.singletonList(objArr[0]);
        vc0.i(listSingletonList, "singletonList(element)");
        return listSingletonList;
    }

    public static boolean h(Object[] objArr, Object obj) {
        int i;
        vc0.j(objArr, "<this>");
        if (obj == null) {
            int length = objArr.length;
            i = 0;
            while (i < length) {
                if (objArr[i] != null) {
                    i++;
                }
            }
            i = -1;
        } else {
            int length2 = objArr.length;
            for (int i2 = 0; i2 < length2; i2++) {
                if (obj.equals(objArr[i2])) {
                    i = i2;
                }
            }
            i = -1;
        }
        return i >= 0;
    }
}
