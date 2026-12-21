package com.google.android.gms.internal.play_billing;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class J1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Charset f28799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f28800b;

    static {
        Charset.forName("US-ASCII");
        f28799a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f28800b = bArr;
        ByteBuffer.wrap(bArr);
        int i10 = C2999g1.f29113a;
        try {
            new C2989e1(bArr, 0, 0, false, null).c(0);
        } catch (zzfq e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static int a(boolean z10) {
        return z10 ? 1231 : 1237;
    }

    static int b(int i10, byte[] bArr, int i11, int i12) {
        for (int i13 = 0; i13 < i12; i13++) {
            i10 = (i10 * 31) + bArr[i13];
        }
        return i10;
    }

    static Object c(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("messageType");
    }

    static boolean d(InterfaceC2995f2 interfaceC2995f2) {
        if (interfaceC2995f2 instanceof N0) {
            throw null;
        }
        return false;
    }
}
