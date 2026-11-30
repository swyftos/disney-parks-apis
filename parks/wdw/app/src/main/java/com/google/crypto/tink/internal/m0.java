package com.google.crypto.tink.internal;

import com.disney.wdpro.bookingservices.checkout.CheckoutConstants;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: loaded from: classes34.dex */
public final class m0 {
    public static final Charset a = Charset.forName(CheckoutConstants.UTF_8);

    private static final byte a(char c) throws GeneralSecurityException {
        if (c >= '!' && c <= '~') {
            return (byte) c;
        }
        throw new GeneralSecurityException("Not a printable ASCII character: " + c);
    }

    public static final kc0.a b(String str) throws GeneralSecurityException {
        byte[] bArr = new byte[str.length()];
        for (int i = 0; i < str.length(); i++) {
            bArr[i] = a(str.charAt(i));
        }
        return kc0.a.a(bArr);
    }

    public static Integer c() {
        if (d()) {
            return a.a();
        }
        return null;
    }

    public static boolean d() {
        return Objects.equals(System.getProperty("java.vendor"), "The Android Project");
    }

    public static boolean e(byte[] bArr, byte[] bArr2) {
        if (bArr2.length < bArr.length) {
            return false;
        }
        for (int i = 0; i < bArr.length; i++) {
            if (bArr2[i] != bArr[i]) {
                return false;
            }
        }
        return true;
    }

    public static int f() {
        int i = 0;
        while (i == 0) {
            byte[] bArrD = h0.d(4);
            i = (bArrD[3] & 255) | ((bArrD[0] & 255) << 24) | ((bArrD[1] & 255) << 16) | ((bArrD[2] & 255) << 8);
        }
        return i;
    }

    private static final byte g(char c) {
        if (c >= '!' && c <= '~') {
            return (byte) c;
        }
        throw new l0("Not a printable ASCII character: " + c);
    }

    public static final kc0.a h(String str) {
        byte[] bArr = new byte[str.length()];
        for (int i = 0; i < str.length(); i++) {
            bArr[i] = g(str.charAt(i));
        }
        return kc0.a.a(bArr);
    }
}
