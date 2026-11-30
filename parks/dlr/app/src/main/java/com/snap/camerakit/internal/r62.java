package com.snap.camerakit.internal;

import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class r62 implements j61 {
    public static final byte[] a = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70};

    @Override // com.snap.camerakit.internal.j61
    public final byte[] a(Object obj) {
        byte[] bytes = ((String) obj).getBytes(ox0.b);
        int i = 0;
        while (i < bytes.length) {
            byte b = bytes[i];
            if (b < 32 || b >= 126 || b == 37) {
                byte[] bArr = new byte[((bytes.length - i) * 3) + i];
                if (i != 0) {
                    System.arraycopy(bytes, 0, bArr, 0, i);
                }
                int i2 = i;
                while (i < bytes.length) {
                    byte b2 = bytes[i];
                    if (b2 < 32 || b2 >= 126 || b2 == 37) {
                        bArr[i2] = 37;
                        byte[] bArr2 = a;
                        bArr[i2 + 1] = bArr2[(b2 >> 4) & 15];
                        bArr[i2 + 2] = bArr2[b2 & 15];
                        i2 += 3;
                    } else {
                        bArr[i2] = b2;
                        i2++;
                    }
                    i++;
                }
                return Arrays.copyOf(bArr, i2);
            }
            i++;
        }
        return bytes;
    }

    @Override // com.snap.camerakit.internal.j61
    public final Object a(byte[] bArr) {
        for (int i = 0; i < bArr.length; i++) {
            byte b = bArr[i];
            if (b < 32 || b >= 126 || (b == 37 && i + 2 < bArr.length)) {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length);
                int i2 = 0;
                while (i2 < bArr.length) {
                    if (bArr[i2] == 37 && i2 + 2 < bArr.length) {
                        try {
                            byteBufferAllocate.put((byte) Integer.parseInt(new String(bArr, i2 + 1, 2, ox0.a), 16));
                            i2 += 3;
                        } catch (NumberFormatException unused) {
                            byteBufferAllocate.put(bArr[i2]);
                            i2++;
                        }
                    }
                    byteBufferAllocate.put(bArr[i2]);
                    i2++;
                }
                return new String(byteBufferAllocate.array(), 0, byteBufferAllocate.position(), ox0.b);
            }
        }
        return new String(bArr, 0);
    }
}
