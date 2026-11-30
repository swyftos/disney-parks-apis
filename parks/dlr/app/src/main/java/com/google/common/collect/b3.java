package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
abstract class b3<F, T> implements Iterator<T> {
    final Iterator<? extends F> a;

    b3(Iterator<? extends F> it) {
        this.a = (Iterator) com.google.common.base.s.s(it);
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
