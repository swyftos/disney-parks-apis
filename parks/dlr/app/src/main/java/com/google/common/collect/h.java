package com.google.common.collect;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
abstract class h<E> extends AbstractCollection<E> implements v1<E> {
    private transient Set<E> a;
    private transient Set<v1.a<E>> b;

    class a extends w1.b<E> {
        a() {
        }

        @Override // com.google.common.collect.w1.b
        v1<E> h() {
            return h.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return h.this.g();
        }
    }

    class b extends w1.c<E> {
        b() {
        }

        @Override // com.google.common.collect.w1.c
        v1<E> h() {
            return h.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<v1.a<E>> iterator() {
            return h.this.h();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return h.this.e();
        }
    }

    h() {
    }

    public int N0(E e, int i) {
        return w1.k(this, e, i);
    }

    public int O(E e, int i) {
        throw new UnsupportedOperationException();
    }

    public boolean W(E e, int i, int i2) {
        return w1.l(this, e, i, i2);
    }

    Set<E> a() {
        return new a();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(E e) {
        O(e, 1);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection<? extends E> collection) {
        return w1.c(this, collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.v1
    public boolean contains(Object obj) {
        return count(obj) > 0;
    }

    Set<v1.a<E>> d() {
        return new b();
    }

    abstract int e();

    @Override // com.google.common.collect.v1
    public Set<E> elementSet() {
        Set<E> set = this.a;
        if (set != null) {
            return set;
        }
        Set<E> setA = a();
        this.a = setA;
        return setA;
    }

    @Override // com.google.common.collect.v1
    public Set<v1.a<E>> entrySet() {
        Set<v1.a<E>> set = this.b;
        if (set != null) {
            return set;
        }
        Set<v1.a<E>> setD = d();
        this.b = setD;
        return setD;
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        return w1.e(this, obj);
    }

    abstract Iterator<E> g();

    abstract Iterator<v1.a<E>> h();

    @Override // java.util.Collection
    public final int hashCode() {
        return entrySet().hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return entrySet().isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.v1
    public final boolean remove(Object obj) {
        return y1(obj, 1) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection<?> collection) {
        return w1.i(this, collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection<?> collection) {
        return w1.j(this, collection);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return entrySet().toString();
    }

    public abstract int y1(Object obj, int i);
}
