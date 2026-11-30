package com.google.common.collect;

import java.util.ListIterator;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public abstract class c2<E> extends b2<E> implements ListIterator<E> {
    protected c2() {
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
