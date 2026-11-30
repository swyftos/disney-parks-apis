package com.google.common.collect;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
abstract class a<E> extends c2<E> {
    private final int a;
    private int b;

    protected a(int i) {
        this(i, 0);
    }

    protected abstract E a(int i);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.b < this.a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final E next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.b;
        this.b = i + 1;
        return a(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.b;
    }

    @Override // java.util.ListIterator
    public final E previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i = this.b - 1;
        this.b = i;
        return a(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.b - 1;
    }

    protected a(int i, int i2) {
        com.google.common.base.p.v(i2, i);
        this.a = i;
        this.b = i2;
    }
}
