package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
interface f1<T> {
    void a(T t, T t2);

    boolean b(T t);

    void c(T t);

    int d(T t);

    void e(T t, t1 t1Var) throws IOException;

    boolean equals(T t, T t2);

    void f(T t, byte[] bArr, int i, int i2, e.b bVar) throws IOException;

    void g(T t, e1 e1Var, p pVar) throws IOException;

    int hashCode(T t);

    T newInstance();
}
