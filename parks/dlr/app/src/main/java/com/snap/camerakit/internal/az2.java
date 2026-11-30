package com.snap.camerakit.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class az2 extends so2 {
    public static void b(byte[] bArr, byte[] bArr2, int i, int i2, int i3) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = bArr.length;
        }
        vc0.j(bArr, "<this>");
        vc0.j(bArr2, "destination");
        System.arraycopy(bArr, i, bArr2, 0, i2 - i);
    }

    public static byte[] c(byte[] bArr, int i, int i2) {
        vc0.j(bArr, "<this>");
        int length = bArr.length;
        if (i2 <= length) {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i, i2);
            vc0.i(bArrCopyOfRange, "copyOfRange(this, fromIndex, toIndex)");
            return bArrCopyOfRange;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i2 + ") is greater than size (" + length + ").");
    }

    public static byte[] d(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int length2 = bArr2.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, length + length2);
        System.arraycopy(bArr2, 0, bArrCopyOf, length, length2);
        vc0.i(bArrCopyOf, "result");
        return bArrCopyOf;
    }
}
