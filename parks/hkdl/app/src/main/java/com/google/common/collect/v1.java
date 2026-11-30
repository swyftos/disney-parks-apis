package com.google.common.collect;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class v1<E> extends p0<E> {
    final transient E c;

    v1(E e) {
        this.c = (E) com.google.common.base.p.s(e);
    }

    @Override // com.google.common.collect.p0, com.google.common.collect.h0
    public j0<E> a() {
        return j0.x(this.c);
    }

    @Override // com.google.common.collect.h0
    int c(Object[] objArr, int i) {
        objArr[i] = this.c;
        return i + 1;
    }

    @Override // com.google.common.collect.h0, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return this.c.equals(obj);
    }

    @Override // com.google.common.collect.h0
    boolean g() {
        return false;
    }

    @Override // com.google.common.collect.p0, com.google.common.collect.h0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: h */
    public b2<E> iterator() {
        return s0.x(this.c);
    }

    @Override // com.google.common.collect.p0, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return '[' + this.c.toString() + ']';
    }

    @Override // com.google.common.collect.p0, com.google.common.collect.h0
    Object writeReplace() {
        return super.writeReplace();
    }
}
