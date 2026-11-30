package com.snap.camerakit.internal;

import java.util.Comparator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ac2 implements Comparator {
    public static final ac2 a = new ac2();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Comparable comparable = (Comparable) obj;
        Comparable comparable2 = (Comparable) obj2;
        vc0.j(comparable, "a");
        vc0.j(comparable2, "b");
        return comparable2.compareTo(comparable);
    }

    @Override // java.util.Comparator
    public final Comparator reversed() {
        return gr3.a;
    }
}
