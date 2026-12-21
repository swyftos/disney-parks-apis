package com.google.android.gms.internal.measurement;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class Q3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Charset f27248a = Charset.forName("US-ASCII");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Charset f27249b = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Charset f27250c = Charset.forName("ISO-8859-1");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f27251d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ByteBuffer f27252e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C2752n3 f27253f;

    static {
        byte[] bArr = new byte[0];
        f27251d = bArr;
        f27252e = ByteBuffer.wrap(bArr);
        int i10 = C2752n3.f27537a;
        C2737l3 c2737l3 = new C2737l3(bArr, 0, 0, false, null);
        try {
            c2737l3.c(0);
            f27253f = c2737l3;
        } catch (zzko e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static int a(boolean z10) {
        return z10 ? 1231 : 1237;
    }

    public static int b(byte[] bArr) {
        int length = bArr.length;
        int iD = d(length, bArr, 0, length);
        if (iD == 0) {
            return 1;
        }
        return iD;
    }

    public static int c(long j10) {
        return (int) (j10 ^ (j10 >>> 32));
    }

    static int d(int i10, byte[] bArr, int i11, int i12) {
        for (int i13 = 0; i13 < i12; i13++) {
            i10 = (i10 * 31) + bArr[i13];
        }
        return i10;
    }

    static Object e(Object obj) {
        obj.getClass();
        return obj;
    }

    static Object f(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    static Object g(Object obj, Object obj2) {
        return ((InterfaceC2753n4) obj).d().T((InterfaceC2753n4) obj2).K();
    }

    public static String h(byte[] bArr) {
        return new String(bArr, f27249b);
    }

    public static boolean i(byte[] bArr) {
        return C2691f5.e(bArr);
    }
}
