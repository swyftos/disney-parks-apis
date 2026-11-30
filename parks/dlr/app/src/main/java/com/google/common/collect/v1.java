package com.google.common.collect;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public interface v1<E> extends Collection<E> {

    public interface a<E> {
        int getCount();

        E getElement();
    }

    int N0(E e, int i);

    int O(E e, int i);

    boolean W(E e, int i, int i2);

    boolean contains(Object obj);

    @Override // java.util.Collection
    boolean containsAll(Collection<?> collection);

    int count(Object obj);

    Set<E> elementSet();

    Set<a<E>> entrySet();

    boolean remove(Object obj);

    int size();

    int y1(Object obj, int i);
}
