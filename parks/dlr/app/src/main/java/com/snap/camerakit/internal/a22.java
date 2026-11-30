package com.snap.camerakit.internal;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class a22 extends aq2 implements Serializable {
    public static final a22 a = new a22();

    @Override // com.snap.camerakit.internal.aq2
    public final aq2 a() {
        return b24.a;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Comparable comparable = (Comparable) obj;
        Comparable comparable2 = (Comparable) obj2;
        comparable.getClass();
        if (comparable == comparable2) {
            return 0;
        }
        return comparable2.compareTo(comparable);
    }

    public final String toString() {
        return "Ordering.natural().reverse()";
    }
}
