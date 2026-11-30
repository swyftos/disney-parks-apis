package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
interface g1<T> {
    void a(T t6, T t7);

    boolean b(T t6);

    void c(T t6);

    int d(T t6);

    void e(T t6, t1 t1Var) throws IOException;

    boolean equals(T t6, T t7);

    void f(T t6, f1 f1Var, o oVar) throws IOException;

    int hashCode(T t6);

    T newInstance();
}
