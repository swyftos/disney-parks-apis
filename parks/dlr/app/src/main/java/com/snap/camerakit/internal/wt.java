package com.snap.camerakit.internal;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class wt extends jj {
    public static void f(Iterable iterable, Collection collection) {
        vc0.j(collection, "<this>");
        vc0.j(iterable, "elements");
        if (iterable instanceof Collection) {
            collection.addAll((Collection) iterable);
            return;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            collection.add(it.next());
        }
    }
}
