package com.google.common.collect;

import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
final class p2<T> extends d2<T> implements Serializable {
    private static final long serialVersionUID = 0;
    final d2<? super T> a;

    p2(d2<? super T> d2Var) {
        this.a = (d2) com.google.common.base.s.s(d2Var);
    }

    @Override // com.google.common.collect.d2, java.util.Comparator
    public int compare(T t, T t2) {
        return this.a.compare(t2, t);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p2) {
            return this.a.equals(((p2) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return -this.a.hashCode();
    }

    @Override // com.google.common.collect.d2
    public <E extends T> E max(E e, E e2) {
        return (E) this.a.min(e, e2);
    }

    @Override // com.google.common.collect.d2
    public <E extends T> E min(E e, E e2) {
        return (E) this.a.max(e, e2);
    }

    @Override // com.google.common.collect.d2
    public <S extends T> d2<S> reverse() {
        return this.a;
    }

    public String toString() {
        return this.a + ".reverse()";
    }

    @Override // com.google.common.collect.d2
    public <E extends T> E max(E e, E e2, E e3, E... eArr) {
        return (E) this.a.min(e, e2, e3, eArr);
    }

    @Override // com.google.common.collect.d2
    public <E extends T> E min(E e, E e2, E e3, E... eArr) {
        return (E) this.a.max(e, e2, e3, eArr);
    }

    @Override // com.google.common.collect.d2
    public <E extends T> E max(Iterator<E> it) {
        return (E) this.a.min(it);
    }

    @Override // com.google.common.collect.d2
    public <E extends T> E min(Iterator<E> it) {
        return (E) this.a.max(it);
    }

    @Override // com.google.common.collect.d2
    public <E extends T> E max(Iterable<E> iterable) {
        return (E) this.a.min(iterable);
    }

    @Override // com.google.common.collect.d2
    public <E extends T> E min(Iterable<E> iterable) {
        return (E) this.a.max(iterable);
    }
}
