package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: classes34.dex */
final class d2<T> extends g2<T> implements Serializable {
    private static final long serialVersionUID = 0;
    final g2<? super T> a;

    d2(g2<? super T> g2Var) {
        this.a = g2Var;
    }

    @Override // com.google.common.collect.g2, java.util.Comparator
    public int compare(T t, T t2) {
        if (t == t2) {
            return 0;
        }
        if (t == null) {
            return 1;
        }
        if (t2 == null) {
            return -1;
        }
        return this.a.compare(t, t2);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d2) {
            return this.a.equals(((d2) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode() ^ (-921210296);
    }

    @Override // com.google.common.collect.g2
    public <S extends T> g2<S> nullsFirst() {
        return this.a.nullsFirst();
    }

    @Override // com.google.common.collect.g2
    public <S extends T> g2<S> nullsLast() {
        return this;
    }

    @Override // com.google.common.collect.g2
    public <S extends T> g2<S> reverse() {
        return this.a.reverse().nullsFirst();
    }

    public String toString() {
        return this.a + ".nullsLast()";
    }
}
