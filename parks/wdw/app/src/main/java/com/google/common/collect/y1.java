package com.google.common.collect;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: classes34.dex */
public interface y1<E> extends Collection<E> {

    public interface a<E> {
        int getCount();

        E getElement();
    }

    int L0(E e, int i);

    int Q(E e, int i);

    boolean V(E e, int i, int i2);

    boolean contains(Object obj);

    @Override // java.util.Collection
    boolean containsAll(Collection<?> collection);

    int count(Object obj);

    Set<E> elementSet();

    Set<a<E>> entrySet();

    boolean remove(Object obj);

    int s1(Object obj, int i);

    int size();
}
