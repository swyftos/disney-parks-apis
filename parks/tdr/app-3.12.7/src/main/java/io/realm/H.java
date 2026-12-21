package io.realm;

import io.realm.internal.OsResults;
import io.realm.internal.UncheckedRow;
import io.realm.internal.core.NativeRealmAny;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: compiled from: OrderedRealmCollectionImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
abstract class H<E> extends AbstractList<E> implements OrderedRealmCollection<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC3452a f34531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Class<E> f34532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final String f34533c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final OsResults f34534d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final b<E> f34535e;

    /* JADX INFO: compiled from: OrderedRealmCollectionImpl.java */
    static class a extends e<Byte> {
        a(AbstractC3452a abstractC3452a, OsResults osResults, Class<Byte> cls, String str) {
            super(abstractC3452a, osResults, cls, str);
        }

        @Override // io.realm.H.e, io.realm.H.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Byte a(int i10) {
            return Byte.valueOf(((Long) this.f34537b.j(i10)).byteValue());
        }

        @Override // io.realm.H.e, io.realm.H.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Byte b(int i10, OsResults osResults) {
            Long l10 = (Long) osResults.j(i10);
            if (l10 == null) {
                return null;
            }
            return Byte.valueOf(l10.byteValue());
        }
    }

    /* JADX INFO: compiled from: OrderedRealmCollectionImpl.java */
    static abstract class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final AbstractC3452a f34536a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final OsResults f34537b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected final Class<T> f34538c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected final String f34539d;

        b(AbstractC3452a abstractC3452a, OsResults osResults, Class<T> cls, String str) {
            this.f34536a = abstractC3452a;
            this.f34537b = osResults;
            this.f34538c = cls;
            this.f34539d = str;
        }

        public abstract T a(int i10);

        public abstract T b(int i10, OsResults osResults);
    }

    /* JADX INFO: compiled from: OrderedRealmCollectionImpl.java */
    static class c extends e<Integer> {
        c(AbstractC3452a abstractC3452a, OsResults osResults, Class<Integer> cls, String str) {
            super(abstractC3452a, osResults, cls, str);
        }

        @Override // io.realm.H.e, io.realm.H.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Integer a(int i10) {
            return Integer.valueOf(((Long) this.f34537b.j(i10)).intValue());
        }

        @Override // io.realm.H.e, io.realm.H.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Integer b(int i10, OsResults osResults) {
            Long l10 = (Long) osResults.j(i10);
            if (l10 == null) {
                return null;
            }
            return Integer.valueOf(l10.intValue());
        }
    }

    /* JADX INFO: compiled from: OrderedRealmCollectionImpl.java */
    static class d<T> extends b<T> {
        d(AbstractC3452a abstractC3452a, OsResults osResults, Class<T> cls, String str) {
            super(abstractC3452a, osResults, cls, str);
        }

        @Override // io.realm.H.b
        public T a(int i10) {
            return (T) this.f34536a.T(this.f34538c, this.f34539d, this.f34537b.i(i10));
        }

        @Override // io.realm.H.b
        public T b(int i10, OsResults osResults) {
            return c(osResults.i(i10));
        }

        public T c(UncheckedRow uncheckedRow) {
            return (T) this.f34536a.T(this.f34538c, this.f34539d, uncheckedRow);
        }
    }

    /* JADX INFO: compiled from: OrderedRealmCollectionImpl.java */
    static class e<T> extends b<T> {
        e(AbstractC3452a abstractC3452a, OsResults osResults, Class<T> cls, String str) {
            super(abstractC3452a, osResults, cls, str);
        }

        @Override // io.realm.H.b
        public T a(int i10) {
            return (T) this.f34537b.j(i10);
        }

        @Override // io.realm.H.b
        public T b(int i10, OsResults osResults) {
            return (T) osResults.j(i10);
        }
    }

    /* JADX INFO: compiled from: OrderedRealmCollectionImpl.java */
    static class f extends e<N> {
        f(AbstractC3452a abstractC3452a, OsResults osResults, Class<N> cls, String str) {
            super(abstractC3452a, osResults, cls, str);
        }

        @Override // io.realm.H.e, io.realm.H.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public N a(int i10) {
            return new N(Q.b(this.f34536a, (NativeRealmAny) this.f34537b.j(i10)));
        }

        @Override // io.realm.H.e, io.realm.H.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public N b(int i10, OsResults osResults) {
            return new N(Q.b(this.f34536a, (NativeRealmAny) osResults.j(i10)));
        }
    }

    /* JADX INFO: compiled from: OrderedRealmCollectionImpl.java */
    private class g extends OsResults.a<E> {
        g() {
            super(H.this.f34534d);
        }

        @Override // io.realm.internal.OsResults.a
        protected E d(int i10, OsResults osResults) {
            return H.this.f34535e.b(i10, osResults);
        }
    }

    /* JADX INFO: compiled from: OrderedRealmCollectionImpl.java */
    private class h extends OsResults.b<E> {
        h(int i10) {
            super(H.this.f34534d, i10);
        }

        @Override // io.realm.internal.OsResults.a
        protected E d(int i10, OsResults osResults) {
            return H.this.f34535e.b(i10, osResults);
        }
    }

    /* JADX INFO: compiled from: OrderedRealmCollectionImpl.java */
    static class i extends e<Short> {
        i(AbstractC3452a abstractC3452a, OsResults osResults, Class<Short> cls, String str) {
            super(abstractC3452a, osResults, cls, str);
        }

        @Override // io.realm.H.e, io.realm.H.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Short a(int i10) {
            return Short.valueOf(((Long) this.f34537b.j(i10)).shortValue());
        }

        @Override // io.realm.H.e, io.realm.H.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Short b(int i10, OsResults osResults) {
            Long l10 = (Long) osResults.j(i10);
            if (l10 == null) {
                return null;
            }
            return Short.valueOf(l10.shortValue());
        }
    }

    H(AbstractC3452a abstractC3452a, OsResults osResults, Class<E> cls, b<E> bVar) {
        this(abstractC3452a, osResults, cls, null, bVar);
    }

    protected static <T> b<T> d(boolean z10, AbstractC3452a abstractC3452a, OsResults osResults, Class<T> cls, String str) {
        if (!z10) {
            return new d(abstractC3452a, osResults, cls, str);
        }
        if (cls == Integer.class) {
            return new c(abstractC3452a, osResults, Integer.class, str);
        }
        if (cls == Short.class) {
            return new i(abstractC3452a, osResults, Short.class, str);
        }
        if (cls == Byte.class) {
            return new a(abstractC3452a, osResults, Byte.class, str);
        }
        return cls == N.class ? new f(abstractC3452a, osResults, N.class, str) : new e(abstractC3452a, osResults, cls, str);
    }

    public boolean a() {
        this.f34531a.i();
        if (size() <= 0) {
            return false;
        }
        this.f34534d.d();
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    @Deprecated
    public boolean add(E e10) {
        throw new UnsupportedOperationException("This method is not supported by 'RealmResults' or 'OrderedRealmCollectionSnapshot'.");
    }

    @Override // java.util.AbstractList, java.util.List
    @Deprecated
    public boolean addAll(int i10, Collection<? extends E> collection) {
        throw new UnsupportedOperationException("This method is not supported by 'RealmResults' or 'OrderedRealmCollectionSnapshot'.");
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    @Deprecated
    public void clear() {
        throw new UnsupportedOperationException("This method is not supported by 'RealmResults' or 'OrderedRealmCollectionSnapshot'.");
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        if (!L() || ((obj instanceof io.realm.internal.o) && ((io.realm.internal.o) obj).Kd().f() == io.realm.internal.f.INSTANCE)) {
            return false;
        }
        for (E e10 : this) {
            if ((e10 instanceof byte[]) && (obj instanceof byte[])) {
                if (Arrays.equals((byte[]) e10, (byte[]) obj)) {
                    return true;
                }
            } else {
                if (e10 != null && e10.equals(obj)) {
                    return true;
                }
                if (e10 == null && obj == null) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i10) {
        this.f34531a.i();
        return this.f34535e.a(i10);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<E> iterator() {
        return new g();
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<E> listIterator() {
        return new h(0);
    }

    @Override // java.util.AbstractList, java.util.List
    @Deprecated
    public E remove(int i10) {
        throw new UnsupportedOperationException("This method is not supported by 'RealmResults' or 'OrderedRealmCollectionSnapshot'.");
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @Deprecated
    public boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException("This method is not supported by 'RealmResults' or 'OrderedRealmCollectionSnapshot'.");
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @Deprecated
    public boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException("This method is not supported by 'RealmResults' or 'OrderedRealmCollectionSnapshot'.");
    }

    @Override // java.util.AbstractList, java.util.List
    @Deprecated
    public E set(int i10, E e10) {
        throw new UnsupportedOperationException("This method is not supported by 'RealmResults' or 'OrderedRealmCollectionSnapshot'.");
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        if (!L()) {
            return 0;
        }
        long jQ = this.f34534d.q();
        if (jQ > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) jQ;
    }

    H(AbstractC3452a abstractC3452a, OsResults osResults, String str, b<E> bVar) {
        this(abstractC3452a, osResults, null, str, bVar);
    }

    @Override // java.util.AbstractList, java.util.List
    @Deprecated
    public void add(int i10, E e10) {
        throw new UnsupportedOperationException("This method is not supported by 'RealmResults' or 'OrderedRealmCollectionSnapshot'.");
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @Deprecated
    public boolean addAll(Collection<? extends E> collection) {
        throw new UnsupportedOperationException("This method is not supported by 'RealmResults' or 'OrderedRealmCollectionSnapshot'.");
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<E> listIterator(int i10) {
        return new h(i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @Deprecated
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("This method is not supported by 'RealmResults' or 'OrderedRealmCollectionSnapshot'.");
    }

    private H(AbstractC3452a abstractC3452a, OsResults osResults, Class<E> cls, String str, b<E> bVar) {
        this.f34531a = abstractC3452a;
        this.f34534d = osResults;
        this.f34532b = cls;
        this.f34533c = str;
        this.f34535e = bVar;
    }
}
