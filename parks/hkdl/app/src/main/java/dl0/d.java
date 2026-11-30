package dl0;

import javax.inject.Provider;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class d<T> implements j<T>, bl0.a<T> {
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

    public static <T> bl0.a<T> b(j<T> jVar) {
        return jVar instanceof bl0.a ? (bl0.a) jVar : new d((j) i.b(jVar));
    }

    public static <P extends Provider<T>, T> bl0.a<T> c(P p) {
        return b(k.a(p));
    }

    public static <T> j<T> d(j<T> jVar) {
        i.b(jVar);
        return jVar instanceof d ? jVar : new d(jVar);
    }

    @Deprecated
    public static <P extends Provider<T>, T> Provider<T> e(P p) {
        return d(k.a(p));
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
