package p059u5;

import java.io.Serializable;

/* JADX INFO: compiled from: Equivalence.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class e<T> {

    /* JADX INFO: compiled from: Equivalence.java */
    static final class a extends e<Object> implements Serializable {
        static final a a = new a();

        a() {
        }

        @Override // p059u5.e
        protected boolean a(Object obj, Object obj2) {
            return obj.equals(obj2);
        }

        @Override // p059u5.e
        protected int b(Object obj) {
            return obj.hashCode();
        }
    }

    /* JADX INFO: compiled from: Equivalence.java */
    static final class b extends e<Object> implements Serializable {
        static final b a = new b();

        b() {
        }

        @Override // p059u5.e
        protected boolean a(Object obj, Object obj2) {
            return false;
        }

        @Override // p059u5.e
        protected int b(Object obj) {
            return System.identityHashCode(obj);
        }
    }

    protected e() {
    }

    public static e<Object> c() {
        return a.a;
    }

    public static e<Object> f() {
        return b.a;
    }

    protected abstract boolean a(T t, T t2);

    protected abstract int b(T t);

    public final boolean d(T t, T t2) {
        if (t == t2) {
            return true;
        }
        if (t == null || t2 == null) {
            return false;
        }
        return a(t, t2);
    }

    public final int e(T t) {
        if (t == null) {
            return 0;
        }
        return b(t);
    }
}
