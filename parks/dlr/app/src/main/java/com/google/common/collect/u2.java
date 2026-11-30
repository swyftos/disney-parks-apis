package com.google.common.collect;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
final class u2<E> extends e1<E> {
    final transient E c;

    u2(E e) {
        this.c = (E) com.google.common.base.s.s(e);
    }

    @Override // com.google.common.collect.e1, com.google.common.collect.s0
    public v0<E> a() {
        return v0.z(this.c);
    }

    @Override // com.google.common.collect.s0, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return this.c.equals(obj);
    }

    @Override // com.google.common.collect.s0
    int d(Object[] objArr, int i) {
        objArr[i] = this.c;
        return i + 1;
    }

    @Override // com.google.common.collect.e1, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // com.google.common.collect.s0
    boolean i() {
        return false;
    }

    @Override // com.google.common.collect.e1, com.google.common.collect.s0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: j */
    public d3<E> iterator() {
        return i1.x(this.c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return '[' + this.c.toString() + ']';
    }

    @Override // com.google.common.collect.e1, com.google.common.collect.s0
    Object writeReplace() {
        return super.writeReplace();
    }
}
