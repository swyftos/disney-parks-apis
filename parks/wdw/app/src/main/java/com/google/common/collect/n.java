package com.google.common.collect;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes34.dex */
final class n extends g2<Object> implements Serializable {
    static final n a = new n();
    private static final long serialVersionUID = 0;

    n() {
    }

    private Object readResolve() {
        return a;
    }

    @Override // com.google.common.collect.g2, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return 0;
    }

    @Override // com.google.common.collect.g2
    public <E> y0<E> immutableSortedCopy(Iterable<E> iterable) {
        return y0.r(iterable);
    }

    @Override // com.google.common.collect.g2
    public <S> g2<S> reverse() {
        return this;
    }

    @Override // com.google.common.collect.g2
    public <E> List<E> sortedCopy(Iterable<E> iterable) {
        return q1.j(iterable);
    }

    public String toString() {
        return "Ordering.allEqual()";
    }
}
