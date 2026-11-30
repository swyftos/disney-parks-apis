package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
final class a2<T> extends d2<T> implements Serializable {
    private static final long serialVersionUID = 0;
    final d2<? super T> a;

    a2(d2<? super T> d2Var) {
        this.a = d2Var;
    }

    @Override // com.google.common.collect.d2, java.util.Comparator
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
        if (obj instanceof a2) {
            return this.a.equals(((a2) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode() ^ (-921210296);
    }

    @Override // com.google.common.collect.d2
    public <S extends T> d2<S> nullsFirst() {
        return this.a.nullsFirst();
    }

    @Override // com.google.common.collect.d2
    public <S extends T> d2<S> nullsLast() {
        return this;
    }

    @Override // com.google.common.collect.d2
    public <S extends T> d2<S> reverse() {
        return this.a.reverse().nullsFirst();
    }

    public String toString() {
        return this.a + ".nullsLast()";
    }
}
