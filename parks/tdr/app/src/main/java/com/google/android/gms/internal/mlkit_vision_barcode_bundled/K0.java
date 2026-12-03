package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class K0 extends C1149u0 {
    private static final Logger b = Logger.getLogger(K0.class.getName());
    private static final boolean c = C1156v2.C();
    L0 a;

    private K0() {
        throw null;
    }

    public static int A(I1 i1) {
        int iP = i1.p();
        return a(iP) + iP;
    }

    static int B(I1 i1, InterfaceC1057b2 interfaceC1057b2) {
        int iA = ((AbstractC1115n0) i1).a(interfaceC1057b2);
        return a(iA) + iA;
    }

    public static int C(String str) {
        int length;
        try {
            length = B2.e(str);
        } catch (A2 unused) {
            length = str.getBytes(C1111m1.a).length;
        }
        return a(length) + length;
    }

    public static int a(int i) {
        return (352 - (Integer.numberOfLeadingZeros(i) * 9)) >>> 6;
    }

    public static int b(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    @Deprecated
    static int z(int i, I1 i1, InterfaceC1057b2 interfaceC1057b2) {
        int iA = a(i << 3);
        return iA + iA + ((AbstractC1115n0) i1).a(interfaceC1057b2);
    }

    public final void c() {
        if (f() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    final void d(String str, A2 a2) throws IOException {
        b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) a2);
        byte[] bytes = str.getBytes(C1111m1.a);
        try {
            int length = bytes.length;
            w(length);
            p(bytes, 0, length);
        } catch (IndexOutOfBoundsException e) {
            throw new zzdl(e);
        }
    }

    public abstract int f();

    public abstract void g(byte b2) throws IOException;

    public abstract void h(int i, boolean z) throws IOException;

    public abstract void i(int i, D0 d0) throws IOException;

    public abstract void j(int i, int i2) throws IOException;

    public abstract void k(int i) throws IOException;

    public abstract void l(int i, long j) throws IOException;

    public abstract void m(long j) throws IOException;

    public abstract void n(int i, int i2) throws IOException;

    public abstract void o(int i) throws IOException;

    public abstract void p(byte[] bArr, int i, int i2) throws IOException;

    abstract void q(int i, I1 i1, InterfaceC1057b2 interfaceC1057b2) throws IOException;

    public abstract void r(int i, I1 i1) throws IOException;

    public abstract void s(int i, D0 d0) throws IOException;

    public abstract void t(int i, String str) throws IOException;

    public abstract void u(int i, int i2) throws IOException;

    public abstract void v(int i, int i2) throws IOException;

    public abstract void w(int i) throws IOException;

    public abstract void x(int i, long j) throws IOException;

    public abstract void y(long j) throws IOException;

    /* synthetic */ K0(J0 j0) {
    }
}
