package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC0984q3 extends Y2 {
    private static final Logger b = Logger.getLogger(AbstractC0984q3.class.getName());
    private static final boolean c = Z4.C();
    C0990r3 a;

    private AbstractC0984q3() {
    }

    public static int A(S3 s3) {
        int iA = s3.a();
        return a(iA) + iA;
    }

    static int B(InterfaceC0964n4 interfaceC0964n4, InterfaceC1040y4 interfaceC1040y4) {
        S2 s2 = (S2) interfaceC0964n4;
        int iA = s2.a();
        if (iA == -1) {
            iA = interfaceC1040y4.c(s2);
            s2.h(iA);
        }
        return a(iA) + iA;
    }

    public static int C(String str) {
        int length;
        try {
            length = C0902f5.c(str);
        } catch (C0894e5 unused) {
            length = str.getBytes(Q3.b).length;
        }
        return a(length) + length;
    }

    public static int D(int i) {
        return a(i << 3);
    }

    public static int a(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public static int b(long j) {
        int i;
        if (((-128) & j) == 0) {
            return 1;
        }
        if (j < 0) {
            return 10;
        }
        if (((-34359738368L) & j) != 0) {
            j >>>= 28;
            i = 6;
        } else {
            i = 2;
        }
        if (((-2097152) & j) != 0) {
            i += 2;
            j >>>= 14;
        }
        return (j & (-16384)) != 0 ? i + 1 : i;
    }

    public static AbstractC0984q3 c(byte[] bArr) {
        return new C0970o3(bArr, 0, bArr.length);
    }

    public static int x(AbstractC0932j3 abstractC0932j3) {
        int iG = abstractC0932j3.g();
        return a(iG) + iG;
    }

    @Deprecated
    static int y(int i, InterfaceC0964n4 interfaceC0964n4, InterfaceC1040y4 interfaceC1040y4) {
        int iA = a(i << 3);
        int i2 = iA + iA;
        S2 s2 = (S2) interfaceC0964n4;
        int iA2 = s2.a();
        if (iA2 == -1) {
            iA2 = interfaceC1040y4.c(s2);
            s2.h(iA2);
        }
        return i2 + iA2;
    }

    public static int z(int i) {
        if (i >= 0) {
            return a(i);
        }
        return 10;
    }

    public final void d() {
        if (g() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    final void e(String str, C0894e5 c0894e5) throws IOException {
        b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) c0894e5);
        byte[] bytes = str.getBytes(Q3.b);
        try {
            int length = bytes.length;
            u(length);
            q(bytes, 0, length);
        } catch (IndexOutOfBoundsException e) {
            throw new zzjj(e);
        }
    }

    public abstract int g();

    public abstract void h(byte b2) throws IOException;

    public abstract void i(int i, boolean z) throws IOException;

    public abstract void j(int i, AbstractC0932j3 abstractC0932j3) throws IOException;

    public abstract void k(int i, int i2) throws IOException;

    public abstract void l(int i) throws IOException;

    public abstract void m(int i, long j) throws IOException;

    public abstract void n(long j) throws IOException;

    public abstract void o(int i, int i2) throws IOException;

    public abstract void p(int i) throws IOException;

    public abstract void q(byte[] bArr, int i, int i2) throws IOException;

    public abstract void r(int i, String str) throws IOException;

    public abstract void s(int i, int i2) throws IOException;

    public abstract void t(int i, int i2) throws IOException;

    public abstract void u(int i) throws IOException;

    public abstract void v(int i, long j) throws IOException;

    public abstract void w(long j) throws IOException;

    /* synthetic */ AbstractC0984q3(C0977p3 c0977p3) {
    }
}
