package com.snap.camerakit.internal;

import kotlin.UByte;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sd {
    public byte[] a;
    public long[][] b;

    public final void a(byte[] bArr) {
        long[] jArr = this.b[bArr[15] & UByte.MAX_VALUE];
        long j = jArr[0];
        long j2 = jArr[1];
        for (int i = 14; i >= 0; i--) {
            long[] jArr2 = this.b[bArr[i] & UByte.MAX_VALUE];
            long j3 = j2 << 56;
            j2 = ((j2 >>> 8) | (j << 56)) ^ jArr2[1];
            j = (((((j >>> 8) ^ jArr2[0]) ^ j3) ^ (j3 >>> 1)) ^ (j3 >>> 2)) ^ (j3 >>> 7);
        }
        am5.b(j, bArr, 0);
        am5.b(j2, bArr, 8);
    }
}
