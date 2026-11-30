package com.google.protobuf;

import com.google.protobuf.f0.c;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
abstract class a0<T extends f0.c<T>> {
    a0() {
    }

    abstract int a(Map.Entry<?, ?> entry);

    abstract Object b(z zVar, k1 k1Var, int i);

    abstract f0<T> c(Object obj);

    abstract f0<T> d(Object obj);

    abstract boolean e(k1 k1Var);

    abstract void f(Object obj);

    abstract <UT, UB> UB g(Object obj, f2 f2Var, Object obj2, z zVar, f0<T> f0Var, UB ub, w2<UT, UB> w2Var) throws IOException;

    abstract void h(f2 f2Var, Object obj, z zVar, f0<T> f0Var) throws IOException;

    abstract void i(j jVar, Object obj, z zVar, f0<T> f0Var) throws IOException;

    abstract void j(f3 f3Var, Map.Entry<?, ?> entry) throws IOException;
}
