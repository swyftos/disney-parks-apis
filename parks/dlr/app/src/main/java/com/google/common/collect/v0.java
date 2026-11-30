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

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public abstract class v0<E> extends s0<E> implements List<E>, RandomAccess {
    private static final e3<Object> b = new b(j2.e, 0);
    private static final long serialVersionUID = -889275714;

    public static final class a<E> extends s0.a<E> {
        public a() {
            this(4);
        }

        @Override // com.google.common.collect.s0.b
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

        public v0<E> m() {
            this.c = true;
            return v0.l(this.a, this.b);
        }

        v0<E> n(Comparator<? super E> comparator) {
            this.c = true;
            Arrays.sort(this.a, 0, this.b, comparator);
            return v0.l(this.a, this.b);
        }

        a(int i) {
            super(i);
        }
    }

    static class b<E> extends com.google.common.collect.a<E> {
        private final v0<E> c;

        b(v0<E> v0Var, int i) {
            super(v0Var.size(), i);
            this.c = v0Var;
        }

        @Override // com.google.common.collect.a
        protected E a(int i) {
            return this.c.get(i);
        }
    }

    private static class c<E> extends v0<E> {
        private final transient v0<E> c;

        c(v0<E> v0Var) {
            this.c = v0Var;
        }

        private int J(int i) {
            return (size() - 1) - i;
        }

        private int L(int i) {
            return size() - i;
        }

        @Override // com.google.common.collect.v0
        public v0<E> F() {
            return this.c;
        }

        @Override // com.google.common.collect.v0, java.util.List
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public v0<E> subList(int i, int i2) {
            com.google.common.base.s.x(i, i2, size());
            return this.c.subList(L(i2), L(i)).F();
        }

        @Override // com.google.common.collect.v0, com.google.common.collect.s0, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return this.c.contains(obj);
        }

        @Override // java.util.List
        public E get(int i) {
            com.google.common.base.s.q(i, size());
            return this.c.get(J(i));
        }

        @Override // com.google.common.collect.s0
        boolean i() {
            return this.c.i();
        }

        @Override // com.google.common.collect.v0, java.util.List
        public int indexOf(Object obj) {
            int iLastIndexOf = this.c.lastIndexOf(obj);
            if (iLastIndexOf >= 0) {
                return J(iLastIndexOf);
            }
            return -1;
        }

        @Override // com.google.common.collect.v0, com.google.common.collect.s0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.google.common.collect.v0, java.util.List
        public int lastIndexOf(Object obj) {
            int iIndexOf = this.c.indexOf(obj);
            if (iIndexOf >= 0) {
                return J(iIndexOf);
            }
            return -1;
        }

        @Override // com.google.common.collect.v0, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.c.size();
        }

        @Override // com.google.common.collect.v0, com.google.common.collect.s0
        Object writeReplace() {
            return super.writeReplace();
        }

        @Override // com.google.common.collect.v0, java.util.List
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
            return v0.t(this.a);
        }
    }

    class e extends v0<E> {
        final transient int c;
        final transient int d;

        e(int i, int i2) {
            this.c = i;
            this.d = i2;
        }

        @Override // com.google.common.collect.v0, java.util.List
        /* JADX INFO: renamed from: H */
        public v0<E> subList(int i, int i2) {
            com.google.common.base.s.x(i, i2, this.d);
            v0 v0Var = v0.this;
            int i3 = this.c;
            return v0Var.subList(i + i3, i2 + i3);
        }

        @Override // com.google.common.collect.s0
        Object[] e() {
            return v0.this.e();
        }

        @Override // com.google.common.collect.s0
        int g() {
            return v0.this.h() + this.c + this.d;
        }

        @Override // java.util.List
        public E get(int i) {
            com.google.common.base.s.q(i, this.d);
            return v0.this.get(i + this.c);
        }

        @Override // com.google.common.collect.s0
        int h() {
            return v0.this.h() + this.c;
        }

        @Override // com.google.common.collect.s0
        boolean i() {
            return true;
        }

        @Override // com.google.common.collect.v0, com.google.common.collect.s0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.google.common.collect.v0, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.d;
        }

        @Override // com.google.common.collect.v0, com.google.common.collect.s0
        Object writeReplace() {
            return super.writeReplace();
        }

        @Override // com.google.common.collect.v0, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
            return super.listIterator(i);
        }
    }

    v0() {
    }

    public static <E> v0<E> A(E e2, E e3) {
        return p(e2, e3);
    }

    public static <E> v0<E> B(E e2, E e3, E e4) {
        return p(e2, e3, e4);
    }

    public static <E> v0<E> C(E e2, E e3, E e4, E e5, E e6) {
        return p(e2, e3, e4, e5, e6);
    }

    public static <E> v0<E> D(E e2, E e3, E e4, E e5, E e6, E e7) {
        return p(e2, e3, e4, e5, e6, e7);
    }

    @SafeVarargs
    public static <E> v0<E> E(E e2, E e3, E e4, E e5, E e6, E e7, E e8, E e9, E e10, E e11, E e12, E e13, E... eArr) {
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
        return p(objArr);
    }

    public static <E> v0<E> G(Comparator<? super E> comparator, Iterable<? extends E> iterable) {
        com.google.common.base.s.s(comparator);
        Object[] objArrQ = h1.q(iterable);
        b2.b(objArrQ);
        Arrays.sort(objArrQ, comparator);
        return k(objArrQ);
    }

    static <E> v0<E> k(Object[] objArr) {
        return l(objArr, objArr.length);
    }

    static <E> v0<E> l(Object[] objArr, int i) {
        return i == 0 ? y() : new j2(objArr, i);
    }

    public static <E> a<E> m() {
        return new a<>();
    }

    public static <E> a<E> o(int i) {
        r.b(i, "expectedSize");
        return new a<>(i);
    }

    private static <E> v0<E> p(Object... objArr) {
        return k(b2.b(objArr));
    }

    public static <E> v0<E> q(Iterable<? extends E> iterable) {
        com.google.common.base.s.s(iterable);
        return iterable instanceof Collection ? r((Collection) iterable) : s(iterable.iterator());
    }

    public static <E> v0<E> r(Collection<? extends E> collection) {
        if (!(collection instanceof s0)) {
            return p(collection.toArray());
        }
        v0<E> v0VarA = ((s0) collection).a();
        return v0VarA.i() ? k(v0VarA.toArray()) : v0VarA;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E> v0<E> s(Iterator<? extends E> it) {
        if (!it.hasNext()) {
            return y();
        }
        E next = it.next();
        return !it.hasNext() ? z(next) : new a().a(next).l(it).m();
    }

    public static <E> v0<E> t(E[] eArr) {
        return eArr.length == 0 ? y() : p((Object[]) eArr.clone());
    }

    public static <E> v0<E> y() {
        return (v0<E>) j2.e;
    }

    public static <E> v0<E> z(E e2) {
        return p(e2);
    }

    public v0<E> F() {
        return size() <= 1 ? this : new c(this);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: H */
    public v0<E> subList(int i, int i2) {
        com.google.common.base.s.x(i, i2, size());
        int i3 = i2 - i;
        if (i3 == size()) {
            return this;
        }
        return i3 == 0 ? y() : I(i, i2);
    }

    v0<E> I(int i, int i2) {
        return new e(i, i2 - i);
    }

    @Override // com.google.common.collect.s0
    @Deprecated
    public final v0<E> a() {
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

    @Override // com.google.common.collect.s0, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // com.google.common.collect.s0
    int d(Object[] objArr, int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = get(i2);
        }
        return i + size;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return n1.d(this, obj);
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
        return n1.e(this, obj);
    }

    @Override // com.google.common.collect.s0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public d3<E> iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return n1.g(this, obj);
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
    public e3<E> listIterator() {
        return listIterator(0);
    }

    @Override // com.google.common.collect.s0
    Object writeReplace() {
        return new d(toArray());
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public e3<E> listIterator(int i) {
        com.google.common.base.s.v(i, size());
        return isEmpty() ? (e3<E>) b : new b(this, i);
    }
}
