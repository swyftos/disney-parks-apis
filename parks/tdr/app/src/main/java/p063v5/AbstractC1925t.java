package p063v5;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import p059u5.m;

/* JADX INFO: renamed from: v5.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ImmutableList.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC1925t<E> extends r<E> implements List<E>, RandomAccess {
    private static final Z<Object> b = new b(N.e, 0);

    /* JADX INFO: renamed from: v5.t$a */
    /* JADX INFO: compiled from: ImmutableList.java */
    public static final class a<E> extends r.a<E> {
        public a() {
            this(4);
        }

        @Override // v5.r.b
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public a<E> a(E e) {
            super.d(e);
            return this;
        }

        public a<E> i(E... eArr) {
            super.e(eArr);
            return this;
        }

        public a<E> j(Iterable<? extends E> iterable) {
            super.b(iterable);
            return this;
        }

        public AbstractC1925t<E> k() {
            this.c = true;
            return AbstractC1925t.r(this.a, this.b);
        }

        a(int i) {
            super(i);
        }
    }

    /* JADX INFO: renamed from: v5.t$b */
    /* JADX INFO: compiled from: ImmutableList.java */
    static class b<E> extends AbstractC1907a<E> {
        private final AbstractC1925t<E> c;

        b(AbstractC1925t<E> abstractC1925t, int i) {
            super(abstractC1925t.size(), i);
            this.c = abstractC1925t;
        }

        @Override // p063v5.AbstractC1907a
        protected E a(int i) {
            return this.c.get(i);
        }
    }

    /* JADX INFO: renamed from: v5.t$c */
    /* JADX INFO: compiled from: ImmutableList.java */
    class c extends AbstractC1925t<E> {
        final transient int c;
        final transient int d;

        c(int i, int i2) {
            this.c = i;
            this.d = i2;
        }

        @Override // p063v5.AbstractC1925t, java.util.List
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public AbstractC1925t<E> subList(int i, int i2) {
            m.n(i, i2, this.d);
            AbstractC1925t abstractC1925t = AbstractC1925t.this;
            int i3 = this.c;
            return abstractC1925t.subList(i + i3, i2 + i3);
        }

        @Override // p063v5.r
        Object[] g() {
            return AbstractC1925t.this.g();
        }

        @Override // java.util.List
        public E get(int i) {
            m.h(i, this.d);
            return AbstractC1925t.this.get(i + this.c);
        }

        @Override // p063v5.r
        int h() {
            return AbstractC1925t.this.i() + this.c + this.d;
        }

        @Override // p063v5.r
        int i() {
            return AbstractC1925t.this.i() + this.c;
        }

        @Override // p063v5.AbstractC1925t, p063v5.r, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // p063v5.r
        boolean j() {
            return true;
        }

        @Override // p063v5.AbstractC1925t, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.d;
        }

        @Override // p063v5.AbstractC1925t, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
            return super.listIterator(i);
        }
    }

    AbstractC1925t() {
    }

    public static <E> AbstractC1925t<E> C(E e) {
        return u(e);
    }

    public static <E> AbstractC1925t<E> D(E e, E e2) {
        return u(e, e2);
    }

    public static <E> AbstractC1925t<E> E(E e, E e2, E e3) {
        return u(e, e2, e3);
    }

    public static <E> AbstractC1925t<E> G(E e, E e2, E e3, E e4, E e9) {
        return u(e, e2, e3, e4, e9);
    }

    @SafeVarargs
    public static <E> AbstractC1925t<E> J(E e, E e2, E e3, E e4, E e9, E e10, E e11, E e12, E e13, E e14, E e15, E e16, E... eArr) {
        m.e(eArr.length <= 2147483635, "the total number of elements must fit in an int");
        Object[] objArr = new Object[eArr.length + 12];
        objArr[0] = e;
        objArr[1] = e2;
        objArr[2] = e3;
        objArr[3] = e4;
        objArr[4] = e9;
        objArr[5] = e10;
        objArr[6] = e11;
        objArr[7] = e12;
        objArr[8] = e13;
        objArr[9] = e14;
        objArr[10] = e15;
        objArr[11] = e16;
        System.arraycopy(eArr, 0, objArr, 12, eArr.length);
        return u(objArr);
    }

    public static <E> AbstractC1925t<E> K(Comparator<? super E> comparator, Iterable<? extends E> iterable) {
        m.j(comparator);
        Object[] objArrJ = C1928w.j(iterable);
        K.b(objArrJ);
        Arrays.sort(objArrJ, comparator);
        return n(objArrJ);
    }

    static <E> AbstractC1925t<E> n(Object[] objArr) {
        return r(objArr, objArr.length);
    }

    static <E> AbstractC1925t<E> r(Object[] objArr, int i) {
        return i == 0 ? z() : new N(objArr, i);
    }

    public static <E> a<E> s() {
        return new a<>();
    }

    public static <E> a<E> t(int i) {
        C1914h.b(i, "expectedSize");
        return new a<>(i);
    }

    private static <E> AbstractC1925t<E> u(Object... objArr) {
        return n(K.b(objArr));
    }

    public static <E> AbstractC1925t<E> v(Collection<? extends E> collection) {
        if (!(collection instanceof r)) {
            return u(collection.toArray());
        }
        AbstractC1925t<E> abstractC1925tA = ((r) collection).a();
        return abstractC1925tA.j() ? n(abstractC1925tA.toArray()) : abstractC1925tA;
    }

    public static <E> AbstractC1925t<E> w(E[] eArr) {
        return eArr.length == 0 ? z() : u((Object[]) eArr.clone());
    }

    public static <E> AbstractC1925t<E> z() {
        return (AbstractC1925t<E>) N.e;
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: L */
    public AbstractC1925t<E> subList(int i, int i2) {
        m.n(i, i2, size());
        int i3 = i2 - i;
        if (i3 == size()) {
            return this;
        }
        return i3 == 0 ? z() : N(i, i2);
    }

    AbstractC1925t<E> N(int i, int i2) {
        return new c(i, i2 - i);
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

    @Override // p063v5.r, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // p063v5.r
    int d(Object[] objArr, int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = get(i2);
        }
        return i + size;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return C1931z.a(this, obj);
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
        return C1931z.b(this, obj);
    }

    @Override // p063v5.r, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: k */
    public Y<E> iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return C1931z.d(this, obj);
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
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public Z<E> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public Z<E> listIterator(int i) {
        m.l(i, size());
        return isEmpty() ? (Z<E>) b : new b(this, i);
    }

    @Override // p063v5.r
    @Deprecated
    public final AbstractC1925t<E> a() {
        return this;
    }
}
