package com.google.common.collect;

import java.util.ListIterator;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public abstract class e3<E> extends d3<E> implements ListIterator<E> {
    protected e3() {
    }

    @Override // java.util.ListIterator
    @Deprecated
    public final void add(E e) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    @Deprecated
    public final void set(E e) {
        throw new UnsupportedOperationException();
    }
}
