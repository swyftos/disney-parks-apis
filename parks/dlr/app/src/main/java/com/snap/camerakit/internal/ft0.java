package com.snap.camerakit.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ft0 {
    public int a;
    public long[] b = new long[32];

    public final long a(int i) {
        if (i >= 0 && i < this.a) {
            return this.b[i];
        }
        StringBuilder sbA = k71.a("Invalid index ", i, ", size is ");
        sbA.append(this.a);
        throw new IndexOutOfBoundsException(sbA.toString());
    }

    public final void b(long j) {
        int i = this.a;
        long[] jArr = this.b;
        if (i == jArr.length) {
            this.b = Arrays.copyOf(jArr, i * 2);
        }
        long[] jArr2 = this.b;
        int i2 = this.a;
        this.a = i2 + 1;
        jArr2[i2] = j;
    }
}
