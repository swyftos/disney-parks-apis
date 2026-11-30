package com.snap.camerakit.internal;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class b24 extends aq2 implements Serializable {
    public static final b24 a = new b24();

    @Override // com.snap.camerakit.internal.aq2
    public final aq2 a() {
        return a22.a;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Comparable comparable = (Comparable) obj;
        Comparable comparable2 = (Comparable) obj2;
        comparable.getClass();
        comparable2.getClass();
        return comparable.compareTo(comparable2);
    }

    public final String toString() {
        return "Ordering.natural()";
    }
}
