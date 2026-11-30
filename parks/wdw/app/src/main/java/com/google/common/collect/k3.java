package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: classes34.dex */
final class k3 extends g2<Object> implements Serializable {
    static final k3 a = new k3();
    private static final long serialVersionUID = 0;

    private k3() {
    }

    private Object readResolve() {
        return a;
    }

    @Override // com.google.common.collect.g2, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return obj.toString().compareTo(obj2.toString());
    }

    public String toString() {
        return "Ordering.usingToString()";
    }
}
