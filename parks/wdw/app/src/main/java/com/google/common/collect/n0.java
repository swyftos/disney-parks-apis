package com.google.common.collect;

import java.util.Set;

/* JADX INFO: loaded from: classes34.dex */
public abstract class n0<E> extends i0<E> implements Set<E> {
    protected n0() {
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        return obj == this || k().equals(obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return k().hashCode();
    }

    protected abstract Set<E> k();
}
