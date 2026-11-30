package com.google.common.collect;

import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
final class o2 extends d2<Comparable<?>> implements Serializable {
    static final o2 a = new o2();
    private static final long serialVersionUID = 0;

    private o2() {
    }

    private Object readResolve() {
        return a;
    }

    @Override // com.google.common.collect.d2, java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(Comparable<?> comparable, Comparable<?> comparable2) {
        com.google.common.base.s.s(comparable);
        if (comparable == comparable2) {
            return 0;
        }
        return comparable2.compareTo(comparable);
    }

    @Override // com.google.common.collect.d2
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public <E extends Comparable<?>> E max(E e, E e2) {
        return (E) x1.c.min(e, e2);
    }

    @Override // com.google.common.collect.d2
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public <E extends Comparable<?>> E max(E e, E e2, E e3, E... eArr) {
        return (E) x1.c.min(e, e2, e3, eArr);
    }

    @Override // com.google.common.collect.d2
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public <E extends Comparable<?>> E max(Iterable<E> iterable) {
        return (E) x1.c.min(iterable);
    }

    @Override // com.google.common.collect.d2
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public <E extends Comparable<?>> E max(Iterator<E> it) {
        return (E) x1.c.min(it);
    }

    @Override // com.google.common.collect.d2
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public <E extends Comparable<?>> E min(E e, E e2) {
        return (E) x1.c.max(e, e2);
    }

    @Override // com.google.common.collect.d2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public <E extends Comparable<?>> E min(E e, E e2, E e3, E... eArr) {
        return (E) x1.c.max(e, e2, e3, eArr);
    }

    @Override // com.google.common.collect.d2
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public <E extends Comparable<?>> E min(Iterable<E> iterable) {
        return (E) x1.c.max(iterable);
    }

    @Override // com.google.common.collect.d2
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public <E extends Comparable<?>> E min(Iterator<E> it) {
        return (E) x1.c.max(it);
    }

    @Override // com.google.common.collect.d2
    public <S extends Comparable<?>> d2<S> reverse() {
        return d2.natural();
    }

    public String toString() {
        return "Ordering.natural().reverse()";
    }
}
