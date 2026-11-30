package com.google.common.collect;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes34.dex */
abstract class h<E> extends AbstractCollection<E> implements y1<E> {
    private transient Set<E> a;
    private transient Set<y1.a<E>> b;

    class a extends z1.b<E> {
        a() {
        }

        @Override // com.google.common.collect.z1.b
        y1<E> h() {
            return h.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return h.this.g();
        }
    }

    class b extends z1.c<E> {
        b() {
        }

        @Override // com.google.common.collect.z1.c
        y1<E> h() {
            return h.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<y1.a<E>> iterator() {
            return h.this.h();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return h.this.e();
        }
    }

    h() {
    }

    public int L0(E e, int i) {
        return z1.k(this, e, i);
    }

    public int Q(E e, int i) {
        throw new UnsupportedOperationException();
    }

    public boolean V(E e, int i, int i2) {
        return z1.l(this, e, i, i2);
    }

    Set<E> a() {
        return new a();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(E e) {
        Q(e, 1);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection<? extends E> collection) {
        return z1.c(this, collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.y1
    public boolean contains(Object obj) {
        return count(obj) > 0;
    }

    Set<y1.a<E>> d() {
        return new b();
    }

    abstract int e();

    @Override // com.google.common.collect.y1
    public Set<E> elementSet() {
        Set<E> set = this.a;
        if (set != null) {
            return set;
        }
        Set<E> setA = a();
        this.a = setA;
        return setA;
    }

    @Override // com.google.common.collect.y1
    public Set<y1.a<E>> entrySet() {
        Set<y1.a<E>> set = this.b;
        if (set != null) {
            return set;
        }
        Set<y1.a<E>> setD = d();
        this.b = setD;
        return setD;
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        return z1.e(this, obj);
    }

    abstract Iterator<E> g();

    abstract Iterator<y1.a<E>> h();

    @Override // java.util.Collection
    public final int hashCode() {
        return entrySet().hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return entrySet().isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.y1
    public final boolean remove(Object obj) {
        return s1(obj, 1) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection<?> collection) {
        return z1.i(this, collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection<?> collection) {
        return z1.j(this, collection);
    }

    public abstract int s1(Object obj, int i);

    @Override // java.util.AbstractCollection
    public final String toString() {
        return entrySet().toString();
    }
}
