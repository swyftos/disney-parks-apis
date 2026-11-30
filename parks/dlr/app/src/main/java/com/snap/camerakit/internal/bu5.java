package com.snap.camerakit.internal;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class bu5 {
    public static LinkedHashSet a(Set set, Object obj) {
        vc0.j(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(i45.a(set.size()));
        boolean z = false;
        for (Object obj2 : set) {
            boolean z2 = true;
            if (!z && vc0.f(obj2, obj)) {
                z = true;
                z2 = false;
            }
            if (z2) {
                linkedHashSet.add(obj2);
            }
        }
        return linkedHashSet;
    }

    public static LinkedHashSet b(Set set, Collection collection) {
        vc0.j(set, "<this>");
        vc0.j(collection, "elements");
        LinkedHashSet linkedHashSet = new LinkedHashSet(i45.a(set.size() + collection.size()));
        linkedHashSet.addAll(set);
        wt.f(collection, linkedHashSet);
        return linkedHashSet;
    }

    public static Set c(Object obj) {
        Set setSingleton = Collections.singleton(obj);
        vc0.i(setSingleton, "singleton(element)");
        return setSingleton;
    }

    public static Set d(Object... objArr) {
        int length;
        if (objArr.length > 0 && (length = objArr.length) != 0) {
            if (length != 1) {
                return (Set) me2.f(objArr, new LinkedHashSet(i45.a(objArr.length)));
            }
            Set setSingleton = Collections.singleton(objArr[0]);
            vc0.i(setSingleton, "singleton(element)");
            return setSingleton;
        }
        return d30.a;
    }

    public static LinkedHashSet e(Set set, Object obj) {
        vc0.j(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(i45.a(set.size() + 1));
        linkedHashSet.addAll(set);
        linkedHashSet.add(obj);
        return linkedHashSet;
    }
}
