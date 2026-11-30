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

/* JADX INFO: loaded from: classes34.dex */
public abstract class y0<E> extends v0<E> implements List<E>, RandomAccess {
    private static final j3<Object> b = new b(m2.e, 0);
    private static final long serialVersionUID = -889275714;

    public static final class a<E> extends v0.a<E> {
        public a() {
            this(4);
        }

        @Override // com.google.common.collect.v0.b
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

        public y0<E> m() {
            this.c = true;
            return y0.l(this.a, this.b);
        }

        y0<E> n(Comparator<? super E> comparator) {
            this.c = true;
            Arrays.sort(this.a, 0, this.b, comparator);
            return y0.l(this.a, this.b);
        }

        a(int i) {
            super(i);
        }
    }

    static class b<E> extends com.google.common.collect.a<E> {
        private final y0<E> c;

        b(y0<E> y0Var, int i) {
            super(y0Var.size(), i);
            this.c = y0Var;
        }

        @Override // com.google.common.collect.a
        protected E a(int i) {
            return this.c.get(i);
        }
    }

    private static class c<E> extends y0<E> {
        private final transient y0<E> c;

        c(y0<E> y0Var) {
            this.c = y0Var;
        }

        private int I(int i) {
            return (size() - 1) - i;
        }

        private int J(int i) {
            return size() - i;
        }

        @Override // com.google.common.collect.y0
        public y0<E> E() {
            return this.c;
        }

        @Override // com.google.common.collect.y0, java.util.List
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public y0<E> subList(int i, int i2) {
            com.google.common.base.s.x(i, i2, size());
            return this.c.subList(J(i2), J(i)).E();
        }

        @Override // com.google.common.collect.y0, com.google.common.collect.v0, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.c.contains(obj);
        }

        @Override // java.util.List
        public E get(int i) {
            com.google.common.base.s.q(i, size());
            return this.c.get(I(i));
        }

        @Override // com.google.common.collect.v0
        boolean i() {
            return this.c.i();
        }

        @Override // com.google.common.collect.y0, java.util.List
        public int indexOf(Object obj) {
            int iLastIndexOf = this.c.lastIndexOf(obj);
            if (iLastIndexOf >= 0) {
                return I(iLastIndexOf);
            }
            return -1;
        }

        @Override // com.google.common.collect.y0, com.google.common.collect.v0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.google.common.collect.y0, java.util.List
        public int lastIndexOf(Object obj) {
            int iIndexOf = this.c.indexOf(obj);
            if (iIndexOf >= 0) {
                return I(iIndexOf);
            }
            return -1;
        }

        @Override // com.google.common.collect.y0, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.c.size();
        }

        @Override // com.google.common.collect.y0, com.google.common.collect.v0
        Object writeReplace() {
            return super.writeReplace();
        }

        @Override // com.google.common.collect.y0, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
            return super.listIterator(i);
        }
    }

    static class d implements Serializable {
        private static final long serialVersionUID = 0;
        final Object[] a;

        d(Object[] objArr) {
            this.a = objArr;
        }

        Object readResolve() {
            return y0.u(this.a);
        }
    }

    class e extends y0<E> {
        final transient int c;
        final transient int d;

        e(int i, int i2) {
            this.c = i;
            this.d = i2;
        }

        @Override // com.google.common.collect.y0, java.util.List
        /* JADX INFO: renamed from: G */
        public y0<E> subList(int i, int i2) {
            com.google.common.base.s.x(i, i2, this.d);
            y0 y0Var = y0.this;
            int i3 = this.c;
            return y0Var.subList(i + i3, i2 + i3);
        }

        @Override // com.google.common.collect.v0
        Object[] e() {
            return y0.this.e();
        }

        @Override // com.google.common.collect.v0
        int g() {
            return y0.this.h() + this.c + this.d;
        }

        @Override // java.util.List
        public E get(int i) {
            com.google.common.base.s.q(i, this.d);
            return y0.this.get(i + this.c);
        }

        @Override // com.google.common.collect.v0
        int h() {
            return y0.this.h() + this.c;
        }

        @Override // com.google.common.collect.v0
        boolean i() {
            return true;
        }

        @Override // com.google.common.collect.y0, com.google.common.collect.v0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.google.common.collect.y0, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.d;
        }

        @Override // com.google.common.collect.y0, com.google.common.collect.v0
        Object writeReplace() {
            return super.writeReplace();
        }

        @Override // com.google.common.collect.y0, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
            return super.listIterator(i);
        }
    }

    y0() {
    }

    public static <E> y0<E> A(E e2, E e3, E e4) {
        return q(e2, e3, e4);
    }

    public static <E> y0<E> B(E e2, E e3, E e4, E e5, E e6) {
        return q(e2, e3, e4, e5, e6);
    }

    public static <E> y0<E> C(E e2, E e3, E e4, E e5, E e6, E e7) {
        return q(e2, e3, e4, e5, e6, e7);
    }

    @SafeVarargs
    public static <E> y0<E> D(E e2, E e3, E e4, E e5, E e6, E e7, E e8, E e9, E e10, E e11, E e12, E e13, E... eArr) {
        com.google.common.base.s.e(eArr.length <= 2147483635, "the total number of elements must fit in an int");
        Object[] objArr = new Object[eArr.length + 12];
        objArr[0] = e2;
        objArr[1] = e3;
        objArr[2] = e4;
        objArr[3] = e5;
        objArr[4] = e6;
        objArr[5] = e7;
        objArr[6] = e8;
        objArr[7] = e9;
        objArr[8] = e10;
        objArr[9] = e11;
        objArr[10] = e12;
        objArr[11] = e13;
        System.arraycopy(eArr, 0, objArr, 12, eArr.length);
        return q(objArr);
    }

    public static <E> y0<E> F(Comparator<? super E> comparator, Iterable<? extends E> iterable) {
        com.google.common.base.s.s(comparator);
        Object[] objArrQ = k1.q(iterable);
        e2.b(objArrQ);
        Arrays.sort(objArrQ, comparator);
        return k(objArrQ);
    }

    static <E> y0<E> k(Object[] objArr) {
        return l(objArr, objArr.length);
    }

    static <E> y0<E> l(Object[] objArr, int i) {
        return i == 0 ? x() : new m2(objArr, i);
    }

    public static <E> a<E> o() {
        return new a<>();
    }

    public static <E> a<E> p(int i) {
        t.b(i, "expectedSize");
        return new a<>(i);
    }

    private static <E> y0<E> q(Object... objArr) {
        return k(e2.b(objArr));
    }

    public static <E> y0<E> r(Iterable<? extends E> iterable) {
        com.google.common.base.s.s(iterable);
        return iterable instanceof Collection ? s((Collection) iterable) : t(iterable.iterator());
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E> y0<E> s(Collection<? extends E> collection) {
        if (!(collection instanceof v0)) {
            return q(collection.toArray());
        }
        y0<E> y0VarA = ((v0) collection).a();
        return y0VarA.i() ? k(y0VarA.toArray()) : y0VarA;
    }

    public static <E> y0<E> t(Iterator<? extends E> it) {
        if (!it.hasNext()) {
            return x();
        }
        E next = it.next();
        return !it.hasNext() ? y(next) : new a().a(next).l(it).m();
    }

    public static <E> y0<E> u(E[] eArr) {
        return eArr.length == 0 ? x() : q((Object[]) eArr.clone());
    }

    public static <E> y0<E> x() {
        return (y0<E>) m2.e;
    }

    public static <E> y0<E> y(E e2) {
        return q(e2);
    }

    public static <E> y0<E> z(E e2, E e3) {
        return q(e2, e3);
    }

    public y0<E> E() {
        return size() <= 1 ? this : new c(this);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: G */
    public y0<E> subList(int i, int i2) {
        com.google.common.base.s.x(i, i2, size());
        int i3 = i2 - i;
        if (i3 == size()) {
            return this;
        }
        return i3 == 0 ? x() : H(i, i2);
    }

    y0<E> H(int i, int i2) {
        return new e(i, i2 - i);
    }

    @Override // com.google.common.collect.v0
    @Deprecated
    public final y0<E> a() {
        return this;
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int i, E e2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int i, Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.v0, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // com.google.common.collect.v0
    int d(Object[] objArr, int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = get(i2);
        }
        return i + size;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return q1.d(this, obj);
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
        return q1.e(this, obj);
    }

    @Override // com.google.common.collect.v0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: j */
    public i3<E> iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return q1.g(this, obj);
    }

    @Override // java.util.List
    @Deprecated
    public final E remove(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final E set(int i, E e2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public j3<E> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public j3<E> listIterator(int i) {
        com.google.common.base.s.v(i, size());
        return isEmpty() ? (j3<E>) b : new b(this, i);
    }

    @Override // com.google.common.collect.v0
    Object writeReplace() {
        return new d(toArray());
    }
}
