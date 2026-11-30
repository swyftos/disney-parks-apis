package com.google.common.collect;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes34.dex */
final class q2<E> extends i1<E> {
    static final q2<Comparable> f = new q2<>(y0.x(), g2.natural());
    final transient y0<E> e;

    q2(y0<E> y0Var, Comparator<? super E> comparator) {
        super(comparator);
        this.e = y0Var;
    }

    private int g0(Object obj) throws ClassCastException {
        return Collections.binarySearch(this.e, obj, h0());
    }

    @Override // com.google.common.collect.i1
    i1<E> J() {
        Comparator comparatorReverseOrder = Collections.reverseOrder(this.c);
        return isEmpty() ? i1.N(comparatorReverseOrder) : new q2(this.e.E(), comparatorReverseOrder);
    }

    @Override // com.google.common.collect.i1, java.util.NavigableSet
    /* JADX INFO: renamed from: K */
    public i3<E> descendingIterator() {
        return this.e.E().iterator();
    }

    @Override // com.google.common.collect.i1
    i1<E> R(E e, boolean z) {
        return d0(0, e0(e, z));
    }

    @Override // com.google.common.collect.i1
    i1<E> W(E e, boolean z, E e2, boolean z2) {
        return Z(e, z).R(e2, z2);
    }

    @Override // com.google.common.collect.i1
    i1<E> Z(E e, boolean z) {
        return d0(f0(e, z), size());
    }

    @Override // com.google.common.collect.h1, com.google.common.collect.v0
    public y0<E> a() {
        return this.e;
    }

    @Override // com.google.common.collect.i1, java.util.NavigableSet
    public E ceiling(E e) {
        int iF0 = f0(e, true);
        if (iF0 == size()) {
            return null;
        }
        return this.e.get(iF0);
    }

    @Override // com.google.common.collect.v0, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (obj != null) {
            try {
                if (g0(obj) >= 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        if (collection instanceof y1) {
            collection = ((y1) collection).elementSet();
        }
        if (!z2.b(comparator(), collection) || collection.size() <= 1) {
            return super.containsAll(collection);
        }
        i3<E> it = iterator();
        Iterator<?> it2 = collection.iterator();
        if (!it.hasNext()) {
            return false;
        }
        Object next = it2.next();
        E next2 = it.next();
        while (true) {
            try {
                int iA0 = a0(next2, next);
                if (iA0 < 0) {
                    if (!it.hasNext()) {
                        return false;
                    }
                    next2 = it.next();
                } else if (iA0 == 0) {
                    if (!it2.hasNext()) {
                        return true;
                    }
                    next = it2.next();
                } else if (iA0 > 0) {
                    return false;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
    }

    @Override // com.google.common.collect.v0
    int d(Object[] objArr, int i) {
        return this.e.d(objArr, i);
    }

    q2<E> d0(int i, int i2) {
        if (i == 0 && i2 == size()) {
            return this;
        }
        return i < i2 ? new q2<>(this.e.subList(i, i2), this.c) : i1.N(this.c);
    }

    @Override // com.google.common.collect.v0
    Object[] e() {
        return this.e.e();
    }

    int e0(E e, boolean z) {
        int iBinarySearch = Collections.binarySearch(this.e, com.google.common.base.s.s(e), comparator());
        if (iBinarySearch >= 0) {
            return z ? iBinarySearch + 1 : iBinarySearch;
        }
        return ~iBinarySearch;
    }

    @Override // com.google.common.collect.h1, java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        if (size() != set.size()) {
            return false;
        }
        if (isEmpty()) {
            return true;
        }
        if (!z2.b(this.c, set)) {
            return containsAll(set);
        }
        Iterator<E> it = set.iterator();
        try {
            i3<E> it2 = iterator();
            while (it2.hasNext()) {
                E next = it2.next();
                E next2 = it.next();
                if (next2 == null || a0(next, next2) != 0) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NoSuchElementException unused) {
            return false;
        }
    }

    int f0(E e, boolean z) {
        int iBinarySearch = Collections.binarySearch(this.e, com.google.common.base.s.s(e), comparator());
        if (iBinarySearch >= 0) {
            return z ? iBinarySearch : iBinarySearch + 1;
        }
        return ~iBinarySearch;
    }

    @Override // com.google.common.collect.i1, java.util.SortedSet
    public E first() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.e.get(0);
    }

    @Override // com.google.common.collect.i1, java.util.NavigableSet
    public E floor(E e) {
        int iE0 = e0(e, true) - 1;
        if (iE0 == -1) {
            return null;
        }
        return this.e.get(iE0);
    }

    @Override // com.google.common.collect.v0
    int g() {
        return this.e.g();
    }

    @Override // com.google.common.collect.v0
    int h() {
        return this.e.h();
    }

    Comparator<Object> h0() {
        return this.c;
    }

    @Override // com.google.common.collect.i1, java.util.NavigableSet
    public E higher(E e) {
        int iF0 = f0(e, false);
        if (iF0 == size()) {
            return null;
        }
        return this.e.get(iF0);
    }

    @Override // com.google.common.collect.v0
    boolean i() {
        return this.e.i();
    }

    @Override // com.google.common.collect.i1, com.google.common.collect.h1, com.google.common.collect.v0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: j */
    public i3<E> iterator() {
        return this.e.iterator();
    }

    @Override // com.google.common.collect.i1, java.util.SortedSet
    public E last() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.e.get(size() - 1);
    }

    @Override // com.google.common.collect.i1, java.util.NavigableSet
    public E lower(E e) {
        int iE0 = e0(e, false) - 1;
        if (iE0 == -1) {
            return null;
        }
        return this.e.get(iE0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.e.size();
    }

    @Override // com.google.common.collect.i1, com.google.common.collect.h1, com.google.common.collect.v0
    Object writeReplace() {
        return super.writeReplace();
    }
}
