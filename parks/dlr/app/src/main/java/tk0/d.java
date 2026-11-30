package tk0;

import javax.inject.Provider;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class d<T> implements j<T>, sk0.a<T> {
    private static final Object c = new Object();
    private volatile j<T> a;
    private volatile Object b = c;

    private d(j<T> jVar) {
        this.a = jVar;
    }

    private synchronized Object a() {
        Object obj;
        obj = this.b;
        if (obj == c) {
            obj = this.a.get();
            this.b = f(this.b, obj);
            this.a = null;
        }
        return obj;
    }

    public static <P extends Provider<T>, T> sk0.a<T> b(P p) {
        return c(k.a(p));
    }

    public static <T> sk0.a<T> c(j<T> jVar) {
        return jVar instanceof sk0.a ? (sk0.a) jVar : new d((j) i.b(jVar));
    }

    @Deprecated
    public static <P extends Provider<T>, T> Provider<T> d(P p) {
        return e(k.a(p));
    }

    public static <T> j<T> e(j<T> jVar) {
        i.b(jVar);
        return jVar instanceof d ? jVar : new d(jVar);
    }

    private static Object f(Object obj, Object obj2) {
        if (obj == c || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // javax.inject.Provider
    public T get() {
        T t = (T) this.b;
        return t == c ? (T) a() : t;
    }
}
