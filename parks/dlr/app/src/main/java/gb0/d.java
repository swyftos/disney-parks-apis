package gb0;

import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public interface d {
    <T> rb0.b<T> a(d0<T> d0Var);

    default <T> Set<T> b(Class<T> cls) {
        return f(d0.b(cls));
    }

    default <T> rb0.b<T> c(Class<T> cls) {
        return a(d0.b(cls));
    }

    default <T> T d(d0<T> d0Var) {
        rb0.b<T> bVarA = a(d0Var);
        if (bVarA == null) {
            return null;
        }
        return bVarA.get();
    }

    <T> rb0.b<Set<T>> e(d0<T> d0Var);

    default <T> Set<T> f(d0<T> d0Var) {
        return e(d0Var).get();
    }

    default <T> T get(Class<T> cls) {
        return (T) d(d0.b(cls));
    }
}
