package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
interface g1<T> {
    void a(T t5, T t6);

    boolean b(T t5);

    void c(T t5);

    int d(T t5);

    void e(T t5, t1 t1Var) throws IOException;

    boolean equals(T t5, T t6);

    void f(T t5, f1 f1Var, o oVar) throws IOException;

    int hashCode(T t5);

    T newInstance();
}
