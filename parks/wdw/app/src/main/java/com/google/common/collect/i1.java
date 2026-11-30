package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;

/* JADX INFO: loaded from: classes34.dex */
public abstract class i1<E> extends h1<E> implements NavigableSet<E>, y2<E> {
    private static final long serialVersionUID = 912559;
    final transient Comparator<? super E> c;
    transient i1<E> d;

    public static final class a<E> extends h1.a<E> {
        private final Comparator<? super E> f;

        public a(Comparator<? super E> comparator) {
            this.f = (Comparator) com.google.common.base.s.s(comparator);
        }

        @Override // com.google.common.collect.h1.a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public a<E> a(E e) {
            super.a(e);
            return this;
        }

        @Override // com.google.common.collect.h1.a
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public a<E> j(E... eArr) {
            super.j(eArr);
            return this;
        }

        @Override // com.google.common.collect.h1.a
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public a<E> k(Iterable<? extends E> iterable) {
            super.k(iterable);
            return this;
        }

        @Override // com.google.common.collect.h1.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public a<E> l(Iterator<? extends E> it) {
            super.l(it);
            return this;
        }

        @Override // com.google.common.collect.h1.a
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public i1<E> n() {
            i1<E> i1VarF = i1.F(this.f, this.b, this.a);
            this.b = i1VarF.size();
            this.c = true;
            return i1VarF;
        }
    }

    private static class b<E> implements Serializable {
        private static final long serialVersionUID = 0;
        final Comparator<? super E> a;
        final Object[] b;

        public b(Comparator<? super E> comparator, Object[] objArr) {
            this.a = comparator;
            this.b = objArr;
        }

        /* JADX WARN: Multi-variable type inference failed */
        Object readResolve() {
            return new a(this.a).j(this.b).n();
        }
    }

    i1(Comparator<? super E> comparator) {
        this.c = comparator;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static <E> i1<E> F(Comparator<? super E> comparator, int i, E... eArr) {
        if (i == 0) {
            return N(comparator);
        }
        e2.c(eArr, i);
        Arrays.sort(eArr, 0, i, comparator);
        int i2 = 1;
        for (int i3 = 1; i3 < i; i3++) {
            ac0.e.c cVar = (Object) eArr[i3];
            if (comparator.compare(cVar, (Object) eArr[i2 - 1]) != 0) {
                eArr[i2] = cVar;
                i2++;
            }
        }
        Arrays.fill(eArr, i2, i, (Object) null);
        if (i2 < eArr.length / 2) {
            eArr = (E[]) Arrays.copyOf(eArr, i2);
        }
        return new q2(y0.l(eArr, i2), comparator);
    }

    public static <E> i1<E> G(Collection<? extends E> collection) {
        return I(g2.natural(), collection);
    }

    public static <E> i1<E> H(Comparator<? super E> comparator, Iterable<? extends E> iterable) {
        com.google.common.base.s.s(comparator);
        if (z2.b(comparator, iterable) && (iterable instanceof i1)) {
            i1<E> i1Var = (i1) iterable;
            if (!i1Var.i()) {
                return i1Var;
            }
        }
        Object[] objArrQ = k1.q(iterable);
        return F(comparator, objArrQ.length, objArrQ);
    }

    public static <E> i1<E> I(Comparator<? super E> comparator, Collection<? extends E> collection) {
        return H(comparator, collection);
    }

    static <E> q2<E> N(Comparator<? super E> comparator) {
        return g2.natural().equals(comparator) ? (q2<E>) q2.f : new q2<>(y0.x(), comparator);
    }

    static int c0(Comparator<?> comparator, Object obj, Object obj2) {
        return comparator.compare(obj, obj2);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    abstract i1<E> J();

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public abstract i3<E> descendingIterator();

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public i1<E> descendingSet() {
        i1<E> i1Var = this.d;
        if (i1Var != null) {
            return i1Var;
        }
        i1<E> i1VarJ = J();
        this.d = i1VarJ;
        i1VarJ.d = this;
        return i1VarJ;
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public i1<E> headSet(E e) {
        return headSet(e, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public i1<E> headSet(E e, boolean z) {
        return R(com.google.common.base.s.s(e), z);
    }

    abstract i1<E> R(E e, boolean z);

    @Override // java.util.NavigableSet, java.util.SortedSet
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public i1<E> subSet(E e, E e2) {
        return subSet(e, true, e2, false);
    }

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public i1<E> subSet(E e, boolean z, E e2, boolean z2) {
        com.google.common.base.s.s(e);
        com.google.common.base.s.s(e2);
        com.google.common.base.s.d(this.c.compare(e, e2) <= 0);
        return W(e, z, e2, z2);
    }

    abstract i1<E> W(E e, boolean z, E e2, boolean z2);

    @Override // java.util.NavigableSet, java.util.SortedSet
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public i1<E> tailSet(E e) {
        return tailSet(e, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public i1<E> tailSet(E e, boolean z) {
        return Z(com.google.common.base.s.s(e), z);
    }

    abstract i1<E> Z(E e, boolean z);

    int a0(Object obj, Object obj2) {
        return c0(this.c, obj, obj2);
    }

    @Override // java.util.NavigableSet
    public E ceiling(E e) {
        return (E) k1.h(tailSet(e, true), null);
    }

    @Override // java.util.SortedSet, com.google.common.collect.y2
    public Comparator<? super E> comparator() {
        return this.c;
    }

    @Override // java.util.SortedSet
    public E first() {
        return iterator().next();
    }

    @Override // java.util.NavigableSet
    public E floor(E e) {
        return (E) l1.r(headSet(e, true).descendingIterator(), null);
    }

    @Override // java.util.NavigableSet
    public E higher(E e) {
        return (E) k1.h(tailSet(e, false), null);
    }

    @Override // com.google.common.collect.h1, com.google.common.collect.v0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: j */
    public abstract i3<E> iterator();

    @Override // java.util.SortedSet
    public E last() {
        return descendingIterator().next();
    }

    @Override // java.util.NavigableSet
    public E lower(E e) {
        return (E) l1.r(headSet(e, false).descendingIterator(), null);
    }

    @Override // java.util.NavigableSet
    @Deprecated
    public final E pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    @Deprecated
    public final E pollLast() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.h1, com.google.common.collect.v0
    Object writeReplace() {
        return new b(this.c, toArray());
    }
}
