package com.google.common.collect;

import android.R;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public abstract class f1<E> extends e1<E> implements NavigableSet<E>, v2<E> {
    private static final long serialVersionUID = 912559;
    final transient Comparator<? super E> c;
    transient f1<E> d;

    public static final class a<E> extends e1.a<E> {
        private final Comparator<? super E> f;

        public a(Comparator<? super E> comparator) {
            this.f = (Comparator) com.google.common.base.s.s(comparator);
        }

        @Override // com.google.common.collect.e1.a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public a<E> a(E e) {
            super.a(e);
            return this;
        }

        @Override // com.google.common.collect.e1.a
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public a<E> j(E... eArr) {
            super.j(eArr);
            return this;
        }

        @Override // com.google.common.collect.e1.a
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public a<E> k(Iterable<? extends E> iterable) {
            super.k(iterable);
            return this;
        }

        @Override // com.google.common.collect.e1.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public a<E> l(Iterator<? extends E> it) {
            super.l(it);
            return this;
        }

        @Override // com.google.common.collect.e1.a
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public f1<E> n() {
            f1<E> f1VarG = f1.G(this.f, this.b, this.a);
            this.b = f1VarG.size();
            this.c = true;
            return f1VarG;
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

    f1(Comparator<? super E> comparator) {
        this.c = comparator;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static <E> f1<E> G(Comparator<? super E> comparator, int i, E... eArr) {
        if (i == 0) {
            return R(comparator);
        }
        b2.c(eArr, i);
        Arrays.sort(eArr, 0, i, comparator);
        int i2 = 1;
        for (int i3 = 1; i3 < i; i3++) {
            R.color colorVar = (Object) eArr[i3];
            if (comparator.compare(colorVar, (Object) eArr[i2 - 1]) != 0) {
                eArr[i2] = colorVar;
                i2++;
            }
        }
        Arrays.fill(eArr, i2, i, (Object) null);
        if (i2 < eArr.length / 2) {
            eArr = (E[]) Arrays.copyOf(eArr, i2);
        }
        return new n2(v0.l(eArr, i2), comparator);
    }

    public static <E> f1<E> H(Collection<? extends E> collection) {
        return J(d2.natural(), collection);
    }

    public static <E> f1<E> I(Comparator<? super E> comparator, Iterable<? extends E> iterable) {
        com.google.common.base.s.s(comparator);
        if (w2.b(comparator, iterable) && (iterable instanceof f1)) {
            f1<E> f1Var = (f1) iterable;
            if (!f1Var.i()) {
                return f1Var;
            }
        }
        Object[] objArrQ = h1.q(iterable);
        return G(comparator, objArrQ.length, objArrQ);
    }

    public static <E> f1<E> J(Comparator<? super E> comparator, Collection<? extends E> collection) {
        return I(comparator, collection);
    }

    static <E> n2<E> R(Comparator<? super E> comparator) {
        return d2.natural().equals(comparator) ? (n2<E>) n2.f : new n2<>(v0.y(), comparator);
    }

    static int h0(Comparator<?> comparator, Object obj, Object obj2) {
        return comparator.compare(obj, obj2);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    abstract f1<E> L();

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: M */
    public abstract d3<E> descendingIterator();

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public f1<E> descendingSet() {
        f1<E> f1Var = this.d;
        if (f1Var != null) {
            return f1Var;
        }
        f1<E> f1VarL = L();
        this.d = f1VarL;
        f1VarL.d = this;
        return f1VarL;
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public f1<E> headSet(E e) {
        return headSet(e, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public f1<E> headSet(E e, boolean z) {
        return U(com.google.common.base.s.s(e), z);
    }

    abstract f1<E> U(E e, boolean z);

    @Override // java.util.NavigableSet, java.util.SortedSet
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public f1<E> subSet(E e, E e2) {
        return subSet(e, true, e2, false);
    }

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public f1<E> subSet(E e, boolean z, E e2, boolean z2) {
        com.google.common.base.s.s(e);
        com.google.common.base.s.s(e2);
        com.google.common.base.s.d(this.c.compare(e, e2) <= 0);
        return a0(e, z, e2, z2);
    }

    abstract f1<E> a0(E e, boolean z, E e2, boolean z2);

    @Override // java.util.NavigableSet, java.util.SortedSet
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public f1<E> tailSet(E e) {
        return tailSet(e, true);
    }

    @Override // java.util.NavigableSet
    public E ceiling(E e) {
        return (E) h1.h(tailSet(e, true), null);
    }

    @Override // java.util.SortedSet, com.google.common.collect.v2
    public Comparator<? super E> comparator() {
        return this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public f1<E> tailSet(E e, boolean z) {
        return f0(com.google.common.base.s.s(e), z);
    }

    abstract f1<E> f0(E e, boolean z);

    @Override // java.util.SortedSet
    public E first() {
        return iterator().next();
    }

    @Override // java.util.NavigableSet
    public E floor(E e) {
        return (E) i1.r(headSet(e, true).descendingIterator(), null);
    }

    int g0(Object obj, Object obj2) {
        return h0(this.c, obj, obj2);
    }

    @Override // java.util.NavigableSet
    public E higher(E e) {
        return (E) h1.h(tailSet(e, false), null);
    }

    @Override // com.google.common.collect.e1, com.google.common.collect.s0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: j */
    public abstract d3<E> iterator();

    @Override // java.util.SortedSet
    public E last() {
        return descendingIterator().next();
    }

    @Override // java.util.NavigableSet
    public E lower(E e) {
        return (E) i1.r(headSet(e, false).descendingIterator(), null);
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

    @Override // com.google.common.collect.e1, com.google.common.collect.s0
    Object writeReplace() {
        return new b(this.c, toArray());
    }
}
