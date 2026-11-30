package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: loaded from: classes34.dex */
public abstract class i3<E> implements Iterator<E> {
    protected i3() {
    }

    @Override // java.util.Iterator
    @Deprecated
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
