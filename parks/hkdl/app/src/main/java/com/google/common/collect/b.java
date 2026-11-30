package com.google.common.collect;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public abstract class b<T> extends b2<T> {
    private a a = a.NOT_READY;
    private T b;

    private enum a {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    protected b() {
    }

    private boolean c() {
        this.a = a.FAILED;
        this.b = a();
        if (this.a == a.DONE) {
            return false;
        }
        this.a = a.READY;
        return true;
    }

    protected abstract T a();

    protected final T b() {
        this.a = a.DONE;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        com.google.common.base.p.y(this.a != a.FAILED);
        int iOrdinal = this.a.ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 2) {
            return c();
        }
        return false;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.a = a.NOT_READY;
        T t = (T) d1.a(this.b);
        this.b = null;
        return t;
    }
}
