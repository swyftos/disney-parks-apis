package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.u.b;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
abstract class q<T extends u.b<T>> {
    q() {
    }

    abstract int a(Map.Entry<?, ?> entry);

    abstract Object b(p pVar, s0 s0Var, int i);

    abstract u<T> c(Object obj);

    abstract u<T> d(Object obj);

    abstract boolean e(s0 s0Var);

    abstract void f(Object obj);

    abstract <UT, UB> UB g(Object obj, f1 f1Var, Object obj2, p pVar, u<T> uVar, UB ub, n1<UT, UB> n1Var) throws IOException;

    abstract void h(f1 f1Var, Object obj, p pVar, u<T> uVar) throws IOException;

    abstract void i(h hVar, Object obj, p pVar, u<T> uVar) throws IOException;

    abstract void j(t1 t1Var, Map.Entry<?, ?> entry) throws IOException;
}
