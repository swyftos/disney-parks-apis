package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
abstract class z1<F, T> implements Iterator<T> {
    final Iterator<? extends F> a;

    z1(Iterator<? extends F> it) {
        this.a = (Iterator) com.google.common.base.p.s(it);
    }

    abstract T a(F f);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public final T next() {
        return a(this.a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.a.remove();
    }
}
