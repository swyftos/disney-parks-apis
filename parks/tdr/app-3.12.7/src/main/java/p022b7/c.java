package p022b7;

import Y6.a;
import p139k7.b;

/* JADX INFO: compiled from: DoubleCheck.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class c<T> implements h<T>, a<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f22758c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile h<T> f22759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f22760b = f22758c;

    private c(h<T> hVar) {
        this.f22759a = hVar;
    }

    public static <P extends h<T>, T> a<T> a(P p10) {
        return p10 instanceof a ? (a) p10 : new c((h) g.b(p10));
    }

    public static <P extends b<T>, T> a<T> b(P p10) {
        return a(i.a(p10));
    }

    public static <P extends h<T>, T> h<T> c(P p10) {
        g.b(p10);
        return p10 instanceof c ? p10 : new c(p10);
    }

    @Deprecated
    public static <P extends b<T>, T> b<T> d(P p10) {
        return c(i.a(p10));
    }

    private static Object e(Object obj, Object obj2) {
        if (obj == f22758c || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // p139k7.b
    public T get() {
        T t10;
        T t11 = (T) this.f22760b;
        Object obj = f22758c;
        if (t11 != obj) {
            return t11;
        }
        synchronized (this) {
            try {
                t10 = (T) this.f22760b;
                if (t10 == obj) {
                    t10 = this.f22759a.get();
                    this.f22760b = e(this.f22760b, t10);
                    this.f22759a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return t10;
    }
}
