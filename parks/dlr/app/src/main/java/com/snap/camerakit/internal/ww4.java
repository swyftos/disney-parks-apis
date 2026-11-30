package com.snap.camerakit.internal;

import java.io.EOFException;
import java.io.InterruptedIOException;
import kotlin.UByte;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ww4 {
    public static final long[] d = {128, 64, 32, 16, 8, 4, 2, 1};
    public final byte[] a = new byte[8];
    public int b;
    public int c;

    public static long b(byte[] bArr, int i, boolean z) {
        long j = ((long) bArr[0]) & 255;
        if (z) {
            j &= ~d[i - 1];
        }
        for (int i2 = 1; i2 < i; i2++) {
            j = (j << 8) | (((long) bArr[i2]) & 255);
        }
        return j;
    }

    public final long a(fj5 fj5Var, boolean z, boolean z2, int i) throws EOFException, InterruptedIOException {
        int i2;
        if (this.b == 0) {
            if (!((h23) fj5Var).i(this.a, 0, 1, z)) {
                return -1L;
            }
            int i3 = this.a[0] & UByte.MAX_VALUE;
            int i4 = 0;
            while (true) {
                long[] jArr = d;
                if (i4 >= 8) {
                    i2 = -1;
                    break;
                }
                if ((jArr[i4] & ((long) i3)) != 0) {
                    i2 = i4 + 1;
                    break;
                }
                i4++;
            }
            this.c = i2;
            if (i2 == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.b = 1;
        }
        int i5 = this.c;
        if (i5 > i) {
            this.b = 0;
            return -2L;
        }
        if (i5 != 1) {
            ((h23) fj5Var).i(this.a, 1, i5 - 1, false);
        }
        this.b = 0;
        return b(this.a, this.c, z2);
    }
}
