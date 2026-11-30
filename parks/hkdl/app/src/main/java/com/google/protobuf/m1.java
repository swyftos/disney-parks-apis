package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
abstract class m1<T, B> {
    m1() {
    }

    abstract void a(B b, int i, int i2);

    abstract void b(B b, int i, long j);

    abstract void c(B b, int i, T t);

    abstract void d(B b, int i, h hVar);

    abstract void e(B b, int i, long j);

    abstract B f(Object obj);

    abstract T g(Object obj);

    abstract int h(T t);

    abstract int i(T t);

    abstract void j(Object obj);

    abstract T k(T t, T t2);

    final void l(B b, e1 e1Var) throws IOException {
        while (e1Var.m() != Integer.MAX_VALUE && m(b, e1Var)) {
        }
    }

    final boolean m(B b, e1 e1Var) throws IOException {
        int tag = e1Var.getTag();
        int iA = s1.a(tag);
        int iB = s1.b(tag);
        if (iB == 0) {
            e(b, iA, e1Var.s());
            return true;
        }
        if (iB == 1) {
            b(b, iA, e1Var.t());
            return true;
        }
        if (iB == 2) {
            d(b, iA, e1Var.g());
            return true;
        }
        if (iB != 3) {
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw a0.e();
            }
            a(b, iA, e1Var.D());
            return true;
        }
        B bN = n();
        int iC = s1.c(iA, 4);
        l(bN, e1Var);
        if (iC != e1Var.getTag()) {
            throw a0.b();
        }
        c(b, iA, r(bN));
        return true;
    }

    abstract B n();

    abstract void o(Object obj, B b);

    abstract void p(Object obj, T t);

    abstract boolean q(e1 e1Var);

    abstract T r(B b);

    abstract void s(T t, t1 t1Var) throws IOException;

    abstract void t(T t, t1 t1Var) throws IOException;
}
