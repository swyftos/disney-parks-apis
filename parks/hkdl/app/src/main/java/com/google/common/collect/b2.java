package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public abstract class b2<E> implements Iterator<E> {
    protected b2() {
    }

    @Override // java.util.Iterator
    @Deprecated
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
