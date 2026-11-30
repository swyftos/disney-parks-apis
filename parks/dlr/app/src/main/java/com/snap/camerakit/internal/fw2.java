package com.snap.camerakit.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fw2 implements bd2 {
    public final int a;
    public final int[] b;
    public final long[] c;
    public final long[] d;
    public final long[] e;
    public final long f;

    public fw2(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.b = iArr;
        this.c = jArr;
        this.d = jArr2;
        this.e = jArr3;
        int length = iArr.length;
        this.a = length;
        if (length <= 0) {
            this.f = 0L;
        } else {
            int i = length - 1;
            this.f = jArr2[i] + jArr3[i];
        }
    }

    @Override // com.snap.camerakit.internal.bd2
    public final boolean a() {
        return true;
    }

    @Override // com.snap.camerakit.internal.bd2
    public final zs1 b(long j) {
        int iS = up3.s(this.e, j, true);
        long[] jArr = this.e;
        long j2 = jArr[iS];
        long[] jArr2 = this.c;
        ox2 ox2Var = new ox2(j2, jArr2[iS]);
        if (j2 >= j || iS == this.a - 1) {
            return new zs1(ox2Var, ox2Var);
        }
        int i = iS + 1;
        return new zs1(ox2Var, new ox2(jArr[i], jArr2[i]));
    }

    @Override // com.snap.camerakit.internal.bd2
    public final long c() {
        return this.f;
    }

    public final String toString() {
        return "ChunkIndex(length=" + this.a + ", sizes=" + Arrays.toString(this.b) + ", offsets=" + Arrays.toString(this.c) + ", timeUs=" + Arrays.toString(this.e) + ", durationsUs=" + Arrays.toString(this.d) + ")";
    }
}
