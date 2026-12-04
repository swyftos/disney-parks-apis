package io.realm.internal;

import io.realm.G;
import io.realm.T;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class OsResults implements h, ObservableCollection {
    private static final long h = nativeGetFinalizerPtr();
    private final long a;
    private final OsSharedRealm b;
    private final g c;
    private final Table d;
    protected boolean e;
    private boolean f = false;
    protected final j<ObservableCollection.b> g = new j<>();

    public static abstract class a<T> implements Iterator<T> {
        protected OsResults a;
        protected int b = -1;

        public a(OsResults osResults) {
            if (osResults.b.isClosed()) {
                throw new IllegalStateException("This Realm instance has already been closed, making it unusable.");
            }
            this.a = osResults;
            if (osResults.f) {
                return;
            }
            if (osResults.b.isInTransaction()) {
                b();
            } else {
                this.a.b.addIterator(this);
            }
        }

        void a() {
            if (this.a == null) {
                throw new ConcurrentModificationException("No outside changes to a Realm is allowed while iterating a living Realm collection.");
            }
        }

        void b() {
            this.a = this.a.f();
        }

        T c(int i) {
            return d(i, this.a);
        }

        protected abstract T d(int i, OsResults osResults);

        void e() {
            this.a = null;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            a();
            return ((long) (this.b + 1)) < this.a.q();
        }

        @Override // java.util.Iterator
        public T next() {
            a();
            int i = this.b + 1;
            this.b = i;
            if (i < this.a.q()) {
                return c(this.b);
            }
            throw new NoSuchElementException("Cannot access index " + this.b + " when size is " + this.a.q() + ". Remember to check hasNext() before using next().");
        }

        @Override // java.util.Iterator
        @Deprecated
        public void remove() {
            throw new UnsupportedOperationException("remove() is not supported by RealmResults iterators.");
        }
    }

    public static abstract class b<T> extends a<T> implements ListIterator<T> {
        public b(OsResults osResults, int i) {
            super(osResults);
            if (i >= 0 && i <= this.a.q()) {
                this.b = i - 1;
                return;
            }
            throw new IndexOutOfBoundsException("Starting location must be a valid index: [0, " + (this.a.q() - 1) + "]. Yours was " + i);
        }

        @Override // java.util.ListIterator
        @Deprecated
        public void add(T t) {
            throw new UnsupportedOperationException("Adding an element is not supported. Use Realm.createObject() instead.");
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            a();
            return this.b >= 0;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            a();
            return this.b + 1;
        }

        @Override // java.util.ListIterator
        public T previous() {
            a();
            try {
                T tC = c(this.b);
                this.b--;
                return tC;
            } catch (IndexOutOfBoundsException unused) {
                throw new NoSuchElementException("Cannot access index less than zero. This was " + this.b + ". Remember to check hasPrevious() before using previous().");
            }
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            a();
            return this.b;
        }

        @Override // java.util.ListIterator
        @Deprecated
        public void set(T t) {
            throw new UnsupportedOperationException("Replacing an element is not supported.");
        }
    }

    public enum c {
        EMPTY,
        TABLE,
        PRIMITIVE_LIST,
        QUERY,
        TABLEVIEW;

        static c a(byte b) {
            if (b == 0) {
                return EMPTY;
            }
            if (b == 1) {
                return TABLE;
            }
            if (b == 2) {
                return PRIMITIVE_LIST;
            }
            if (b == 3) {
                return QUERY;
            }
            if (b == 4) {
                return TABLEVIEW;
            }
            throw new IllegalArgumentException("Invalid value: " + ((int) b));
        }
    }

    OsResults(OsSharedRealm osSharedRealm, Table table, long j) {
        this.b = osSharedRealm;
        g gVar = osSharedRealm.context;
        this.c = gVar;
        this.d = table;
        this.a = j;
        gVar.a(this);
        this.e = h() != c.QUERY;
    }

    public static OsResults e(OsSharedRealm osSharedRealm, TableQuery tableQuery) {
        tableQuery.A();
        return new OsResults(osSharedRealm, tableQuery.n(), nativeCreateResults(osSharedRealm.getNativePtr(), tableQuery.getNativePtr()));
    }

    private static native void nativeClear(long j);

    protected static native long nativeCreateResults(long j, long j2);

    private static native long nativeCreateSnapshot(long j);

    private static native void nativeEvaluateQueryIfNeeded(long j, boolean z);

    private static native long nativeFirstRow(long j);

    private static native long nativeGetFinalizerPtr();

    private static native byte nativeGetMode(long j);

    private static native long nativeGetRow(long j, int i);

    private static native Object nativeGetValue(long j, int i);

    private static native boolean nativeIsValid(long j);

    private static native long nativeSize(long j);

    private native void nativeStartListening(long j);

    private native void nativeStopListening(long j);

    public <T> void c(T t, G<T> g) {
        if (this.g.d()) {
            nativeStartListening(this.a);
        }
        this.g.a(new ObservableCollection.b(t, g));
    }

    public void d() {
        nativeClear(this.a);
    }

    public OsResults f() {
        if (this.f) {
            return this;
        }
        OsResults osResults = new OsResults(this.b, this.d, nativeCreateSnapshot(this.a));
        osResults.f = true;
        return osResults;
    }

    public UncheckedRow g() {
        long jNativeFirstRow = nativeFirstRow(this.a);
        if (jNativeFirstRow != 0) {
            return this.d.w(jNativeFirstRow);
        }
        return null;
    }

    @Override // io.realm.internal.h
    public long getNativeFinalizerPtr() {
        return h;
    }

    @Override // io.realm.internal.h
    public long getNativePtr() {
        return this.a;
    }

    public c h() {
        return c.a(nativeGetMode(this.a));
    }

    public UncheckedRow i(int i) {
        return this.d.w(nativeGetRow(this.a, i));
    }

    public Object j(int i) {
        return nativeGetValue(this.a, i);
    }

    public boolean k() {
        return this.e;
    }

    public boolean l() {
        return nativeIsValid(this.a);
    }

    public void m() {
        if (this.e) {
            return;
        }
        try {
            nativeEvaluateQueryIfNeeded(this.a, false);
        } catch (IllegalArgumentException e) {
            if (e.getMessage().contains("Cannot sort on a collection property")) {
                throw new IllegalStateException("Illegal Argument: " + e.getMessage());
            }
        } catch (IllegalStateException e2) {
            throw new IllegalArgumentException("Illegal Argument: " + e2.getMessage());
        }
        notifyChangeListeners(0L);
    }

    public void n() {
        this.g.b();
        nativeStopListening(this.a);
    }

    @Override // io.realm.internal.ObservableCollection
    public void notifyChangeListeners(long j) {
        OsCollectionChangeSet dVar = j == 0 ? new d() : new OsCollectionChangeSet(j, !k());
        if (dVar.e() && k()) {
            return;
        }
        this.e = true;
        this.g.c(new ObservableCollection.a(dVar));
    }

    public <T> void o(T t, G<T> g) {
        this.g.e(t, g);
        if (this.g.d()) {
            nativeStopListening(this.a);
        }
    }

    public <T> void p(T t, T<T> t2) {
        o(t, new ObservableCollection.c(t2));
    }

    public long q() {
        return nativeSize(this.a);
    }
}
