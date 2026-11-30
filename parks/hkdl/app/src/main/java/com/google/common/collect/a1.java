package com.google.common.collect;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public interface a1<E> extends Collection<E> {

    public interface a<E> {
        int getCount();

        E getElement();
    }

    Set<E> C1();

    int M(E e, int i);

    int M0(E e, int i);

    boolean T(E e, int i, int i2);

    int U1(Object obj);

    @Override // java.util.Collection
    boolean contains(Object obj);

    @Override // java.util.Collection
    boolean containsAll(Collection<?> collection);

    Set<a<E>> entrySet();

    @Override // java.util.Collection
    boolean remove(Object obj);

    @Override // java.util.Collection
    int size();

    int y1(Object obj, int i);
}
