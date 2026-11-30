package com.e.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public class g {
    public static void d(byte[] bArr, byte b, long j) {
        for (int i = 0; i < bArr.length; i++) {
            if (((1 << i) & j) != 0) {
                bArr[i] = (byte) (bArr[i] ^ b);
            }
        }
    }
}
