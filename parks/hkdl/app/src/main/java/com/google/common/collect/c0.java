package com.google.common.collect;

import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public abstract class c0<E> extends y<E> implements Set<E> {
    protected c0() {
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        return obj == this || j().equals(obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return j().hashCode();
    }

    protected abstract Set<E> j();
}
