package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.j1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC3014j1 extends T0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Logger f29145b = Logger.getLogger(AbstractC3014j1.class.getName());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f29146c = I2.C();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f29147d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    C3019k1 f29148a;

    private AbstractC3014j1() {
        throw null;
    }

    @Deprecated
    static int B(int i10, InterfaceC2995f2 interfaceC2995f2, InterfaceC3045p2 interfaceC3045p2) {
        int iC = c(i10 << 3);
        return iC + iC + ((M0) interfaceC2995f2).c(interfaceC3045p2);
    }

    public static int C(InterfaceC2995f2 interfaceC2995f2) {
        int i10 = interfaceC2995f2.i();
        return c(i10) + i10;
    }

    static int a(InterfaceC2995f2 interfaceC2995f2, InterfaceC3045p2 interfaceC3045p2) {
        int iC = ((M0) interfaceC2995f2).c(interfaceC3045p2);
        return c(iC) + iC;
    }

    public static int b(String str) {
        int length;
        try {
            length = L2.c(str);
        } catch (K2 unused) {
            length = str.getBytes(J1.f28799a).length;
        }
        return c(length) + length;
    }

    public static int c(int i10) {
        return (352 - (Integer.numberOfLeadingZeros(i10) * 9)) >>> 6;
    }

    public static int d(long j10) {
        return (640 - (Long.numberOfLeadingZeros(j10) * 9)) >>> 6;
    }

    public abstract void A(long j10) throws IOException;

    public final void e() {
        if (h() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    final void f(String str, K2 k10) throws IOException {
        f29145b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) k10);
        byte[] bytes = str.getBytes(J1.f28799a);
        try {
            int length = bytes.length;
            y(length);
            r(bytes, 0, length);
        } catch (IndexOutOfBoundsException e10) {
            throw new zzen(e10);
        }
    }

    public abstract int h();

    public abstract void i(byte b10) throws IOException;

    public abstract void j(int i10, boolean z10) throws IOException;

    public abstract void k(int i10, AbstractC2984d1 abstractC2984d1) throws IOException;

    public abstract void l(int i10, int i11) throws IOException;

    public abstract void m(int i10) throws IOException;

    public abstract void n(int i10, long j10) throws IOException;

    public abstract void o(long j10) throws IOException;

    public abstract void p(int i10, int i11) throws IOException;

    public abstract void q(int i10) throws IOException;

    public abstract void r(byte[] bArr, int i10, int i11) throws IOException;

    abstract void s(int i10, InterfaceC2995f2 interfaceC2995f2, InterfaceC3045p2 interfaceC3045p2) throws IOException;

    public abstract void t(int i10, InterfaceC2995f2 interfaceC2995f2) throws IOException;

    public abstract void u(int i10, AbstractC2984d1 abstractC2984d1) throws IOException;

    public abstract void v(int i10, String str) throws IOException;

    public abstract void w(int i10, int i11) throws IOException;

    public abstract void x(int i10, int i11) throws IOException;

    public abstract void y(int i10) throws IOException;

    public abstract void z(int i10, long j10) throws IOException;

    /* synthetic */ AbstractC3014j1(C3009i1 c3009i1) {
    }
}
