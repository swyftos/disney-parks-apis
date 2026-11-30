package com.google.common.collect;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
final class l extends d2<Object> implements Serializable {
    static final l a = new l();
    private static final long serialVersionUID = 0;

    l() {
    }

    private Object readResolve() {
        return a;
    }

    @Override // com.google.common.collect.d2, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return 0;
    }

    @Override // com.google.common.collect.d2
    public <E> v0<E> immutableSortedCopy(Iterable<E> iterable) {
        return v0.q(iterable);
    }

    @Override // com.google.common.collect.d2
    public <S> d2<S> reverse() {
        return this;
    }

    @Override // com.google.common.collect.d2
    public <E> List<E> sortedCopy(Iterable<E> iterable) {
        return n1.j(iterable);
    }

    public String toString() {
        return "Ordering.allEqual()";
    }
}
