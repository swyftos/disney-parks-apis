package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
abstract class w2<T, B> {
    private static volatile int a = 100;

    w2() {
    }

    private final void l(B b, f2 f2Var, int i) throws IOException {
        while (f2Var.m() != Integer.MAX_VALUE && m(b, f2Var, i)) {
        }
    }

    abstract void a(B b, int i, int i2);

    abstract void b(B b, int i, long j);

    abstract void c(B b, int i, T t);

    abstract void d(B b, int i, j jVar);

    abstract void e(B b, int i, long j);

    abstract B f(Object obj);

    abstract T g(Object obj);

    abstract int h(T t);

    abstract int i(T t);

    abstract void j(Object obj);

    abstract T k(T t, T t2);

    final boolean m(B b, f2 f2Var, int i) throws IOException {
        int tag = f2Var.getTag();
        int iA = e3.a(tag);
        int iB = e3.b(tag);
        if (iB == 0) {
            e(b, iA, f2Var.s());
            return true;
        }
        if (iB == 1) {
            b(b, iA, f2Var.t());
            return true;
        }
        if (iB == 2) {
            d(b, iA, f2Var.g());
            return true;
        }
        if (iB != 3) {
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw n0.e();
            }
            a(b, iA, f2Var.D());
            return true;
        }
        B bN = n();
        int iC = e3.c(iA, 4);
        int i2 = i + 1;
        if (i2 >= a) {
            throw n0.i();
        }
        l(bN, f2Var, i2);
        if (iC != f2Var.getTag()) {
            throw n0.b();
        }
        c(b, iA, r(bN));
        return true;
    }

    abstract B n();

    abstract void o(Object obj, B b);

    abstract void p(Object obj, T t);

    abstract boolean q(f2 f2Var);

    abstract T r(B b);

    abstract void s(T t, f3 f3Var) throws IOException;

    abstract void t(T t, f3 f3Var) throws IOException;
}
