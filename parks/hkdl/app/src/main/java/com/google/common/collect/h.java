package com.google.common.collect;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
abstract class h<E> extends AbstractCollection<E> implements a1<E> {
    private transient Set<E> a;
    private transient Set<a1.a<E>> b;

    class a extends b1.b<E> {
        a() {
        }

        @Override // com.google.common.collect.b1.b
        a1<E> a() {
            return h.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return h.this.e();
        }
    }

    class b extends b1.c<E> {
        b() {
        }

        @Override // com.google.common.collect.b1.c
        a1<E> a() {
            return h.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<a1.a<E>> iterator() {
            return h.this.f();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return h.this.d();
        }
    }

    h() {
    }

    @Override // com.google.common.collect.a1
    public Set<E> C1() {
        Set<E> set = this.a;
        if (set != null) {
            return set;
        }
        Set<E> setA = a();
        this.a = setA;
        return setA;
    }

    public int M(E e, int i) {
        throw new UnsupportedOperationException();
    }

    public int M0(E e, int i) {
        return b1.k(this, e, i);
    }

    public boolean T(E e, int i, int i2) {
        return b1.l(this, e, i, i2);
    }

    Set<E> a() {
        return new a();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(E e) {
        M(e, 1);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection<? extends E> collection) {
        return b1.c(this, collection);
    }

    Set<a1.a<E>> c() {
        return new b();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.a1
    public boolean contains(Object obj) {
        return U1(obj) > 0;
    }

    abstract int d();

    abstract Iterator<E> e();

    @Override // com.google.common.collect.a1
    public Set<a1.a<E>> entrySet() {
        Set<a1.a<E>> set = this.b;
        if (set != null) {
            return set;
        }
        Set<a1.a<E>> setC = c();
        this.b = setC;
        return setC;
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        return b1.e(this, obj);
    }

    abstract Iterator<a1.a<E>> f();

    @Override // java.util.Collection
    public final int hashCode() {
        return entrySet().hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return entrySet().isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.a1
    public final boolean remove(Object obj) {
        return y1(obj, 1) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection<?> collection) {
        return b1.i(this, collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection<?> collection) {
        return b1.j(this, collection);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return entrySet().toString();
    }

    public abstract int y1(Object obj, int i);
}
