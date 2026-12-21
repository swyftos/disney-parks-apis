package p254t5;

import java.io.Serializable;

/* JADX INFO: compiled from: Equivalence.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class e<T> {

    /* JADX INFO: compiled from: Equivalence.java */
    static final class a extends e<Object> implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final a f51851a = new a();

        a() {
        }

        @Override // p254t5.e
        protected boolean a(Object obj, Object obj2) {
            return obj.equals(obj2);
        }

        @Override // p254t5.e
        protected int b(Object obj) {
            return obj.hashCode();
        }
    }

    /* JADX INFO: compiled from: Equivalence.java */
    static final class b extends e<Object> implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f51852a = new b();

        b() {
        }

        @Override // p254t5.e
        protected boolean a(Object obj, Object obj2) {
            return false;
        }

        @Override // p254t5.e
        protected int b(Object obj) {
            return System.identityHashCode(obj);
        }
    }

    protected e() {
    }

    public static e<Object> c() {
        return a.f51851a;
    }

    public static e<Object> f() {
        return b.f51852a;
    }

    protected abstract boolean a(T t10, T t11);

    protected abstract int b(T t10);

    public final boolean d(T t10, T t11) {
        if (t10 == t11) {
            return true;
        }
        if (t10 == null || t11 == null) {
            return false;
        }
        return a(t10, t11);
    }

    public final int e(T t10) {
        if (t10 == null) {
            return 0;
        }
        return b(t10);
    }
}
