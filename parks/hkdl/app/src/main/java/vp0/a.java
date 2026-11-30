package vp0;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.util.Arrays;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class a {
    public static final byte[] a = new byte[0];

    public static int a(int i) {
        if (i <= 268435455 && i >= 0) {
            return i * 8;
        }
        throw new j("Invalid byte length (" + i + ") for converting to bit length");
    }

    public static int b(byte[] bArr) {
        return a(bArr.length);
    }

    public static int c(int i) {
        return i / 8;
    }

    public static byte[] d(byte[]... bArr) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            for (byte[] bArr2 : bArr) {
                byteArrayOutputStream.write(bArr2);
            }
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            throw new IllegalStateException("IOEx from ByteArrayOutputStream?!", e);
        }
    }

    public static int[] e(byte[] bArr) {
        int[] iArr = new int[bArr.length];
        for (int i = 0; i < bArr.length; i++) {
            iArr[i] = h(bArr[i]);
        }
        return iArr;
    }

    public static byte[] f(int i) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.putInt(i);
        return byteBufferAllocate.array();
    }

    public static byte[] g(long j) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.putLong(j);
        return byteBufferAllocate.array();
    }

    public static int h(byte b) {
        return b >= 0 ? b : 256 - (~(b - 1));
    }

    public static byte[] i(byte[] bArr) {
        return n(bArr, 0, bArr.length / 2);
    }

    public static byte[] j(int i) {
        return k(i, null);
    }

    public static byte[] k(int i, SecureRandom secureRandom) {
        if (secureRandom == null) {
            secureRandom = new SecureRandom();
        }
        byte[] bArr = new byte[i];
        secureRandom.nextBytes(bArr);
        return bArr;
    }

    public static byte[] l(byte[] bArr) {
        int length = bArr.length / 2;
        return n(bArr, length, length);
    }

    public static boolean m(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            bArr = a;
        }
        if (bArr2 == null) {
            bArr2 = a;
        }
        int iMin = Math.min(bArr.length, bArr2.length);
        int iMax = Math.max(bArr.length, bArr2.length);
        int i = 0;
        for (int i2 = 0; i2 < iMin; i2++) {
            i |= bArr[i2] ^ bArr2[i2];
        }
        return i == 0 && iMin == iMax;
    }

    public static byte[] n(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    public static String o(byte[] bArr) {
        String strE = new fp0.b().e(bArr);
        int[] iArrE = e(bArr);
        return Arrays.toString(iArrE) + "(" + iArrE.length + "bytes/" + a(iArrE.length) + "bits) | base64url encoded: " + strE;
    }
}
