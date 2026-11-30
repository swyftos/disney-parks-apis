package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public abstract class d3<E> implements Iterator<E> {
    protected d3() {
    }

    @Override // java.util.Iterator
    @Deprecated
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
