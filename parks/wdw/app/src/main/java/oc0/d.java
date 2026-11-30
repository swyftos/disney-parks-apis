package oc0;

import java.util.Set;

/* JADX INFO: loaded from: classes35.dex */
public interface d {
    default <T> Set<T> a(Class<T> cls) {
        return f(d0.b(cls));
    }

    <T> zc0.b<T> b(d0<T> d0Var);

    default <T> zc0.b<T> c(Class<T> cls) {
        return b(d0.b(cls));
    }

    <T> zc0.b<Set<T>> d(d0<T> d0Var);

    default <T> T e(d0<T> d0Var) {
        zc0.b<T> bVarB = b(d0Var);
        if (bVarB == null) {
            return null;
        }
        return bVarB.get();
    }

    default <T> Set<T> f(d0<T> d0Var) {
        return d(d0Var).get();
    }

    default <T> T get(Class<T> cls) {
        return (T) e(d0.b(cls));
    }
}
