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

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public abstract class e1<E> extends s0<E> implements Set<E> {
    private static final long serialVersionUID = 912559;
    private transient v0<E> b;

    public static class a<E> extends s0.a<E> {
        Object[] d;
        private int e;

        public a() {
            super(4);
        }

        private void m(E e) {
            Objects.requireNonNull(this.d);
            int length = this.d.length - 1;
            int iHashCode = e.hashCode();
            int iC = q0.c(iHashCode);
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

        @Override // com.google.common.collect.s0.b
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public a<E> a(E e) {
            com.google.common.base.s.s(e);
            if (this.d != null && e1.p(this.b) <= this.d.length) {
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

        public e1<E> n() {
            e1<E> e1VarQ;
            int i = this.b;
            if (i == 0) {
                return e1.z();
            }
            if (i == 1) {
                Object obj = this.a[0];
                Objects.requireNonNull(obj);
                return e1.A(obj);
            }
            if (this.d == null || e1.p(i) != this.d.length) {
                e1VarQ = e1.q(this.b, this.a);
                this.b = e1VarQ.size();
            } else {
                Object[] objArrCopyOf = e1.F(this.b, this.a.length) ? Arrays.copyOf(this.a, this.b) : this.a;
                int i2 = this.e;
                Object[] objArr = this.d;
                e1VarQ = new m2<>(objArrCopyOf, i2, objArr, objArr.length - 1, this.b);
            }
            this.c = true;
            this.d = null;
            return e1VarQ;
        }

        a(int i, boolean z) {
            super(i);
            if (z) {
                this.d = new Object[e1.p(i)];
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
            return e1.v(this.a);
        }
    }

    e1() {
    }

    public static <E> e1<E> A(E e) {
        return new u2(e);
    }

    public static <E> e1<E> B(E e, E e2) {
        return q(2, e, e2);
    }

    public static <E> e1<E> C(E e, E e2, E e3) {
        return q(3, e, e2, e3);
    }

    public static <E> e1<E> D(E e, E e2, E e3, E e4, E e5) {
        return q(5, e, e2, e3, e4, e5);
    }

    @SafeVarargs
    public static <E> e1<E> E(E e, E e2, E e3, E e4, E e5, E e6, E... eArr) {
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
        return q(length, objArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean F(int i, int i2) {
        return i < (i2 >> 1) + (i2 >> 2);
    }

    public static <E> a<E> m() {
        return new a<>();
    }

    public static <E> a<E> o(int i) {
        r.b(i, "expectedSize");
        return new a<>(i, true);
    }

    static int p(int i) {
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
    public static <E> e1<E> q(int i, Object... objArr) {
        if (i == 0) {
            return z();
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return A(obj);
        }
        int iP = p(i);
        Object[] objArr2 = new Object[iP];
        int i2 = iP - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object objA = b2.a(objArr[i5], i5);
            int iHashCode = objA.hashCode();
            int iC = q0.c(iHashCode);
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
            return new u2(obj3);
        }
        if (p(i4) < iP / 2) {
            return q(i4, objArr);
        }
        if (F(i4, objArr.length)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new m2(objArr, i3, objArr2, i2, i4);
    }

    public static <E> e1<E> r(Iterable<? extends E> iterable) {
        return iterable instanceof Collection ? s((Collection) iterable) : t(iterable.iterator());
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E> e1<E> s(Collection<? extends E> collection) {
        if ((collection instanceof e1) && !(collection instanceof SortedSet)) {
            e1<E> e1Var = (e1) collection;
            if (!e1Var.i()) {
                return e1Var;
            }
        }
        Object[] array = collection.toArray();
        return q(array.length, array);
    }

    public static <E> e1<E> t(Iterator<? extends E> it) {
        if (!it.hasNext()) {
            return z();
        }
        E next = it.next();
        return !it.hasNext() ? A(next) : new a().a(next).l(it).n();
    }

    public static <E> e1<E> v(E[] eArr) {
        int length = eArr.length;
        if (length != 0) {
            return length != 1 ? q(eArr.length, (Object[]) eArr.clone()) : A(eArr[0]);
        }
        return z();
    }

    public static <E> e1<E> z() {
        return m2.i;
    }

    @Override // com.google.common.collect.s0
    public v0<E> a() {
        v0<E> v0Var = this.b;
        if (v0Var != null) {
            return v0Var;
        }
        v0<E> v0VarX = x();
        this.b = v0VarX;
        return v0VarX;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof e1) && y() && ((e1) obj).y() && hashCode() != obj.hashCode()) {
            return false;
        }
        return t2.a(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return t2.d(this);
    }

    @Override // com.google.common.collect.s0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: j */
    public abstract d3<E> iterator();

    @Override // com.google.common.collect.s0
    Object writeReplace() {
        return new b(toArray());
    }

    v0<E> x() {
        return v0.k(toArray());
    }

    boolean y() {
        return false;
    }
}
