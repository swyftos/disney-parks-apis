package p267u5;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import p254t5.m;

/* JADX INFO: renamed from: u5.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ImmutableList.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC5173t<E> extends r<E> implements List<E>, RandomAccess {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Z<Object> f55225b = new b(N.f55106e, 0);

    /* JADX INFO: renamed from: u5.t$a */
    /* JADX INFO: compiled from: ImmutableList.java */
    public static final class a<E> extends r.a<E> {
        public a() {
            this(4);
        }

        @Override // u5.r.b
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public a<E> a(E e10) {
            super.d(e10);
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

        public AbstractC5173t<E> k() {
            this.f55222c = true;
            return AbstractC5173t.r(this.f55220a, this.f55221b);
        }

        a(int i10) {
            super(i10);
        }
    }

    /* JADX INFO: renamed from: u5.t$b */
    /* JADX INFO: compiled from: ImmutableList.java */
    static class b<E> extends AbstractC5155a<E> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final AbstractC5173t<E> f55226c;

        b(AbstractC5173t<E> abstractC5173t, int i10) {
            super(abstractC5173t.size(), i10);
            this.f55226c = abstractC5173t;
        }

        @Override // p267u5.AbstractC5155a
        protected E a(int i10) {
            return this.f55226c.get(i10);
        }
    }

    /* JADX INFO: renamed from: u5.t$c */
    /* JADX INFO: compiled from: ImmutableList.java */
    class c extends AbstractC5173t<E> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final transient int f55227c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final transient int f55228d;

        c(int i10, int i11) {
            this.f55227c = i10;
            this.f55228d = i11;
        }

        @Override // p267u5.AbstractC5173t, java.util.List
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public AbstractC5173t<E> subList(int i10, int i11) {
            m.n(i10, i11, this.f55228d);
            AbstractC5173t abstractC5173t = AbstractC5173t.this;
            int i12 = this.f55227c;
            return abstractC5173t.subList(i10 + i12, i11 + i12);
        }

        @Override // p267u5.r
        Object[] g() {
            return AbstractC5173t.this.g();
        }

        @Override // java.util.List
        public E get(int i10) {
            m.h(i10, this.f55228d);
            return AbstractC5173t.this.get(i10 + this.f55227c);
        }

        @Override // p267u5.r
        int h() {
            return AbstractC5173t.this.i() + this.f55227c + this.f55228d;
        }

        @Override // p267u5.r
        int i() {
            return AbstractC5173t.this.i() + this.f55227c;
        }

        @Override // p267u5.AbstractC5173t, p267u5.r, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // p267u5.r
        boolean j() {
            return true;
        }

        @Override // p267u5.AbstractC5173t, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f55228d;
        }

        @Override // p267u5.AbstractC5173t, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i10) {
            return super.listIterator(i10);
        }
    }

    AbstractC5173t() {
    }

    public static <E> AbstractC5173t<E> B() {
        return (AbstractC5173t<E>) N.f55106e;
    }

    public static <E> AbstractC5173t<E> C(E e10) {
        return u(e10);
    }

    public static <E> AbstractC5173t<E> D(E e10, E e11) {
        return u(e10, e11);
    }

    public static <E> AbstractC5173t<E> H(E e10, E e11, E e12) {
        return u(e10, e11, e12);
    }

    public static <E> AbstractC5173t<E> I(E e10, E e11, E e12, E e13, E e14) {
        return u(e10, e11, e12, e13, e14);
    }

    @SafeVarargs
    public static <E> AbstractC5173t<E> J(E e10, E e11, E e12, E e13, E e14, E e15, E e16, E e17, E e18, E e19, E e20, E e21, E... eArr) {
        m.e(eArr.length <= 2147483635, "the total number of elements must fit in an int");
        Object[] objArr = new Object[eArr.length + 12];
        objArr[0] = e10;
        objArr[1] = e11;
        objArr[2] = e12;
        objArr[3] = e13;
        objArr[4] = e14;
        objArr[5] = e15;
        objArr[6] = e16;
        objArr[7] = e17;
        objArr[8] = e18;
        objArr[9] = e19;
        objArr[10] = e20;
        objArr[11] = e21;
        System.arraycopy(eArr, 0, objArr, 12, eArr.length);
        return u(objArr);
    }

    public static <E> AbstractC5173t<E> K(Comparator<? super E> comparator, Iterable<? extends E> iterable) {
        m.j(comparator);
        Object[] objArrJ = C5176w.j(iterable);
        K.b(objArrJ);
        Arrays.sort(objArrJ, comparator);
        return n(objArrJ);
    }

    static <E> AbstractC5173t<E> n(Object[] objArr) {
        return r(objArr, objArr.length);
    }

    static <E> AbstractC5173t<E> r(Object[] objArr, int i10) {
        return i10 == 0 ? B() : new N(objArr, i10);
    }

    public static <E> a<E> s() {
        return new a<>();
    }

    public static <E> a<E> t(int i10) {
        C5162h.b(i10, "expectedSize");
        return new a<>(i10);
    }

    private static <E> AbstractC5173t<E> u(Object... objArr) {
        return n(K.b(objArr));
    }

    public static <E> AbstractC5173t<E> v(Collection<? extends E> collection) {
        if (!(collection instanceof r)) {
            return u(collection.toArray());
        }
        AbstractC5173t<E> abstractC5173tA = ((r) collection).a();
        return abstractC5173tA.j() ? n(abstractC5173tA.toArray()) : abstractC5173tA;
    }

    public static <E> AbstractC5173t<E> w(E[] eArr) {
        return eArr.length == 0 ? B() : u((Object[]) eArr.clone());
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: M */
    public AbstractC5173t<E> subList(int i10, int i11) {
        m.n(i10, i11, size());
        int i12 = i11 - i10;
        if (i12 == size()) {
            return this;
        }
        return i12 == 0 ? B() : O(i10, i11);
    }

    AbstractC5173t<E> O(int i10, int i11) {
        return new c(i10, i11 - i10);
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int i10, E e10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int i10, Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // p267u5.r, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // p267u5.r
    int d(Object[] objArr, int i10) {
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            objArr[i10 + i11] = get(i11);
        }
        return i10 + size;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return C5179z.a(this, obj);
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int size = size();
        int i10 = 1;
        for (int i11 = 0; i11 < size; i11++) {
            i10 = ~(~((i10 * 31) + get(i11).hashCode()));
        }
        return i10;
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return C5179z.b(this, obj);
    }

    @Override // p267u5.r, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: k */
    public Y<E> iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return C5179z.d(this, obj);
    }

    @Override // java.util.List
    @Deprecated
    public final E remove(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final E set(int i10, E e10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public Z<E> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public Z<E> listIterator(int i10) {
        m.l(i10, size());
        return isEmpty() ? (Z<E>) f55225b : new b(this, i10);
    }

    @Override // p267u5.r
    @Deprecated
    public final AbstractC5173t<E> a() {
        return this;
    }
}
