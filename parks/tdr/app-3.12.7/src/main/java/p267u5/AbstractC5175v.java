package p267u5;

import com.google.j2objc.annotations.RetainedWith;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import p254t5.m;

/* JADX INFO: renamed from: u5.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ImmutableSet.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC5175v<E> extends r<E> implements Set<E> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @RetainedWith
    private transient AbstractC5173t<E> f55242b;

    /* JADX INFO: renamed from: u5.v$a */
    /* JADX INFO: compiled from: ImmutableSet.java */
    public static class a<E> extends r.a<E> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object[] f55243d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f55244e;

        public a() {
            super(4);
        }

        private void k(E e10) {
            Objects.requireNonNull(this.f55243d);
            int length = this.f55243d.length - 1;
            int iHashCode = e10.hashCode();
            int iB = C5171q.b(iHashCode);
            while (true) {
                int i10 = iB & length;
                Object[] objArr = this.f55243d;
                Object obj = objArr[i10];
                if (obj == null) {
                    objArr[i10] = e10;
                    this.f55244e += iHashCode;
                    super.d(e10);
                    return;
                } else if (obj.equals(e10)) {
                    return;
                } else {
                    iB = i10 + 1;
                }
            }
        }

        @Override // u5.r.b
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public a<E> a(E e10) {
            m.j(e10);
            if (this.f55243d != null && AbstractC5175v.s(this.f55221b) <= this.f55243d.length) {
                k(e10);
                return this;
            }
            this.f55243d = null;
            super.d(e10);
            return this;
        }

        public a<E> i(E... eArr) {
            if (this.f55243d == null) {
                super.e(eArr);
                return this;
            }
            for (E e10 : eArr) {
                a(e10);
            }
            return this;
        }

        public a<E> j(Iterable<? extends E> iterable) {
            m.j(iterable);
            if (this.f55243d == null) {
                super.b(iterable);
                return this;
            }
            Iterator<? extends E> it = iterable.iterator();
            while (it.hasNext()) {
                a(it.next());
            }
            return this;
        }

        public AbstractC5175v<E> l() {
            AbstractC5175v<E> abstractC5175vT;
            int i10 = this.f55221b;
            if (i10 == 0) {
                return AbstractC5175v.y();
            }
            if (i10 == 1) {
                Object obj = this.f55220a[0];
                Objects.requireNonNull(obj);
                return AbstractC5175v.B(obj);
            }
            if (this.f55243d == null || AbstractC5175v.s(i10) != this.f55243d.length) {
                abstractC5175vT = AbstractC5175v.t(this.f55221b, this.f55220a);
                this.f55221b = abstractC5175vT.size();
            } else {
                Object[] objArrCopyOf = AbstractC5175v.I(this.f55221b, this.f55220a.length) ? Arrays.copyOf(this.f55220a, this.f55221b) : this.f55220a;
                int i11 = this.f55244e;
                Object[] objArr = this.f55243d;
                abstractC5175vT = new P<>(objArrCopyOf, i11, objArr, objArr.length - 1, this.f55221b);
            }
            this.f55222c = true;
            this.f55243d = null;
            return abstractC5175vT;
        }
    }

    AbstractC5175v() {
    }

    public static <E> AbstractC5175v<E> B(E e10) {
        return new V(e10);
    }

    public static <E> AbstractC5175v<E> C(E e10, E e11) {
        return t(2, e10, e11);
    }

    public static <E> AbstractC5175v<E> D(E e10, E e11, E e12) {
        return t(3, e10, e11, e12);
    }

    public static <E> AbstractC5175v<E> H(E e10, E e11, E e12, E e13, E e14) {
        return t(5, e10, e11, e12, e13, e14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean I(int i10, int i11) {
        return i10 < (i11 >> 1) + (i11 >> 2);
    }

    static int s(int i10) {
        int iMax = Math.max(i10, 2);
        if (iMax >= 751619276) {
            m.e(iMax < 1073741824, "collection too large");
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> AbstractC5175v<E> t(int i10, Object... objArr) {
        if (i10 == 0) {
            return y();
        }
        if (i10 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return B(obj);
        }
        int iS = s(i10);
        Object[] objArr2 = new Object[iS];
        int i11 = iS - 1;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < i10; i14++) {
            Object objA = K.a(objArr[i14], i14);
            int iHashCode = objA.hashCode();
            int iB = C5171q.b(iHashCode);
            while (true) {
                int i15 = iB & i11;
                Object obj2 = objArr2[i15];
                if (obj2 == null) {
                    objArr[i13] = objA;
                    objArr2[i15] = objA;
                    i12 += iHashCode;
                    i13++;
                    break;
                }
                if (obj2.equals(objA)) {
                    break;
                }
                iB++;
            }
        }
        Arrays.fill(objArr, i13, i10, (Object) null);
        if (i13 == 1) {
            Object obj3 = objArr[0];
            Objects.requireNonNull(obj3);
            return new V(obj3);
        }
        if (s(i13) < iS / 2) {
            return t(i13, objArr);
        }
        if (I(i13, objArr.length)) {
            objArr = Arrays.copyOf(objArr, i13);
        }
        return new P(objArr, i12, objArr2, i11, i13);
    }

    public static <E> AbstractC5175v<E> u(Collection<? extends E> collection) {
        if ((collection instanceof AbstractC5175v) && !(collection instanceof SortedSet)) {
            AbstractC5175v<E> abstractC5175v = (AbstractC5175v) collection;
            if (!abstractC5175v.j()) {
                return abstractC5175v;
            }
        }
        Object[] array = collection.toArray();
        return t(array.length, array);
    }

    public static <E> AbstractC5175v<E> v(E[] eArr) {
        int length = eArr.length;
        if (length != 0) {
            return length != 1 ? t(eArr.length, (Object[]) eArr.clone()) : B(eArr[0]);
        }
        return y();
    }

    public static <E> AbstractC5175v<E> y() {
        return P.f55124i;
    }

    @Override // p267u5.r
    public AbstractC5173t<E> a() {
        AbstractC5173t<E> abstractC5173t = this.f55242b;
        if (abstractC5173t != null) {
            return abstractC5173t;
        }
        AbstractC5173t<E> abstractC5173tW = w();
        this.f55242b = abstractC5173tW;
        return abstractC5173tW;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof AbstractC5175v) && x() && ((AbstractC5175v) obj).x() && hashCode() != obj.hashCode()) {
            return false;
        }
        return U.a(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return U.d(this);
    }

    @Override // p267u5.r, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public abstract Y<E> iterator();

    AbstractC5173t<E> w() {
        return AbstractC5173t.n(toArray());
    }

    boolean x() {
        return false;
    }
}
