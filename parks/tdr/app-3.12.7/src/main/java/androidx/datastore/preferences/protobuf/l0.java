package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* JADX INFO: compiled from: UnknownFieldSchema.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
abstract class l0<T, B> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile int f18182a = 100;

    l0() {
    }

    private final void l(B b10, e0 e0Var, int i10) throws IOException {
        while (e0Var.G() != Integer.MAX_VALUE && m(b10, e0Var, i10)) {
        }
    }

    abstract void a(B b10, int i10, int i11);

    abstract void b(B b10, int i10, long j10);

    abstract void c(B b10, int i10, T t10);

    abstract void d(B b10, int i10, AbstractC2283g abstractC2283g);

    abstract void e(B b10, int i10, long j10);

    abstract B f(Object obj);

    abstract T g(Object obj);

    abstract int h(T t10);

    abstract int i(T t10);

    abstract void j(Object obj);

    abstract T k(T t10, T t11);

    final boolean m(B b10, e0 e0Var, int i10) throws IOException {
        int iS = e0Var.s();
        int iA = q0.a(iS);
        int iB = q0.b(iS);
        if (iB == 0) {
            e(b10, iA, e0Var.O());
            return true;
        }
        if (iB == 1) {
            b(b10, iA, e0Var.a());
            return true;
        }
        if (iB == 2) {
            d(b10, iA, e0Var.o());
            return true;
        }
        if (iB != 3) {
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            a(b10, iA, e0Var.x());
            return true;
        }
        B bN = n();
        int iC = q0.c(iA, 4);
        int i11 = i10 + 1;
        if (i11 >= f18182a) {
            throw InvalidProtocolBufferException.i();
        }
        l(bN, e0Var, i11);
        if (iC != e0Var.s()) {
            throw InvalidProtocolBufferException.b();
        }
        c(b10, iA, r(bN));
        return true;
    }

    abstract B n();

    abstract void o(Object obj, B b10);

    abstract void p(Object obj, T t10);

    abstract boolean q(e0 e0Var);

    abstract T r(B b10);

    abstract void s(T t10, r0 r0Var) throws IOException;

    abstract void t(T t10, r0 r0Var) throws IOException;
}
