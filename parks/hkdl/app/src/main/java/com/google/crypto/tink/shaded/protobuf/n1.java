package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
abstract class n1<T, B> {
    private static volatile int a = 100;

    n1() {
    }

    private final void l(B b, f1 f1Var, int i) throws IOException {
        while (f1Var.m() != Integer.MAX_VALUE && m(b, f1Var, i)) {
        }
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

    final boolean m(B b, f1 f1Var, int i) throws IOException {
        int tag = f1Var.getTag();
        int iA = s1.a(tag);
        int iB = s1.b(tag);
        if (iB == 0) {
            e(b, iA, f1Var.s());
            return true;
        }
        if (iB == 1) {
            b(b, iA, f1Var.t());
            return true;
        }
        if (iB == 2) {
            d(b, iA, f1Var.g());
            return true;
        }
        if (iB != 3) {
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw b0.e();
            }
            a(b, iA, f1Var.D());
            return true;
        }
        B bN = n();
        int iC = s1.c(iA, 4);
        int i2 = i + 1;
        if (i2 >= a) {
            throw b0.i();
        }
        l(bN, f1Var, i2);
        if (iC != f1Var.getTag()) {
            throw b0.b();
        }
        c(b, iA, r(bN));
        return true;
    }

    abstract B n();

    abstract void o(Object obj, B b);

    abstract void p(Object obj, T t);

    abstract boolean q(f1 f1Var);

    abstract T r(B b);

    abstract void s(T t, t1 t1Var) throws IOException;

    abstract void t(T t, t1 t1Var) throws IOException;
}
