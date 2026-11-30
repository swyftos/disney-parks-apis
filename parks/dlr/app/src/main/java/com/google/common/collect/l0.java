package com.google.common.collect;

import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public abstract class l0<E> extends g0<E> implements Set<E> {
    protected l0() {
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
