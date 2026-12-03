package p015f7;

import c7.a;
import p042o7.b;

/* JADX INFO: compiled from: DoubleCheck.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class c<T> implements h<T>, a<T> {
    private static final Object c = new Object();
    private volatile h<T> a;
    private volatile Object b = c;

    private c(h<T> hVar) {
        this.a = hVar;
    }

    public static <P extends h<T>, T> a<T> a(P p) {
        return p instanceof a ? (a) p : new c((h) g.b(p));
    }

    public static <P extends b<T>, T> a<T> b(P p) {
        return a(i.a(p));
    }

    public static <P extends h<T>, T> h<T> c(P p) {
        g.b(p);
        return p instanceof c ? p : new c(p);
    }

    @Deprecated
    public static <P extends b<T>, T> b<T> d(P p) {
        return c(i.a(p));
    }

    private static Object e(Object obj, Object obj2) {
        if (obj == c || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // p042o7.b
    public T get() {
        T t;
        T t2 = (T) this.b;
        Object obj = c;
        if (t2 != obj) {
            return t2;
        }
        synchronized (this) {
            try {
                t = (T) this.b;
                if (t == obj) {
                    t = this.a.get();
                    this.b = e(this.b, t);
                    this.a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return t;
    }
}
