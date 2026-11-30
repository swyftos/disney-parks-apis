package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public abstract class p0<E> extends h0<E> implements Set<E> {
    private static final long serialVersionUID = 912559;
    private transient j0<E> b;

    public static class a<E> extends h0.a<E> {
        Object[] d;
        private int e;

        public a() {
            super(4);
        }

        private void m(E e) {
            Objects.requireNonNull(this.d);
            int length = this.d.length - 1;
            int iHashCode = e.hashCode();
            int iB = f0.b(iHashCode);
            while (true) {
                int i = iB & length;
                Object[] objArr = this.d;
                Object obj = objArr[i];
                if (obj == null) {
                    objArr[i] = e;
                    this.e += iHashCode;
                    super.e(e);
                    return;
                } else if (obj.equals(e)) {
                    return;
                } else {
                    iB = i + 1;
                }
            }
        }

        @Override // com.google.common.collect.h0.b
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public a<E> a(E e) {
            com.google.common.base.p.s(e);
            if (this.d != null && p0.n(this.b) <= this.d.length) {
                m(e);
                return this;
            }
            this.d = null;
            super.e(e);
            return this;
        }

        public a<E> j(E... eArr) {
            if (this.d == null) {
                super.f(eArr);
                return this;
            }
            for (E e : eArr) {
                a(e);
            }
            return this;
        }

        public a<E> k(Iterable<? extends E> iterable) {
            com.google.common.base.p.s(iterable);
            if (this.d == null) {
                super.b(iterable);
                return this;
            }
            Iterator<? extends E> it = iterable.iterator();
            while (it.hasNext()) {
                a(it.next());
            }
            return this;
        }

        public a<E> l(Iterator<? extends E> it) {
            com.google.common.base.p.s(it);
            while (it.hasNext()) {
                a(it.next());
            }
            return this;
        }

        public p0<E> n() {
            p0<E> p0VarO;
            int i = this.b;
            if (i == 0) {
                return p0.w();
            }
            if (i == 1) {
                Object obj = this.a[0];
                Objects.requireNonNull(obj);
                return p0.x(obj);
            }
            if (this.d == null || p0.n(i) != this.d.length) {
                p0VarO = p0.o(this.b, this.a);
                this.b = p0VarO.size();
            } else {
                Object[] objArrCopyOf = p0.C(this.b, this.a.length) ? Arrays.copyOf(this.a, this.b) : this.a;
                int i2 = this.e;
                Object[] objArr = this.d;
                p0VarO = new p1<>(objArrCopyOf, i2, objArr, objArr.length - 1, this.b);
            }
            this.c = true;
            this.d = null;
            return p0VarO;
        }
    }

    private static class b implements Serializable {
        private static final long serialVersionUID = 0;
        final Object[] a;

        b(Object[] objArr) {
            this.a = objArr;
        }

        Object readResolve() {
            return p0.t(this.a);
        }
    }

    p0() {
    }

    public static <E> p0<E> A(E e, E e2, E e3) {
        return o(3, e, e2, e3);
    }

    public static <E> p0<E> B(E e, E e2, E e3, E e4, E e5) {
        return o(5, e, e2, e3, e4, e5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean C(int i, int i2) {
        return i < (i2 >> 1) + (i2 >> 2);
    }

    public static <E> a<E> m() {
        return new a<>();
    }

    static int n(int i) {
        int iMax = Math.max(i, 2);
        if (iMax >= 751619276) {
            com.google.common.base.p.e(iMax < 1073741824, "collection too large");
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> p0<E> o(int i, Object... objArr) {
        if (i == 0) {
            return w();
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return x(obj);
        }
        int iN = n(i);
        Object[] objArr2 = new Object[iN];
        int i2 = iN - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object objA = g1.a(objArr[i5], i5);
            int iHashCode = objA.hashCode();
            int iB = f0.b(iHashCode);
            while (true) {
                int i6 = iB & i2;
                Object obj2 = objArr2[i6];
                if (obj2 == null) {
                    objArr[i4] = objA;
                    objArr2[i6] = objA;
                    i3 += iHashCode;
                    i4++;
                    break;
                }
                if (obj2.equals(objA)) {
                    break;
                }
                iB++;
            }
        }
        Arrays.fill(objArr, i4, i, (Object) null);
        if (i4 == 1) {
            Object obj3 = objArr[0];
            Objects.requireNonNull(obj3);
            return new v1(obj3);
        }
        if (n(i4) < iN / 2) {
            return o(i4, objArr);
        }
        if (C(i4, objArr.length)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new p1(objArr, i3, objArr2, i2, i4);
    }

    public static <E> p0<E> p(Iterable<? extends E> iterable) {
        return iterable instanceof Collection ? q((Collection) iterable) : r(iterable.iterator());
    }

    public static <E> p0<E> q(Collection<? extends E> collection) {
        if ((collection instanceof p0) && !(collection instanceof SortedSet)) {
            p0<E> p0Var = (p0) collection;
            if (!p0Var.g()) {
                return p0Var;
            }
        }
        Object[] array = collection.toArray();
        return o(array.length, array);
    }

    public static <E> p0<E> r(Iterator<? extends E> it) {
        if (!it.hasNext()) {
            return w();
        }
        E next = it.next();
        return !it.hasNext() ? x(next) : new a().a(next).l(it).n();
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E> p0<E> t(E[] eArr) {
        int length = eArr.length;
        if (length != 0) {
            return length != 1 ? o(eArr.length, (Object[]) eArr.clone()) : x(eArr[0]);
        }
        return w();
    }

    public static <E> p0<E> w() {
        return p1.i;
    }

    public static <E> p0<E> x(E e) {
        return new v1(e);
    }

    public static <E> p0<E> z(E e, E e2) {
        return o(2, e, e2);
    }

    @Override // com.google.common.collect.h0
    public j0<E> a() {
        j0<E> j0Var = this.b;
        if (j0Var != null) {
            return j0Var;
        }
        j0<E> j0VarU = u();
        this.b = j0VarU;
        return j0VarU;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof p0) && v() && ((p0) obj).v() && hashCode() != obj.hashCode()) {
            return false;
        }
        return u1.a(this, obj);
    }

    @Override // com.google.common.collect.h0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: h */
    public abstract b2<E> iterator();

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return u1.d(this);
    }

    j0<E> u() {
        return j0.i(toArray());
    }

    boolean v() {
        return false;
    }

    @Override // com.google.common.collect.h0
    Object writeReplace() {
        return new b(toArray());
    }
}
