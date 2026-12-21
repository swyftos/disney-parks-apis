package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC2773q3 extends Y2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Logger f27571b = Logger.getLogger(AbstractC2773q3.class.getName());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f27572c = Z4.C();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    C2779r3 f27573a;

    private AbstractC2773q3() {
    }

    public static int A(S3 s10) {
        int iA = s10.a();
        return a(iA) + iA;
    }

    static int B(InterfaceC2753n4 interfaceC2753n4, InterfaceC2829y4 interfaceC2829y4) {
        S2 s10 = (S2) interfaceC2753n4;
        int iA = s10.a();
        if (iA == -1) {
            iA = interfaceC2829y4.c(s10);
            s10.h(iA);
        }
        return a(iA) + iA;
    }

    public static int C(String str) {
        int length;
        try {
            length = C2691f5.c(str);
        } catch (C2683e5 unused) {
            length = str.getBytes(Q3.f27249b).length;
        }
        return a(length) + length;
    }

    public static int D(int i10) {
        return a(i10 << 3);
    }

    public static int a(int i10) {
        if ((i10 & (-128)) == 0) {
            return 1;
        }
        if ((i10 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i10) == 0) {
            return 3;
        }
        return (i10 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int b(long j10) {
        int i10;
        if (((-128) & j10) == 0) {
            return 1;
        }
        if (j10 < 0) {
            return 10;
        }
        if (((-34359738368L) & j10) != 0) {
            j10 >>>= 28;
            i10 = 6;
        } else {
            i10 = 2;
        }
        if (((-2097152) & j10) != 0) {
            i10 += 2;
            j10 >>>= 14;
        }
        return (j10 & (-16384)) != 0 ? i10 + 1 : i10;
    }

    public static AbstractC2773q3 c(byte[] bArr) {
        return new C2759o3(bArr, 0, bArr.length);
    }

    public static int x(AbstractC2721j3 abstractC2721j3) {
        int iG = abstractC2721j3.g();
        return a(iG) + iG;
    }

    @Deprecated
    static int y(int i10, InterfaceC2753n4 interfaceC2753n4, InterfaceC2829y4 interfaceC2829y4) {
        int iA = a(i10 << 3);
        int i11 = iA + iA;
        S2 s10 = (S2) interfaceC2753n4;
        int iA2 = s10.a();
        if (iA2 == -1) {
            iA2 = interfaceC2829y4.c(s10);
            s10.h(iA2);
        }
        return i11 + iA2;
    }

    public static int z(int i10) {
        if (i10 >= 0) {
            return a(i10);
        }
        return 10;
    }

    public final void d() {
        if (g() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    final void e(String str, C2683e5 c2683e5) throws IOException {
        f27571b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) c2683e5);
        byte[] bytes = str.getBytes(Q3.f27249b);
        try {
            int length = bytes.length;
            u(length);
            q(bytes, 0, length);
        } catch (IndexOutOfBoundsException e10) {
            throw new zzjj(e10);
        }
    }

    public abstract int g();

    public abstract void h(byte b10) throws IOException;

    public abstract void i(int i10, boolean z10) throws IOException;

    public abstract void j(int i10, AbstractC2721j3 abstractC2721j3) throws IOException;

    public abstract void k(int i10, int i11) throws IOException;

    public abstract void l(int i10) throws IOException;

    public abstract void m(int i10, long j10) throws IOException;

    public abstract void n(long j10) throws IOException;

    public abstract void o(int i10, int i11) throws IOException;

    public abstract void p(int i10) throws IOException;

    public abstract void q(byte[] bArr, int i10, int i11) throws IOException;

    public abstract void r(int i10, String str) throws IOException;

    public abstract void s(int i10, int i11) throws IOException;

    public abstract void t(int i10, int i11) throws IOException;

    public abstract void u(int i10) throws IOException;

    public abstract void v(int i10, long j10) throws IOException;

    public abstract void w(long j10) throws IOException;

    /* synthetic */ AbstractC2773q3(C2766p3 c2766p3) {
    }
}
