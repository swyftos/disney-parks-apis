package com.google.common.collect;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes34.dex */
public abstract class i<T> extends i3<T> {
    private T a;

    protected i(T t) {
        this.a = t;
    }

    protected abstract T a(T t);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a != null;
    }

    @Override // java.util.Iterator
    public final T next() {
        T t = this.a;
        if (t == null) {
            throw new NoSuchElementException();
        }
        this.a = a(t);
        return t;
    }
}
