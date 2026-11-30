package qb0;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class l0 {
    public static byte[] a(byte[] bArr, byte[] bArr2) {
        if (bArr.length != 32) {
            throw new IllegalArgumentException("The key length in bytes must be 32.");
        }
        long jC = c(bArr, 0, 0) & 67108863;
        int i = 3;
        int i2 = 2;
        long jC2 = c(bArr, 3, 2) & 67108611;
        long jC3 = c(bArr, 6, 4) & 67092735;
        long jC4 = c(bArr, 9, 6) & 66076671;
        long jC5 = c(bArr, 12, 8) & 1048575;
        long j = jC2 * 5;
        long j2 = jC3 * 5;
        long j3 = jC4 * 5;
        long j4 = jC5 * 5;
        byte[] bArr3 = new byte[17];
        long j5 = 0;
        int i3 = 0;
        long j6 = 0;
        long j7 = 0;
        long j8 = 0;
        long j9 = 0;
        while (i3 < bArr2.length) {
            b(bArr3, bArr2, i3);
            long jC6 = j9 + c(bArr3, 0, 0);
            long jC7 = j5 + c(bArr3, i, i2);
            long jC8 = j6 + c(bArr3, 6, 4);
            long jC9 = j7 + c(bArr3, 9, 6);
            long j10 = jC2;
            long jC10 = j8 + (c(bArr3, 12, 8) | ((long) (bArr3[16] << 24)));
            long j11 = (jC6 * jC) + (jC7 * j4) + (jC8 * j3) + (jC9 * j2) + (jC10 * j);
            long j12 = (jC6 * j10) + (jC7 * jC) + (jC8 * j4) + (jC9 * j3) + (jC10 * j2);
            long j13 = (jC6 * jC3) + (jC7 * j10) + (jC8 * jC) + (jC9 * j4) + (jC10 * j3);
            long j14 = (jC6 * jC4) + (jC7 * jC3) + (jC8 * j10) + (jC9 * jC) + (jC10 * j4);
            long j15 = (jC6 * jC5) + (jC7 * jC4) + (jC8 * jC3) + (jC9 * j10) + (jC10 * jC);
            long j16 = j12 + (j11 >> 26);
            long j17 = j13 + (j16 >> 26);
            j6 = j17 & 67108863;
            long j18 = j14 + (j17 >> 26);
            j7 = j18 & 67108863;
            long j19 = j15 + (j18 >> 26);
            j8 = j19 & 67108863;
            long j20 = (j11 & 67108863) + ((j19 >> 26) * 5);
            j9 = j20 & 67108863;
            j5 = (j16 & 67108863) + (j20 >> 26);
            i3 += 16;
            jC2 = j10;
            i = 3;
            i2 = 2;
        }
        long j21 = j6 + (j5 >> 26);
        long j22 = j21 & 67108863;
        long j23 = j7 + (j21 >> 26);
        long j24 = j23 & 67108863;
        long j25 = j8 + (j23 >> 26);
        long j26 = j25 & 67108863;
        long j27 = j9 + ((j25 >> 26) * 5);
        long j28 = j27 & 67108863;
        long j29 = (j5 & 67108863) + (j27 >> 26);
        long j30 = j28 + 5;
        long j31 = j30 & 67108863;
        long j32 = (j30 >> 26) + j29;
        long j33 = j22 + (j32 >> 26);
        long j34 = j24 + (j33 >> 26);
        long j35 = j34 & 67108863;
        long j36 = (j26 + (j34 >> 26)) - 67108864;
        long j37 = j36 >> 63;
        long j38 = j28 & j37;
        long j39 = j29 & j37;
        long j40 = j22 & j37;
        long j41 = j24 & j37;
        long j42 = j26 & j37;
        long j43 = ~j37;
        long j44 = (j32 & 67108863 & j43) | j39;
        long j45 = (j33 & 67108863 & j43) | j40;
        long j46 = (j35 & j43) | j41;
        long j47 = j42 | (j36 & j43);
        long j48 = (j38 | (j31 & j43) | (j44 << 26)) & 4294967295L;
        long j49 = ((j44 >> 6) | (j45 << 20)) & 4294967295L;
        long j50 = ((j45 >> 12) | (j46 << 14)) & 4294967295L;
        long j51 = ((j46 >> 18) | (j47 << 8)) & 4294967295L;
        long jD = j48 + d(bArr, 16);
        long j52 = jD & 4294967295L;
        long jD2 = j49 + d(bArr, 20) + (jD >> 32);
        long j53 = jD2 & 4294967295L;
        long jD3 = j50 + d(bArr, 24) + (jD2 >> 32);
        long j54 = jD3 & 4294967295L;
        long jD4 = (j51 + d(bArr, 28) + (jD3 >> 32)) & 4294967295L;
        byte[] bArr4 = new byte[16];
        e(bArr4, j52, 0);
        e(bArr4, j53, 4);
        e(bArr4, j54, 8);
        e(bArr4, jD4, 12);
        return bArr4;
    }

    private static void b(byte[] bArr, byte[] bArr2, int i) {
        int iMin = Math.min(16, bArr2.length - i);
        System.arraycopy(bArr2, i, bArr, 0, iMin);
        bArr[iMin] = 1;
        if (iMin != 16) {
            Arrays.fill(bArr, iMin + 1, bArr.length, (byte) 0);
        }
    }

    private static long c(byte[] bArr, int i, int i2) {
        return (d(bArr, i) >> i2) & 67108863;
    }

    private static long d(byte[] bArr, int i) {
        return ((long) (((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16))) & 4294967295L;
    }

    private static void e(byte[] bArr, long j, int i) {
        int i2 = 0;
        while (i2 < 4) {
            bArr[i + i2] = (byte) (255 & j);
            i2++;
            j >>= 8;
        }
    }

    public static void f(byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        if (!cc0.h.b(a(bArr, bArr2), bArr3)) {
            throw new GeneralSecurityException("invalid MAC");
        }
    }
}
