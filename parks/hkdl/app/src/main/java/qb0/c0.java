package qb0;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class c0 {
    private static final int[] a = h(new byte[]{101, 120, 112, 97, 110, 100, 32, 51, 50, 45, 98, 121, 116, 101, 32, 107});

    static byte[] a(byte[] bArr, byte[] bArr2) {
        return g(b(h(bArr), h(bArr2)));
    }

    static int[] b(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[16];
        e(iArr3, iArr);
        iArr3[12] = iArr2[0];
        iArr3[13] = iArr2[1];
        iArr3[14] = iArr2[2];
        iArr3[15] = iArr2[3];
        f(iArr3);
        iArr3[4] = iArr3[12];
        iArr3[5] = iArr3[13];
        iArr3[6] = iArr3[14];
        iArr3[7] = iArr3[15];
        return Arrays.copyOf(iArr3, 8);
    }

    static void c(int[] iArr, int i, int i2, int i3, int i4) {
        int i5 = iArr[i] + iArr[i2];
        iArr[i] = i5;
        int iD = d(i5 ^ iArr[i4], 16);
        iArr[i4] = iD;
        int i6 = iArr[i3] + iD;
        iArr[i3] = i6;
        int iD2 = d(iArr[i2] ^ i6, 12);
        iArr[i2] = iD2;
        int i7 = iArr[i] + iD2;
        iArr[i] = i7;
        int iD3 = d(iArr[i4] ^ i7, 8);
        iArr[i4] = iD3;
        int i8 = iArr[i3] + iD3;
        iArr[i3] = i8;
        iArr[i2] = d(iArr[i2] ^ i8, 7);
    }

    private static int d(int i, int i2) {
        return (i >>> (-i2)) | (i << i2);
    }

    static void e(int[] iArr, int[] iArr2) {
        int[] iArr3 = a;
        System.arraycopy(iArr3, 0, iArr, 0, iArr3.length);
        System.arraycopy(iArr2, 0, iArr, iArr3.length, 8);
    }

    static void f(int[] iArr) {
        for (int i = 0; i < 10; i++) {
            c(iArr, 0, 4, 8, 12);
            c(iArr, 1, 5, 9, 13);
            c(iArr, 2, 6, 10, 14);
            c(iArr, 3, 7, 11, 15);
            c(iArr, 0, 5, 10, 15);
            c(iArr, 1, 6, 11, 12);
            c(iArr, 2, 7, 8, 13);
            c(iArr, 3, 4, 9, 14);
        }
    }

    static byte[] g(int[] iArr) {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(iArr.length * 4).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asIntBuffer().put(iArr);
        return byteBufferOrder.array();
    }

    static int[] h(byte[] bArr) {
        if (bArr.length % 4 != 0) {
            throw new IllegalArgumentException("invalid input length");
        }
        IntBuffer intBufferAsIntBuffer = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer();
        int[] iArr = new int[intBufferAsIntBuffer.remaining()];
        intBufferAsIntBuffer.get(iArr);
        return iArr;
    }
}
