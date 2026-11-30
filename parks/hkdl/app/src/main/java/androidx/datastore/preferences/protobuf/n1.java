package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
abstract class n1<T, B> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile int f7812a = 100;

    n1() {
    }

    private final void l(B b7, f1 f1Var, int i6) throws IOException {
        while (f1Var.m() != Integer.MAX_VALUE && m(b7, f1Var, i6)) {
        }
    }

    abstract void a(B b7, int i6, int i7);

    abstract void b(B b7, int i6, long j6);

    abstract void c(B b7, int i6, T t6);

    abstract void d(B b7, int i6, g gVar);

    abstract void e(B b7, int i6, long j6);

    abstract B f(Object obj);

    abstract T g(Object obj);

    abstract int h(T t6);

    abstract int i(T t6);

    abstract void j(Object obj);

    abstract T k(T t6, T t7);

    final boolean m(B b7, f1 f1Var, int i6) throws IOException {
        int tag = f1Var.getTag();
        int iA = s1.a(tag);
        int iB = s1.b(tag);
        if (iB == 0) {
            e(b7, iA, f1Var.s());
            return true;
        }
        if (iB == 1) {
            b(b7, iA, f1Var.t());
            return true;
        }
        if (iB == 2) {
            d(b7, iA, f1Var.g());
            return true;
        }
        if (iB != 3) {
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw a0.e();
            }
            a(b7, iA, f1Var.D());
            return true;
        }
        B bN = n();
        int iC = s1.c(iA, 4);
        int i7 = i6 + 1;
        if (i7 >= f7812a) {
            throw a0.i();
        }
        l(bN, f1Var, i7);
        if (iC != f1Var.getTag()) {
            throw a0.b();
        }
        c(b7, iA, r(bN));
        return true;
    }

    abstract B n();

    abstract void o(Object obj, B b7);

    abstract void p(Object obj, T t6);

    abstract boolean q(f1 f1Var);

    abstract T r(B b7);

    abstract void s(T t6, t1 t1Var) throws IOException;

    abstract void t(T t6, t1 t1Var) throws IOException;
}
