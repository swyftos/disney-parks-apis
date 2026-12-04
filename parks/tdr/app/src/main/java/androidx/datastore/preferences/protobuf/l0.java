package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* JADX INFO: compiled from: UnknownFieldSchema.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
abstract class l0<T, B> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile int f8830a = 100;

    l0() {
    }

    private final void l(B b5, e0 e0Var, int i5) throws IOException {
        while (e0Var.G() != Integer.MAX_VALUE && m(b5, e0Var, i5)) {
        }
    }

    abstract void a(B b5, int i5, int i6);

    abstract void b(B b5, int i5, long j5);

    abstract void c(B b5, int i5, T t5);

    abstract void d(B b5, int i5, AbstractC0810g abstractC0810g);

    abstract void e(B b5, int i5, long j5);

    abstract B f(Object obj);

    abstract T g(Object obj);

    abstract int h(T t5);

    abstract int i(T t5);

    abstract void j(Object obj);

    abstract T k(T t5, T t6);

    final boolean m(B b5, e0 e0Var, int i5) throws IOException {
        int iS = e0Var.s();
        int iA = q0.a(iS);
        int iB = q0.b(iS);
        if (iB == 0) {
            e(b5, iA, e0Var.O());
            return true;
        }
        if (iB == 1) {
            b(b5, iA, e0Var.a());
            return true;
        }
        if (iB == 2) {
            d(b5, iA, e0Var.o());
            return true;
        }
        if (iB != 3) {
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            a(b5, iA, e0Var.x());
            return true;
        }
        B bN = n();
        int iC = q0.c(iA, 4);
        int i6 = i5 + 1;
        if (i6 >= f8830a) {
            throw InvalidProtocolBufferException.i();
        }
        l(bN, e0Var, i6);
        if (iC != e0Var.s()) {
            throw InvalidProtocolBufferException.b();
        }
        c(b5, iA, r(bN));
        return true;
    }

    abstract B n();

    abstract void o(Object obj, B b5);

    abstract void p(Object obj, T t5);

    abstract boolean q(e0 e0Var);

    abstract T r(B b5);

    abstract void s(T t5, r0 r0Var) throws IOException;

    abstract void t(T t5, r0 r0Var) throws IOException;
}
