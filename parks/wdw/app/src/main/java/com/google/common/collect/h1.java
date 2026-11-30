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

/* JADX INFO: loaded from: classes34.dex */
public abstract class h1<E> extends v0<E> implements Set<E> {
    private static final long serialVersionUID = 912559;
    private transient y0<E> b;

    public static class a<E> extends v0.a<E> {
        Object[] d;
        private int e;

        public a() {
            super(4);
        }

        private void m(E e) {
            Objects.requireNonNull(this.d);
            int length = this.d.length - 1;
            int iHashCode = e.hashCode();
            int iC = t0.c(iHashCode);
            while (true) {
                int i = iC & length;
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
                    iC = i + 1;
                }
            }
        }

        @Override // com.google.common.collect.v0.b
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public a<E> a(E e) {
            com.google.common.base.s.s(e);
            if (this.d != null && h1.q(this.b) <= this.d.length) {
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
            com.google.common.base.s.s(iterable);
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
            com.google.common.base.s.s(it);
            while (it.hasNext()) {
                a(it.next());
            }
            return this;
        }

        public h1<E> n() {
            h1<E> h1VarR;
            int i = this.b;
            if (i == 0) {
                return h1.y();
            }
            if (i == 1) {
                Object obj = this.a[0];
                Objects.requireNonNull(obj);
                return h1.z(obj);
            }
            if (this.d == null || h1.q(i) != this.d.length) {
                h1VarR = h1.r(this.b, this.a);
                this.b = h1VarR.size();
            } else {
                Object[] objArrCopyOf = h1.E(this.b, this.a.length) ? Arrays.copyOf(this.a, this.b) : this.a;
                int i2 = this.e;
                Object[] objArr = this.d;
                h1VarR = new p2<>(objArrCopyOf, i2, objArr, objArr.length - 1, this.b);
            }
            this.c = true;
            this.d = null;
            return h1VarR;
        }

        a(int i, boolean z) {
            super(i);
            if (z) {
                this.d = new Object[h1.q(i)];
            }
        }
    }

    private static class b implements Serializable {
        private static final long serialVersionUID = 0;
        final Object[] a;

        b(Object[] objArr) {
            this.a = objArr;
        }

        Object readResolve() {
            return h1.v(this.a);
        }
    }

    h1() {
    }

    public static <E> h1<E> A(E e, E e2) {
        return r(2, e, e2);
    }

    public static <E> h1<E> B(E e, E e2, E e3) {
        return r(3, e, e2, e3);
    }

    public static <E> h1<E> C(E e, E e2, E e3, E e4, E e5) {
        return r(5, e, e2, e3, e4, e5);
    }

    @SafeVarargs
    public static <E> h1<E> D(E e, E e2, E e3, E e4, E e5, E e6, E... eArr) {
        com.google.common.base.s.e(eArr.length <= 2147483641, "the total number of elements must fit in an int");
        int length = eArr.length + 6;
        Object[] objArr = new Object[length];
        objArr[0] = e;
        objArr[1] = e2;
        objArr[2] = e3;
        objArr[3] = e4;
        objArr[4] = e5;
        objArr[5] = e6;
        System.arraycopy(eArr, 0, objArr, 6, eArr.length);
        return r(length, objArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean E(int i, int i2) {
        return i < (i2 >> 1) + (i2 >> 2);
    }

    public static <E> a<E> o() {
        return new a<>();
    }

    public static <E> a<E> p(int i) {
        t.b(i, "expectedSize");
        return new a<>(i, true);
    }

    static int q(int i) {
        int iMax = Math.max(i, 2);
        if (iMax >= 751619276) {
            com.google.common.base.s.e(iMax < 1073741824, "collection too large");
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> h1<E> r(int i, Object... objArr) {
        if (i == 0) {
            return y();
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return z(obj);
        }
        int iQ = q(i);
        Object[] objArr2 = new Object[iQ];
        int i2 = iQ - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object objA = e2.a(objArr[i5], i5);
            int iHashCode = objA.hashCode();
            int iC = t0.c(iHashCode);
            while (true) {
                int i6 = iC & i2;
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
                iC++;
            }
        }
        Arrays.fill(objArr, i4, i, (Object) null);
        if (i4 == 1) {
            Object obj3 = objArr[0];
            Objects.requireNonNull(obj3);
            return new x2(obj3);
        }
        if (q(i4) < iQ / 2) {
            return r(i4, objArr);
        }
        if (E(i4, objArr.length)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new p2(objArr, i3, objArr2, i2, i4);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E> h1<E> s(Iterable<? extends E> iterable) {
        return iterable instanceof Collection ? t((Collection) iterable) : u(iterable.iterator());
    }

    public static <E> h1<E> t(Collection<? extends E> collection) {
        if ((collection instanceof h1) && !(collection instanceof SortedSet)) {
            h1<E> h1Var = (h1) collection;
            if (!h1Var.i()) {
                return h1Var;
            }
        }
        Object[] array = collection.toArray();
        return r(array.length, array);
    }

    public static <E> h1<E> u(Iterator<? extends E> it) {
        if (!it.hasNext()) {
            return y();
        }
        E next = it.next();
        return !it.hasNext() ? z(next) : new a().a(next).l(it).n();
    }

    public static <E> h1<E> v(E[] eArr) {
        int length = eArr.length;
        if (length != 0) {
            return length != 1 ? r(eArr.length, (Object[]) eArr.clone()) : z(eArr[0]);
        }
        return y();
    }

    public static <E> h1<E> y() {
        return p2.i;
    }

    public static <E> h1<E> z(E e) {
        return new x2(e);
    }

    @Override // com.google.common.collect.v0
    public y0<E> a() {
        y0<E> y0Var = this.b;
        if (y0Var != null) {
            return y0Var;
        }
        y0<E> y0VarW = w();
        this.b = y0VarW;
        return y0VarW;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof h1) && x() && ((h1) obj).x() && hashCode() != obj.hashCode()) {
            return false;
        }
        return w2.a(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return w2.d(this);
    }

    @Override // com.google.common.collect.v0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public abstract i3<E> iterator();

    y0<E> w() {
        return y0.k(toArray());
    }

    @Override // com.google.common.collect.v0
    Object writeReplace() {
        return new b(toArray());
    }

    boolean x() {
        return false;
    }
}
