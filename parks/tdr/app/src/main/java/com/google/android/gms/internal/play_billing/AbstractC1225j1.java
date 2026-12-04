package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.j1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC1225j1 extends T0 {
    private static final Logger b = Logger.getLogger(AbstractC1225j1.class.getName());
    private static final boolean c = I2.C();
    public static final /* synthetic */ int d = 0;
    C1230k1 a;

    private AbstractC1225j1() {
        throw null;
    }

    @Deprecated
    static int B(int i, InterfaceC1206f2 interfaceC1206f2, InterfaceC1256p2 interfaceC1256p2) {
        int iC = c(i << 3);
        return iC + iC + ((M0) interfaceC1206f2).c(interfaceC1256p2);
    }

    public static int C(InterfaceC1206f2 interfaceC1206f2) {
        int i = interfaceC1206f2.i();
        return c(i) + i;
    }

    static int a(InterfaceC1206f2 interfaceC1206f2, InterfaceC1256p2 interfaceC1256p2) {
        int iC = ((M0) interfaceC1206f2).c(interfaceC1256p2);
        return c(iC) + iC;
    }

    public static int b(String str) {
        int length;
        try {
            length = L2.c(str);
        } catch (K2 unused) {
            length = str.getBytes(J1.a).length;
        }
        return c(length) + length;
    }

    public static int c(int i) {
        return (352 - (Integer.numberOfLeadingZeros(i) * 9)) >>> 6;
    }

    public static int d(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    public abstract void A(long j) throws IOException;

    public final void e() {
        if (h() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    final void f(String str, K2 k2) throws IOException {
        b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) k2);
        byte[] bytes = str.getBytes(J1.a);
        try {
            int length = bytes.length;
            y(length);
            r(bytes, 0, length);
        } catch (IndexOutOfBoundsException e) {
            throw new zzen(e);
        }
    }

    public abstract int h();

    public abstract void i(byte b2) throws IOException;

    public abstract void j(int i, boolean z) throws IOException;

    public abstract void k(int i, AbstractC1195d1 abstractC1195d1) throws IOException;

    public abstract void l(int i, int i2) throws IOException;

    public abstract void m(int i) throws IOException;

    public abstract void n(int i, long j) throws IOException;

    public abstract void o(long j) throws IOException;

    public abstract void p(int i, int i2) throws IOException;

    public abstract void q(int i) throws IOException;

    public abstract void r(byte[] bArr, int i, int i2) throws IOException;

    abstract void s(int i, InterfaceC1206f2 interfaceC1206f2, InterfaceC1256p2 interfaceC1256p2) throws IOException;

    public abstract void t(int i, InterfaceC1206f2 interfaceC1206f2) throws IOException;

    public abstract void u(int i, AbstractC1195d1 abstractC1195d1) throws IOException;

    public abstract void v(int i, String str) throws IOException;

    public abstract void w(int i, int i2) throws IOException;

    public abstract void x(int i, int i2) throws IOException;

    public abstract void y(int i) throws IOException;

    public abstract void z(int i, long j) throws IOException;

    /* synthetic */ AbstractC1225j1(C1220i1 c1220i1) {
    }
}
