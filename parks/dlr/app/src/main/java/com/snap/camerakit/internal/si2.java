package com.snap.camerakit.internal;

import com.venuenext.vnlocationservice.Analytics;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class si2 {
    public static yn3 a(String str) {
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Unexpected hex string: ".concat(str).toString());
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) (br0.a(str.charAt(i2 + 1)) + (br0.a(str.charAt(i2)) << 4));
        }
        return new yn3(bArr);
    }

    public static yn3 b(byte... bArr) {
        vc0.j(bArr, Analytics.DataStore.COLUMN);
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        vc0.i(bArrCopyOf, "copyOf(this, size)");
        return new yn3(bArrCopyOf);
    }

    public static yn3 c(String str) {
        vc0.j(str, "<this>");
        yn3 yn3Var = new yn3(by0.b(str));
        yn3Var.c = str;
        return yn3Var;
    }

    public static yn3 d(byte[] bArr) {
        yn3 yn3Var = yn3.d;
        int length = bArr.length;
        ya1.a(bArr.length, 0, length);
        return new yn3(az2.c(bArr, 0, length));
    }
}
