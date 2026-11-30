package hc0;

import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public interface d {
    default <T> Set<T> a(Class<T> cls) {
        return e(d0.b(cls));
    }

    default <T> sc0.b<T> b(Class<T> cls) {
        return f(d0.b(cls));
    }

    default <T> T c(d0<T> d0Var) {
        sc0.b<T> bVarF = f(d0Var);
        if (bVarF == null) {
            return null;
        }
        return bVarF.get();
    }

    <T> sc0.b<Set<T>> d(d0<T> d0Var);

    default <T> Set<T> e(d0<T> d0Var) {
        return d(d0Var).get();
    }

    <T> sc0.b<T> f(d0<T> d0Var);

    default <T> T get(Class<T> cls) {
        return (T) c(d0.b(cls));
    }
}
