package com.snap.camerakit.internal;

import kotlin.UByte;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class zs2 {
    public static final char[] a = "0123456789abcdef".toCharArray();

    public final boolean equals(Object obj) {
        boolean z;
        if (obj instanceof zs2) {
            oi2 oi2Var = (oi2) this;
            byte[] bArr = oi2Var.b;
            int length = bArr.length * 8;
            oi2 oi2Var2 = (oi2) ((zs2) obj);
            byte[] bArr2 = oi2Var2.b;
            if (length == bArr2.length * 8) {
                if (bArr.length == bArr2.length) {
                    int i = 0;
                    z = true;
                    while (true) {
                        byte[] bArr3 = oi2Var.b;
                        if (i >= bArr3.length) {
                            break;
                        }
                        z &= bArr3[i] == oi2Var2.b[i];
                        i++;
                    }
                } else {
                    z = false;
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        byte[] bArr = ((oi2) this).b;
        if (bArr.length * 8 >= 32) {
            boolean z = bArr.length >= 4;
            int length = bArr.length;
            if (z) {
                return ((bArr[3] & UByte.MAX_VALUE) << 24) | (bArr[0] & UByte.MAX_VALUE) | ((bArr[1] & UByte.MAX_VALUE) << 8) | ((bArr[2] & UByte.MAX_VALUE) << 16);
            }
            throw new IllegalStateException(yv3.a("HashCode#asInt() requires >= 4 bytes (it only has %s bytes).", Integer.valueOf(length)));
        }
        int i = bArr[0] & UByte.MAX_VALUE;
        for (int i2 = 1; i2 < bArr.length; i2++) {
            i |= (bArr[i2] & UByte.MAX_VALUE) << (i2 * 8);
        }
        return i;
    }

    public final String toString() {
        byte[] bArr = ((oi2) this).b;
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            char[] cArr = a;
            sb.append(cArr[(b >> 4) & 15]);
            sb.append(cArr[b & 15]);
        }
        return sb.toString();
    }
}
