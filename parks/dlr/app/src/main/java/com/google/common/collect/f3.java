package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
final class f3 extends d2<Object> implements Serializable {
    static final f3 a = new f3();
    private static final long serialVersionUID = 0;

    private f3() {
    }

    private Object readResolve() {
        return a;
    }

    @Override // com.google.common.collect.d2, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return obj.toString().compareTo(obj2.toString());
    }

    public String toString() {
        return "Ordering.usingToString()";
    }
}
