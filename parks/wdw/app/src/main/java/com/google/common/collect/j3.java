package com.google.common.collect;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes34.dex */
public abstract class j3<E> extends i3<E> implements ListIterator<E> {
    protected j3() {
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
