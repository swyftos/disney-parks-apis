package io.realm.internal;

import io.realm.G;
import io.realm.T;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class OsResults implements h, ObservableCollection {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final long f34768h = nativeGetFinalizerPtr();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f34769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final OsSharedRealm f34770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f34771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Table f34772d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected boolean f34773e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f34774f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final j<ObservableCollection.b> f34775g = new j<>();

    public static abstract class a<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected OsResults f34776a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected int f34777b = -1;

        public a(OsResults osResults) {
            if (osResults.f34770b.isClosed()) {
                throw new IllegalStateException("This Realm instance has already been closed, making it unusable.");
            }
            this.f34776a = osResults;
            if (osResults.f34774f) {
                return;
            }
            if (osResults.f34770b.isInTransaction()) {
                b();
            } else {
                this.f34776a.f34770b.addIterator(this);
            }
        }

        void a() {
            if (this.f34776a == null) {
                throw new ConcurrentModificationException("No outside changes to a Realm is allowed while iterating a living Realm collection.");
            }
        }

        void b() {
            this.f34776a = this.f34776a.f();
        }

        T c(int i10) {
            return d(i10, this.f34776a);
        }

        protected abstract T d(int i10, OsResults osResults);

        void e() {
            this.f34776a = null;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            a();
            return ((long) (this.f34777b + 1)) < this.f34776a.q();
        }

        @Override // java.util.Iterator
        public T next() {
            a();
            int i10 = this.f34777b + 1;
            this.f34777b = i10;
            if (i10 < this.f34776a.q()) {
                return c(this.f34777b);
            }
            throw new NoSuchElementException("Cannot access index " + this.f34777b + " when size is " + this.f34776a.q() + ". Remember to check hasNext() before using next().");
        }

        @Override // java.util.Iterator
        @Deprecated
        public void remove() {
            throw new UnsupportedOperationException("remove() is not supported by RealmResults iterators.");
        }
    }

    public static abstract class b<T> extends a<T> implements ListIterator<T> {
        public b(OsResults osResults, int i10) {
            super(osResults);
            if (i10 >= 0 && i10 <= this.f34776a.q()) {
                this.f34777b = i10 - 1;
                return;
            }
            throw new IndexOutOfBoundsException("Starting location must be a valid index: [0, " + (this.f34776a.q() - 1) + "]. Yours was " + i10);
        }

        @Override // java.util.ListIterator
        @Deprecated
        public void add(T t10) {
            throw new UnsupportedOperationException("Adding an element is not supported. Use Realm.createObject() instead.");
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            a();
            return this.f34777b >= 0;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            a();
            return this.f34777b + 1;
        }

        @Override // java.util.ListIterator
        public T previous() {
            a();
            try {
                T tC = c(this.f34777b);
                this.f34777b--;
                return tC;
            } catch (IndexOutOfBoundsException unused) {
                throw new NoSuchElementException("Cannot access index less than zero. This was " + this.f34777b + ". Remember to check hasPrevious() before using previous().");
            }
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            a();
            return this.f34777b;
        }

        @Override // java.util.ListIterator
        @Deprecated
        public void set(T t10) {
            throw new UnsupportedOperationException("Replacing an element is not supported.");
        }
    }

    public enum c {
        EMPTY,
        TABLE,
        PRIMITIVE_LIST,
        QUERY,
        TABLEVIEW;

        static c a(byte b10) {
            if (b10 == 0) {
                return EMPTY;
            }
            if (b10 == 1) {
                return TABLE;
            }
            if (b10 == 2) {
                return PRIMITIVE_LIST;
            }
            if (b10 == 3) {
                return QUERY;
            }
            if (b10 == 4) {
                return TABLEVIEW;
            }
            throw new IllegalArgumentException("Invalid value: " + ((int) b10));
        }
    }

    OsResults(OsSharedRealm osSharedRealm, Table table, long j10) {
        this.f34770b = osSharedRealm;
        g gVar = osSharedRealm.context;
        this.f34771c = gVar;
        this.f34772d = table;
        this.f34769a = j10;
        gVar.a(this);
        this.f34773e = h() != c.QUERY;
    }

    public static OsResults e(OsSharedRealm osSharedRealm, TableQuery tableQuery) {
        tableQuery.A();
        return new OsResults(osSharedRealm, tableQuery.n(), nativeCreateResults(osSharedRealm.getNativePtr(), tableQuery.getNativePtr()));
    }

    private static native void nativeClear(long j10);

    protected static native long nativeCreateResults(long j10, long j11);

    private static native long nativeCreateSnapshot(long j10);

    private static native void nativeEvaluateQueryIfNeeded(long j10, boolean z10);

    private static native long nativeFirstRow(long j10);

    private static native long nativeGetFinalizerPtr();

    private static native byte nativeGetMode(long j10);

    private static native long nativeGetRow(long j10, int i10);

    private static native Object nativeGetValue(long j10, int i10);

    private static native boolean nativeIsValid(long j10);

    private static native long nativeSize(long j10);

    private native void nativeStartListening(long j10);

    private native void nativeStopListening(long j10);

    public <T> void c(T t10, G<T> g10) {
        if (this.f34775g.d()) {
            nativeStartListening(this.f34769a);
        }
        this.f34775g.a(new ObservableCollection.b(t10, g10));
    }

    public void d() {
        nativeClear(this.f34769a);
    }

    public OsResults f() {
        if (this.f34774f) {
            return this;
        }
        OsResults osResults = new OsResults(this.f34770b, this.f34772d, nativeCreateSnapshot(this.f34769a));
        osResults.f34774f = true;
        return osResults;
    }

    public UncheckedRow g() {
        long jNativeFirstRow = nativeFirstRow(this.f34769a);
        if (jNativeFirstRow != 0) {
            return this.f34772d.w(jNativeFirstRow);
        }
        return null;
    }

    @Override // io.realm.internal.h
    public long getNativeFinalizerPtr() {
        return f34768h;
    }

    @Override // io.realm.internal.h
    public long getNativePtr() {
        return this.f34769a;
    }

    public c h() {
        return c.a(nativeGetMode(this.f34769a));
    }

    public UncheckedRow i(int i10) {
        return this.f34772d.w(nativeGetRow(this.f34769a, i10));
    }

    public Object j(int i10) {
        return nativeGetValue(this.f34769a, i10);
    }

    public boolean k() {
        return this.f34773e;
    }

    public boolean l() {
        return nativeIsValid(this.f34769a);
    }

    public void m() {
        if (this.f34773e) {
            return;
        }
        try {
            nativeEvaluateQueryIfNeeded(this.f34769a, false);
        } catch (IllegalArgumentException e10) {
            if (e10.getMessage().contains("Cannot sort on a collection property")) {
                throw new IllegalStateException("Illegal Argument: " + e10.getMessage());
            }
        } catch (IllegalStateException e11) {
            throw new IllegalArgumentException("Illegal Argument: " + e11.getMessage());
        }
        notifyChangeListeners(0L);
    }

    public void n() {
        this.f34775g.b();
        nativeStopListening(this.f34769a);
    }

    @Override // io.realm.internal.ObservableCollection
    public void notifyChangeListeners(long j10) {
        OsCollectionChangeSet dVar = j10 == 0 ? new d() : new OsCollectionChangeSet(j10, !k());
        if (dVar.e() && k()) {
            return;
        }
        this.f34773e = true;
        this.f34775g.c(new ObservableCollection.a(dVar));
    }

    public <T> void o(T t10, G<T> g10) {
        this.f34775g.e(t10, g10);
        if (this.f34775g.d()) {
            nativeStopListening(this.f34769a);
        }
    }

    public <T> void p(T t10, T<T> t11) {
        o(t10, new ObservableCollection.c(t11));
    }

    public long q() {
        return nativeSize(this.f34769a);
    }
}
