package com.snap.camerakit.internal;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class uu0 {
    public static final /* synthetic */ int a = 0;

    static {
        new gk0();
    }

    public static byte[] a(InputStream inputStream) throws IOException {
        inputStream.getClass();
        ArrayDeque arrayDeque = new ArrayDeque(20);
        int i = ConstantsKt.DEFAULT_BUFFER_SIZE;
        int i2 = 0;
        while (i2 < 2147483639) {
            int iMin = Math.min(i, 2147483639 - i2);
            byte[] bArr = new byte[iMin];
            arrayDeque.add(bArr);
            int i3 = 0;
            while (i3 < iMin) {
                int i4 = inputStream.read(bArr, i3, iMin - i3);
                if (i4 == -1) {
                    byte[] bArr2 = new byte[i2];
                    int i5 = i2;
                    while (i5 > 0) {
                        byte[] bArr3 = (byte[]) arrayDeque.removeFirst();
                        int iMin2 = Math.min(i5, bArr3.length);
                        System.arraycopy(bArr3, 0, bArr2, i2 - i5, iMin2);
                        i5 -= iMin2;
                    }
                    return bArr2;
                }
                i3 += i4;
                i2 += i4;
            }
            long j = ((long) i) * ((long) 2);
            if (j > 2147483647L) {
                i = IntCompanionObject.MAX_VALUE;
            } else {
                i = j < -2147483648L ? IntCompanionObject.MIN_VALUE : (int) j;
            }
        }
        if (inputStream.read() != -1) {
            throw new OutOfMemoryError("input is too large to fit in a byte array");
        }
        byte[] bArr4 = new byte[2147483639];
        int i6 = 2147483639;
        while (i6 > 0) {
            byte[] bArr5 = (byte[]) arrayDeque.removeFirst();
            int iMin3 = Math.min(i6, bArr5.length);
            System.arraycopy(bArr5, 0, bArr4, 2147483639 - i6, iMin3);
            i6 -= iMin3;
        }
        return bArr4;
    }
}
