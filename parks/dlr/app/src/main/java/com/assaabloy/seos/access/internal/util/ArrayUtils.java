package com.assaabloy.seos.access.internal.util;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class ArrayUtils {
    private ArrayUtils() {
    }

    public static byte[] copy(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return Arrays.copyOf(bArr, bArr.length);
    }

    public static byte[] copy(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            return null;
        }
        return Arrays.copyOfRange(bArr, i, i2);
    }

    public static byte[][] copy(byte[][] bArr) {
        if (bArr == null) {
            return null;
        }
        return (byte[][]) Arrays.copyOf(bArr, bArr.length);
    }
}
