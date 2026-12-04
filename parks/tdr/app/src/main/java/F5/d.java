package F5;

import java.util.Set;

/* JADX INFO: compiled from: ComponentContainer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface d {
    default <T> T a(Class<T> cls) {
        return (T) c(A.b(cls));
    }

    default <T> Set<T> b(Class<T> cls) {
        return e(A.b(cls));
    }

    default <T> T c(A<T> a) {
        p008d6.b<T> bVarF = f(a);
        if (bVarF == null) {
            return null;
        }
        return bVarF.get();
    }

    <T> p008d6.b<Set<T>> d(A<T> a);

    default <T> Set<T> e(A<T> a) {
        return d(a).get();
    }

    <T> p008d6.b<T> f(A<T> a);

    default <T> p008d6.b<T> g(Class<T> cls) {
        return f(A.b(cls));
    }

    <T> p008d6.a<T> h(A<T> a);

    default <T> p008d6.a<T> i(Class<T> cls) {
        return h(A.b(cls));
    }
}
