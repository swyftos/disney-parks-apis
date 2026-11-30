package com.google.common.collect;

import java.util.Comparator;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes34.dex */
public abstract class o0<E> extends n0<E> implements SortedSet<E> {
    protected o0() {
    }

    @Override // java.util.SortedSet
    public Comparator<? super E> comparator() {
        return l().comparator();
    }

    @Override // java.util.SortedSet
    public E first() {
        return l().first();
    }

    @Override // java.util.SortedSet
    public SortedSet<E> headSet(E e) {
        return l().headSet(e);
    }

    protected abstract SortedSet<E> l();

    @Override // java.util.SortedSet
    public E last() {
        return l().last();
    }

    @Override // java.util.SortedSet
    public SortedSet<E> subSet(E e, E e2) {
        return l().subSet(e, e2);
    }

    @Override // java.util.SortedSet
    public SortedSet<E> tailSet(E e) {
        return l().tailSet(e);
    }
}
