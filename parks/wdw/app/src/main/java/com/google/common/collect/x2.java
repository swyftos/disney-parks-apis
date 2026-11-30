package com.google.common.collect;

/* JADX INFO: loaded from: classes34.dex */
final class x2<E> extends h1<E> {
    final transient E c;

    x2(E e) {
        this.c = (E) com.google.common.base.s.s(e);
    }

    @Override // com.google.common.collect.h1, com.google.common.collect.v0
    public y0<E> a() {
        return y0.y(this.c);
    }

    @Override // com.google.common.collect.v0, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.c.equals(obj);
    }

    @Override // com.google.common.collect.v0
    int d(Object[] objArr, int i) {
        objArr[i] = this.c;
        return i + 1;
    }

    @Override // com.google.common.collect.h1, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // com.google.common.collect.v0
    boolean i() {
        return false;
    }

    @Override // com.google.common.collect.h1, com.google.common.collect.v0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: j */
    public i3<E> iterator() {
        return l1.x(this.c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return '[' + this.c.toString() + ']';
    }

    @Override // com.google.common.collect.h1, com.google.common.collect.v0
    Object writeReplace() {
        return super.writeReplace();
    }
}
