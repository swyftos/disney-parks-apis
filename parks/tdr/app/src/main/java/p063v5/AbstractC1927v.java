package p063v5;

import com.google.j2objc.annotations.RetainedWith;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import p059u5.m;

/* JADX INFO: renamed from: v5.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ImmutableSet.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC1927v<E> extends r<E> implements Set<E> {

    @RetainedWith
    private transient AbstractC1925t<E> b;

    /* JADX INFO: renamed from: v5.v$a */
    /* JADX INFO: compiled from: ImmutableSet.java */
    public static class a<E> extends r.a<E> {
        Object[] d;
        private int e;

        public a() {
            super(4);
        }

        private void k(E e) {
            Objects.requireNonNull(this.d);
            int length = this.d.length - 1;
            int iHashCode = e.hashCode();
            int iB = C1923q.b(iHashCode);
            while (true) {
                int i = iB & length;
                Object[] objArr = this.d;
                Object obj = objArr[i];
                if (obj == null) {
                    objArr[i] = e;
                    this.e += iHashCode;
                    super.d(e);
                    return;
                } else if (obj.equals(e)) {
                    return;
                } else {
                    iB = i + 1;
                }
            }
        }

        @Override // v5.r.b
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public a<E> a(E e) {
            m.j(e);
            if (this.d != null && AbstractC1927v.s(this.b) <= this.d.length) {
                k(e);
                return this;
            }
            this.d = null;
            super.d(e);
            return this;
        }

        public a<E> i(E... eArr) {
            if (this.d == null) {
                super.e(eArr);
                return this;
            }
            for (E e : eArr) {
                a(e);
            }
            return this;
        }

        public a<E> j(Iterable<? extends E> iterable) {
            m.j(iterable);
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

        public AbstractC1927v<E> l() {
            AbstractC1927v<E> abstractC1927vT;
            int i = this.b;
            if (i == 0) {
                return AbstractC1927v.y();
            }
            if (i == 1) {
                Object obj = this.a[0];
                Objects.requireNonNull(obj);
                return AbstractC1927v.z(obj);
            }
            if (this.d == null || AbstractC1927v.s(i) != this.d.length) {
                abstractC1927vT = AbstractC1927v.t(this.b, this.a);
                this.b = abstractC1927vT.size();
            } else {
                Object[] objArrCopyOf = AbstractC1927v.G(this.b, this.a.length) ? Arrays.copyOf(this.a, this.b) : this.a;
                int i2 = this.e;
                Object[] objArr = this.d;
                abstractC1927vT = new P<>(objArrCopyOf, i2, objArr, objArr.length - 1, this.b);
            }
            this.c = true;
            this.d = null;
            return abstractC1927vT;
        }
    }

    AbstractC1927v() {
    }

    public static <E> AbstractC1927v<E> C(E e, E e2) {
        return t(2, e, e2);
    }

    public static <E> AbstractC1927v<E> D(E e, E e2, E e3) {
        return t(3, e, e2, e3);
    }

    public static <E> AbstractC1927v<E> E(E e, E e2, E e3, E e4, E e9) {
        return t(5, e, e2, e3, e4, e9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean G(int i, int i2) {
        return i < (i2 >> 1) + (i2 >> 2);
    }

    static int s(int i) {
        int iMax = Math.max(i, 2);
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
    public static <E> AbstractC1927v<E> t(int i, Object... objArr) {
        if (i == 0) {
            return y();
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return z(obj);
        }
        int iS = s(i);
        Object[] objArr2 = new Object[iS];
        int i2 = iS - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i9 = 0; i9 < i; i9++) {
            Object objA = K.a(objArr[i9], i9);
            int iHashCode = objA.hashCode();
            int iB = C1923q.b(iHashCode);
            while (true) {
                int i10 = iB & i2;
                Object obj2 = objArr2[i10];
                if (obj2 == null) {
                    objArr[i4] = objA;
                    objArr2[i10] = objA;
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
            return new V(obj3);
        }
        if (s(i4) < iS / 2) {
            return t(i4, objArr);
        }
        if (G(i4, objArr.length)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new P(objArr, i3, objArr2, i2, i4);
    }

    public static <E> AbstractC1927v<E> u(Collection<? extends E> collection) {
        if ((collection instanceof AbstractC1927v) && !(collection instanceof SortedSet)) {
            AbstractC1927v<E> abstractC1927v = (AbstractC1927v) collection;
            if (!abstractC1927v.j()) {
                return abstractC1927v;
            }
        }
        Object[] array = collection.toArray();
        return t(array.length, array);
    }

    public static <E> AbstractC1927v<E> v(E[] eArr) {
        int length = eArr.length;
        if (length != 0) {
            return length != 1 ? t(eArr.length, (Object[]) eArr.clone()) : z(eArr[0]);
        }
        return y();
    }

    public static <E> AbstractC1927v<E> y() {
        return P.i;
    }

    public static <E> AbstractC1927v<E> z(E e) {
        return new V(e);
    }

    @Override // p063v5.r
    public AbstractC1925t<E> a() {
        AbstractC1925t<E> abstractC1925t = this.b;
        if (abstractC1925t != null) {
            return abstractC1925t;
        }
        AbstractC1925t<E> abstractC1925tW = w();
        this.b = abstractC1925tW;
        return abstractC1925tW;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof AbstractC1927v) && x() && ((AbstractC1927v) obj).x() && hashCode() != obj.hashCode()) {
            return false;
        }
        return U.a(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return U.d(this);
    }

    @Override // p063v5.r, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: k */
    public abstract Y<E> iterator();

    AbstractC1925t<E> w() {
        return AbstractC1925t.n(toArray());
    }

    boolean x() {
        return false;
    }
}
