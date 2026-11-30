package com.snap.camerakit.internal;

import java.util.Comparator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class fd4 {
    public static final int a(hx[] hxVarArr, Object obj, Object obj2) {
        int iCompareTo;
        vc0.j(hxVarArr, "$selectors");
        for (hx hxVar : hxVarArr) {
            Comparable comparable = (Comparable) hxVar.a(obj);
            Comparable comparable2 = (Comparable) hxVar.a(obj2);
            if (comparable == comparable2) {
                iCompareTo = 0;
            } else if (comparable == null) {
                iCompareTo = -1;
            } else {
                iCompareTo = comparable2 == null ? 1 : comparable.compareTo(comparable2);
            }
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        }
        return 0;
    }

    public static Comparator b(final hx... hxVarArr) {
        if (hxVarArr.length > 0) {
            return new Comparator() { // from class: com.snap.camerakit.internal.ed4
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return fd4.a(hxVarArr, obj, obj2);
                }
            };
        }
        throw new IllegalArgumentException("Failed requirement.");
    }
}
