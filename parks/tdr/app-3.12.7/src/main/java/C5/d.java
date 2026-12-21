package C5;

import java.util.Set;

/* JADX INFO: compiled from: ComponentContainer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface d {
    default <T> T a(Class<T> cls) {
        return (T) g(A.b(cls));
    }

    <T> p007a6.a<T> b(A<T> a10);

    default <T> Set<T> c(Class<T> cls) {
        return e(A.b(cls));
    }

    <T> p007a6.b<T> d(A<T> a10);

    default <T> Set<T> e(A<T> a10) {
        return f(a10).get();
    }

    <T> p007a6.b<Set<T>> f(A<T> a10);

    default <T> T g(A<T> a10) {
        p007a6.b<T> bVarD = d(a10);
        if (bVarD == null) {
            return null;
        }
        return bVarD.get();
    }

    default <T> p007a6.b<T> h(Class<T> cls) {
        return d(A.b(cls));
    }

    default <T> p007a6.a<T> i(Class<T> cls) {
        return b(A.b(cls));
    }
}
