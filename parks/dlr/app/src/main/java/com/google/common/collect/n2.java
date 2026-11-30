package com.google.common.collect;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
final class n2<E> extends f1<E> {
    static final n2<Comparable> f = new n2<>(v0.y(), d2.natural());
    final transient v0<E> e;

    n2(v0<E> v0Var, Comparator<? super E> comparator) {
        super(comparator);
        this.e = v0Var;
    }

    private int m0(Object obj) throws ClassCastException {
        return Collections.binarySearch(this.e, obj, n0());
    }

    @Override // com.google.common.collect.f1
    f1<E> L() {
        Comparator comparatorReverseOrder = Collections.reverseOrder(this.c);
        return isEmpty() ? f1.R(comparatorReverseOrder) : new n2(this.e.F(), comparatorReverseOrder);
    }

    @Override // com.google.common.collect.f1, java.util.NavigableSet
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public d3<E> descendingIterator() {
        return this.e.F().iterator();
    }

    @Override // com.google.common.collect.f1
    f1<E> U(E e, boolean z) {
        return i0(0, k0(e, z));
    }

    @Override // com.google.common.collect.e1, com.google.common.collect.s0
    public v0<E> a() {
        return this.e;
    }

    @Override // com.google.common.collect.f1
    f1<E> a0(E e, boolean z, E e2, boolean z2) {
        return f0(e, z).U(e2, z2);
    }

    @Override // com.google.common.collect.f1, java.util.NavigableSet
    public E ceiling(E e) {
        int iL0 = l0(e, true);
        if (iL0 == size()) {
            return null;
        }
        return this.e.get(iL0);
    }

    @Override // com.google.common.collect.s0, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        if (obj != null) {
            try {
                if (m0(obj) >= 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        if (collection instanceof v1) {
            collection = ((v1) collection).elementSet();
        }
        if (!w2.b(comparator(), collection) || collection.size() <= 1) {
            return super.containsAll(collection);
        }
        d3<E> it = iterator();
        Iterator<?> it2 = collection.iterator();
        if (!it.hasNext()) {
            return false;
        }
        Object next = it2.next();
        E next2 = it.next();
        while (true) {
            try {
                int iG0 = g0(next2, next);
                if (iG0 < 0) {
                    if (!it.hasNext()) {
                        return false;
                    }
                    next2 = it.next();
                } else if (iG0 == 0) {
                    if (!it2.hasNext()) {
                        return true;
                    }
                    next = it2.next();
                } else if (iG0 > 0) {
                    return false;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
    }

    @Override // com.google.common.collect.s0
    int d(Object[] objArr, int i) {
        return this.e.d(objArr, i);
    }

    @Override // com.google.common.collect.s0
    Object[] e() {
        return this.e.e();
    }

    @Override // com.google.common.collect.e1, java.util.Collection, java.util.Set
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
        if (!w2.b(this.c, set)) {
            return containsAll(set);
        }
        Iterator<E> it = set.iterator();
        try {
            d3<E> it2 = iterator();
            while (it2.hasNext()) {
                E next = it2.next();
                E next2 = it.next();
                if (next2 == null || g0(next, next2) != 0) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NoSuchElementException unused) {
            return false;
        }
    }

    @Override // com.google.common.collect.f1
    f1<E> f0(E e, boolean z) {
        return i0(l0(e, z), size());
    }

    @Override // com.google.common.collect.f1, java.util.SortedSet
    public E first() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.e.get(0);
    }

    @Override // com.google.common.collect.f1, java.util.NavigableSet
    public E floor(E e) {
        int iK0 = k0(e, true) - 1;
        if (iK0 == -1) {
            return null;
        }
        return this.e.get(iK0);
    }

    @Override // com.google.common.collect.s0
    int g() {
        return this.e.g();
    }

    @Override // com.google.common.collect.s0
    int h() {
        return this.e.h();
    }

    @Override // com.google.common.collect.f1, java.util.NavigableSet
    public E higher(E e) {
        int iL0 = l0(e, false);
        if (iL0 == size()) {
            return null;
        }
        return this.e.get(iL0);
    }

    @Override // com.google.common.collect.s0
    boolean i() {
        return this.e.i();
    }

    n2<E> i0(int i, int i2) {
        if (i == 0 && i2 == size()) {
            return this;
        }
        return i < i2 ? new n2<>(this.e.subList(i, i2), this.c) : f1.R(this.c);
    }

    @Override // com.google.common.collect.f1, com.google.common.collect.e1, com.google.common.collect.s0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: j */
    public d3<E> iterator() {
        return this.e.iterator();
    }

    int k0(E e, boolean z) {
        int iBinarySearch = Collections.binarySearch(this.e, com.google.common.base.s.s(e), comparator());
        if (iBinarySearch >= 0) {
            return z ? iBinarySearch + 1 : iBinarySearch;
        }
        return ~iBinarySearch;
    }

    int l0(E e, boolean z) {
        int iBinarySearch = Collections.binarySearch(this.e, com.google.common.base.s.s(e), comparator());
        if (iBinarySearch >= 0) {
            return z ? iBinarySearch : iBinarySearch + 1;
        }
        return ~iBinarySearch;
    }

    @Override // com.google.common.collect.f1, java.util.SortedSet
    public E last() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.e.get(size() - 1);
    }

    @Override // com.google.common.collect.f1, java.util.NavigableSet
    public E lower(E e) {
        int iK0 = k0(e, false) - 1;
        if (iK0 == -1) {
            return null;
        }
        return this.e.get(iK0);
    }

    Comparator<Object> n0() {
        return this.c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.e.size();
    }

    @Override // com.google.common.collect.f1, com.google.common.collect.e1, com.google.common.collect.s0
    Object writeReplace() {
        return super.writeReplace();
    }
}
