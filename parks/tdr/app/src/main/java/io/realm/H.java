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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
abstract class H<E> extends AbstractList<E> implements OrderedRealmCollection<E> {
    public final AbstractC1477a a;
    final Class<E> b;
    final String c;
    final OsResults d;
    final b<E> e;

    /* JADX INFO: compiled from: OrderedRealmCollectionImpl.java */
    static class a extends e<Byte> {
        a(AbstractC1477a abstractC1477a, OsResults osResults, Class<Byte> cls, String str) {
            super(abstractC1477a, osResults, cls, str);
        }

        @Override // io.realm.H.e, io.realm.H.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Byte a(int i) {
            return Byte.valueOf(((Long) this.b.j(i)).byteValue());
        }

        @Override // io.realm.H.e, io.realm.H.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Byte b(int i, OsResults osResults) {
            Long l = (Long) osResults.j(i);
            if (l == null) {
                return null;
            }
            return Byte.valueOf(l.byteValue());
        }
    }

    /* JADX INFO: compiled from: OrderedRealmCollectionImpl.java */
    static abstract class b<T> {
        protected final AbstractC1477a a;
        protected final OsResults b;
        protected final Class<T> c;
        protected final String d;

        b(AbstractC1477a abstractC1477a, OsResults osResults, Class<T> cls, String str) {
            this.a = abstractC1477a;
            this.b = osResults;
            this.c = cls;
            this.d = str;
        }

        public abstract T a(int i);

        public abstract T b(int i, OsResults osResults);
    }

    /* JADX INFO: compiled from: OrderedRealmCollectionImpl.java */
    static class c extends e<Integer> {
        c(AbstractC1477a abstractC1477a, OsResults osResults, Class<Integer> cls, String str) {
            super(abstractC1477a, osResults, cls, str);
        }

        @Override // io.realm.H.e, io.realm.H.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Integer a(int i) {
            return Integer.valueOf(((Long) this.b.j(i)).intValue());
        }

        @Override // io.realm.H.e, io.realm.H.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Integer b(int i, OsResults osResults) {
            Long l = (Long) osResults.j(i);
            if (l == null) {
                return null;
            }
            return Integer.valueOf(l.intValue());
        }
    }

    /* JADX INFO: compiled from: OrderedRealmCollectionImpl.java */
    static class d<T> extends b<T> {
        d(AbstractC1477a abstractC1477a, OsResults osResults, Class<T> cls, String str) {
            super(abstractC1477a, osResults, cls, str);
        }

        @Override // io.realm.H.b
        public T a(int i) {
            return (T) this.a.T(this.c, this.d, this.b.i(i));
        }

        @Override // io.realm.H.b
        public T b(int i, OsResults osResults) {
            return c(osResults.i(i));
        }

        public T c(UncheckedRow uncheckedRow) {
            return (T) this.a.T(this.c, this.d, uncheckedRow);
        }
    }

    /* JADX INFO: compiled from: OrderedRealmCollectionImpl.java */
    static class e<T> extends b<T> {
        e(AbstractC1477a abstractC1477a, OsResults osResults, Class<T> cls, String str) {
            super(abstractC1477a, osResults, cls, str);
        }

        @Override // io.realm.H.b
        public T a(int i) {
            return (T) this.b.j(i);
        }

        @Override // io.realm.H.b
        public T b(int i, OsResults osResults) {
            return (T) osResults.j(i);
        }
    }

    /* JADX INFO: compiled from: OrderedRealmCollectionImpl.java */
    static class f extends e<N> {
        f(AbstractC1477a abstractC1477a, OsResults osResults, Class<N> cls, String str) {
            super(abstractC1477a, osResults, cls, str);
        }

        @Override // io.realm.H.e, io.realm.H.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public N a(int i) {
            return new N(Q.b(this.a, (NativeRealmAny) this.b.j(i)));
        }

        @Override // io.realm.H.e, io.realm.H.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public N b(int i, OsResults osResults) {
            return new N(Q.b(this.a, (NativeRealmAny) osResults.j(i)));
        }
    }

    /* JADX INFO: compiled from: OrderedRealmCollectionImpl.java */
    private class g extends OsResults.a<E> {
        g() {
            super(H.this.d);
        }

        @Override // io.realm.internal.OsResults.a
        protected E d(int i, OsResults osResults) {
            return H.this.e.b(i, osResults);
        }
    }

    /* JADX INFO: compiled from: OrderedRealmCollectionImpl.java */
    private class h extends OsResults.b<E> {
        h(int i) {
            super(H.this.d, i);
        }

        @Override // io.realm.internal.OsResults.a
        protected E d(int i, OsResults osResults) {
            return H.this.e.b(i, osResults);
        }
    }

    /* JADX INFO: compiled from: OrderedRealmCollectionImpl.java */
    static class i extends e<Short> {
        i(AbstractC1477a abstractC1477a, OsResults osResults, Class<Short> cls, String str) {
            super(abstractC1477a, osResults, cls, str);
        }

        @Override // io.realm.H.e, io.realm.H.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Short a(int i) {
            return Short.valueOf(((Long) this.b.j(i)).shortValue());
        }

        @Override // io.realm.H.e, io.realm.H.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Short b(int i, OsResults osResults) {
            Long l = (Long) osResults.j(i);
            if (l == null) {
                return null;
            }
            return Short.valueOf(l.shortValue());
        }
    }

    H(AbstractC1477a abstractC1477a, OsResults osResults, Class<E> cls, b<E> bVar) {
        this(abstractC1477a, osResults, cls, null, bVar);
    }

    protected static <T> b<T> d(boolean z, AbstractC1477a abstractC1477a, OsResults osResults, Class<T> cls, String str) {
        if (!z) {
            return new d(abstractC1477a, osResults, cls, str);
        }
        if (cls == Integer.class) {
            return new c(abstractC1477a, osResults, Integer.class, str);
        }
        if (cls == Short.class) {
            return new i(abstractC1477a, osResults, Short.class, str);
        }
        if (cls == Byte.class) {
            return new a(abstractC1477a, osResults, Byte.class, str);
        }
        return cls == N.class ? new f(abstractC1477a, osResults, N.class, str) : new e(abstractC1477a, osResults, cls, str);
    }

    public boolean a() {
        this.a.i();
        if (size() <= 0) {
            return false;
        }
        this.d.d();
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    @Deprecated
    public boolean add(E e2) {
        throw new UnsupportedOperationException("This method is not supported by 'RealmResults' or 'OrderedRealmCollectionSnapshot'.");
    }

    @Override // java.util.AbstractList, java.util.List
    @Deprecated
    public boolean addAll(int i2, Collection<? extends E> collection) {
        throw new UnsupportedOperationException("This method is not supported by 'RealmResults' or 'OrderedRealmCollectionSnapshot'.");
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    @Deprecated
    public void clear() {
        throw new UnsupportedOperationException("This method is not supported by 'RealmResults' or 'OrderedRealmCollectionSnapshot'.");
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        if (!M() || ((obj instanceof io.realm.internal.o) && ((io.realm.internal.o) obj).wd().f() == io.realm.internal.f.INSTANCE)) {
            return false;
        }
        for (E e2 : this) {
            if ((e2 instanceof byte[]) && (obj instanceof byte[])) {
                if (Arrays.equals((byte[]) e2, (byte[]) obj)) {
                    return true;
                }
            } else {
                if (e2 != null && e2.equals(obj)) {
                    return true;
                }
                if (e2 == null && obj == null) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i2) {
        this.a.i();
        return this.e.a(i2);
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
    public E remove(int i2) {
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
    public E set(int i2, E e2) {
        throw new UnsupportedOperationException("This method is not supported by 'RealmResults' or 'OrderedRealmCollectionSnapshot'.");
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        if (!M()) {
            return 0;
        }
        long jQ = this.d.q();
        if (jQ > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) jQ;
    }

    H(AbstractC1477a abstractC1477a, OsResults osResults, String str, b<E> bVar) {
        this(abstractC1477a, osResults, null, str, bVar);
    }

    @Override // java.util.AbstractList, java.util.List
    @Deprecated
    public void add(int i2, E e2) {
        throw new UnsupportedOperationException("This method is not supported by 'RealmResults' or 'OrderedRealmCollectionSnapshot'.");
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @Deprecated
    public boolean addAll(Collection<? extends E> collection) {
        throw new UnsupportedOperationException("This method is not supported by 'RealmResults' or 'OrderedRealmCollectionSnapshot'.");
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<E> listIterator(int i2) {
        return new h(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @Deprecated
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("This method is not supported by 'RealmResults' or 'OrderedRealmCollectionSnapshot'.");
    }

    private H(AbstractC1477a abstractC1477a, OsResults osResults, Class<E> cls, String str, b<E> bVar) {
        this.a = abstractC1477a;
        this.d = osResults;
        this.b = cls;
        this.c = str;
        this.e = bVar;
    }
}
