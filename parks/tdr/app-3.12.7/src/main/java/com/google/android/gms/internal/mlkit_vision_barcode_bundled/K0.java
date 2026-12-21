package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class K0 extends C2938u0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Logger f27789b = Logger.getLogger(K0.class.getName());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f27790c = C2945v2.C();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    L0 f27791a;

    private K0() {
        throw null;
    }

    public static int A(I1 i10) {
        int iP = i10.p();
        return a(iP) + iP;
    }

    static int B(I1 i10, InterfaceC2846b2 interfaceC2846b2) {
        int iA = ((AbstractC2904n0) i10).a(interfaceC2846b2);
        return a(iA) + iA;
    }

    public static int C(String str) {
        int length;
        try {
            length = B2.e(str);
        } catch (A2 unused) {
            length = str.getBytes(C2900m1.f28629a).length;
        }
        return a(length) + length;
    }

    public static int a(int i10) {
        return (352 - (Integer.numberOfLeadingZeros(i10) * 9)) >>> 6;
    }

    public static int b(long j10) {
        return (640 - (Long.numberOfLeadingZeros(j10) * 9)) >>> 6;
    }

    @Deprecated
    static int z(int i10, I1 i11, InterfaceC2846b2 interfaceC2846b2) {
        int iA = a(i10 << 3);
        return iA + iA + ((AbstractC2904n0) i11).a(interfaceC2846b2);
    }

    public final void c() {
        if (f() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    final void d(String str, A2 a10) throws IOException {
        f27789b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) a10);
        byte[] bytes = str.getBytes(C2900m1.f28629a);
        try {
            int length = bytes.length;
            w(length);
            p(bytes, 0, length);
        } catch (IndexOutOfBoundsException e10) {
            throw new zzdl(e10);
        }
    }

    public abstract int f();

    public abstract void g(byte b10) throws IOException;

    public abstract void h(int i10, boolean z10) throws IOException;

    public abstract void i(int i10, D0 d10) throws IOException;

    public abstract void j(int i10, int i11) throws IOException;

    public abstract void k(int i10) throws IOException;

    public abstract void l(int i10, long j10) throws IOException;

    public abstract void m(long j10) throws IOException;

    public abstract void n(int i10, int i11) throws IOException;

    public abstract void o(int i10) throws IOException;

    public abstract void p(byte[] bArr, int i10, int i11) throws IOException;

    abstract void q(int i10, I1 i11, InterfaceC2846b2 interfaceC2846b2) throws IOException;

    public abstract void r(int i10, I1 i11) throws IOException;

    public abstract void s(int i10, D0 d10) throws IOException;

    public abstract void t(int i10, String str) throws IOException;

    public abstract void u(int i10, int i11) throws IOException;

    public abstract void v(int i10, int i11) throws IOException;

    public abstract void w(int i10) throws IOException;

    public abstract void x(int i10, long j10) throws IOException;

    public abstract void y(long j10) throws IOException;

    /* synthetic */ K0(J0 j10) {
    }
}
