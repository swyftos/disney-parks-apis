package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public abstract class j0<E> extends h0<E> implements List<E>, RandomAccess {
    private static final c2<Object> b = new b(m1.e, 0);
    private static final long serialVersionUID = -889275714;

    public static final class a<E> extends h0.a<E> {
        public a() {
            this(4);
        }

        @Override // com.google.common.collect.h0.b
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public a<E> a(E e) {
            super.e(e);
            return this;
        }

        public a<E> j(E... eArr) {
            super.f(eArr);
            return this;
        }

        public a<E> k(Iterable<? extends E> iterable) {
            super.b(iterable);
            return this;
        }

        public a<E> l(Iterator<? extends E> it) {
            super.c(it);
            return this;
        }

        public j0<E> m() {
            this.c = true;
            return j0.j(this.a, this.b);
        }

        j0<E> n(Comparator<? super E> comparator) {
            this.c = true;
            Arrays.sort(this.a, 0, this.b, comparator);
            return j0.j(this.a, this.b);
        }

        a(int i) {
            super(i);
        }
    }

    static class b<E> extends com.google.common.collect.a<E> {
        private final j0<E> c;

        b(j0<E> j0Var, int i) {
            super(j0Var.size(), i);
            this.c = j0Var;
        }

        @Override // com.google.common.collect.a
        protected E a(int i) {
            return this.c.get(i);
        }
    }

    static class c implements Serializable {
        private static final long serialVersionUID = 0;
        final Object[] a;

        c(Object[] objArr) {
            this.a = objArr;
        }

        Object readResolve() {
            return j0.t(this.a);
        }
    }

    class d extends j0<E> {
        final transient int c;
        final transient int d;

        d(int i, int i2) {
            this.c = i;
            this.d = i2;
        }

        @Override // com.google.common.collect.j0, java.util.List
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public j0<E> subList(int i, int i2) {
            com.google.common.base.p.x(i, i2, this.d);
            j0 j0Var = j0.this;
            int i3 = this.c;
            return j0Var.subList(i + i3, i2 + i3);
        }

        @Override // com.google.common.collect.h0
        Object[] d() {
            return j0.this.d();
        }

        @Override // com.google.common.collect.h0
        int e() {
            return j0.this.f() + this.c + this.d;
        }

        @Override // com.google.common.collect.h0
        int f() {
            return j0.this.f() + this.c;
        }

        @Override // com.google.common.collect.h0
        boolean g() {
            return true;
        }

        @Override // java.util.List
        public E get(int i) {
            com.google.common.base.p.q(i, this.d);
            return j0.this.get(i + this.c);
        }

        @Override // com.google.common.collect.j0, com.google.common.collect.h0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.google.common.collect.j0, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.d;
        }

        @Override // com.google.common.collect.j0, com.google.common.collect.h0
        Object writeReplace() {
            return super.writeReplace();
        }

        @Override // com.google.common.collect.j0, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
            return super.listIterator(i);
        }
    }

    j0() {
    }

    public static <E> j0<E> A(E e, E e2, E e3) {
        return o(e, e2, e3);
    }

    public static <E> j0<E> B(E e, E e2, E e3, E e4, E e5) {
        return o(e, e2, e3, e4, e5);
    }

    public static <E> j0<E> C(E e, E e2, E e3, E e4, E e5, E e6) {
        return o(e, e2, e3, e4, e5, e6);
    }

    @SafeVarargs
    public static <E> j0<E> D(E e, E e2, E e3, E e4, E e5, E e6, E e7, E e8, E e9, E e10, E e11, E e12, E... eArr) {
        com.google.common.base.p.e(eArr.length <= 2147483635, "the total number of elements must fit in an int");
        Object[] objArr = new Object[eArr.length + 12];
        objArr[0] = e;
        objArr[1] = e2;
        objArr[2] = e3;
        objArr[3] = e4;
        objArr[4] = e5;
        objArr[5] = e6;
        objArr[6] = e7;
        objArr[7] = e8;
        objArr[8] = e9;
        objArr[9] = e10;
        objArr[10] = e11;
        objArr[11] = e12;
        System.arraycopy(eArr, 0, objArr, 12, eArr.length);
        return o(objArr);
    }

    public static <E> j0<E> E(Comparator<? super E> comparator, Iterable<? extends E> iterable) {
        com.google.common.base.p.s(comparator);
        Object[] objArrP = r0.p(iterable);
        g1.b(objArrP);
        Arrays.sort(objArrP, comparator);
        return i(objArrP);
    }

    static <E> j0<E> i(Object[] objArr) {
        return j(objArr, objArr.length);
    }

    static <E> j0<E> j(Object[] objArr, int i) {
        return i == 0 ? w() : new m1(objArr, i);
    }

    public static <E> a<E> m() {
        return new a<>();
    }

    public static <E> a<E> n(int i) {
        p.b(i, "expectedSize");
        return new a<>(i);
    }

    private static <E> j0<E> o(Object... objArr) {
        return i(g1.b(objArr));
    }

    public static <E> j0<E> p(Iterable<? extends E> iterable) {
        com.google.common.base.p.s(iterable);
        return iterable instanceof Collection ? q((Collection) iterable) : r(iterable.iterator());
    }

    public static <E> j0<E> q(Collection<? extends E> collection) {
        if (!(collection instanceof h0)) {
            return o(collection.toArray());
        }
        j0<E> j0VarA = ((h0) collection).a();
        return j0VarA.g() ? i(j0VarA.toArray()) : j0VarA;
    }

    public static <E> j0<E> r(Iterator<? extends E> it) {
        if (!it.hasNext()) {
            return w();
        }
        E next = it.next();
        return !it.hasNext() ? x(next) : new a().a(next).l(it).m();
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E> j0<E> t(E[] eArr) {
        return eArr.length == 0 ? w() : o((Object[]) eArr.clone());
    }

    public static <E> j0<E> w() {
        return (j0<E>) m1.e;
    }

    public static <E> j0<E> x(E e) {
        return o(e);
    }

    public static <E> j0<E> z(E e, E e2) {
        return o(e, e2);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: F */
    public j0<E> subList(int i, int i2) {
        com.google.common.base.p.x(i, i2, size());
        int i3 = i2 - i;
        if (i3 == size()) {
            return this;
        }
        return i3 == 0 ? w() : G(i, i2);
    }

    j0<E> G(int i, int i2) {
        return new d(i, i2 - i);
    }

    @Override // com.google.common.collect.h0
    @Deprecated
    public final j0<E> a() {
        return this;
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int i, E e) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int i, Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.h0
    int c(Object[] objArr, int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = get(i2);
        }
        return i + size;
    }

    @Override // com.google.common.collect.h0, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return u0.c(this, obj);
    }

    @Override // com.google.common.collect.h0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public b2<E> iterator() {
        return listIterator();
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int size = size();
        int i = 1;
        for (int i2 = 0; i2 < size; i2++) {
            i = ~(~((i * 31) + get(i2).hashCode()));
        }
        return i;
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return u0.d(this, obj);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return u0.f(this, obj);
    }

    @Override // java.util.List
    @Deprecated
    public final E remove(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final E set(int i, E e) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public c2<E> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public c2<E> listIterator(int i) {
        com.google.common.base.p.v(i, size());
        return isEmpty() ? (c2<E>) b : new b(this, i);
    }

    @Override // com.google.common.collect.h0
    Object writeReplace() {
        return new c(toArray());
    }
}
