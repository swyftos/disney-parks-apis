package com.snap.camerakit.internal;

import android.util.Pair;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wh implements ki3 {
    public final long[] a;
    public final long[] b;
    public final long c;

    public wh(long j, long[] jArr, long[] jArr2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j == -9223372036854775807L ? up3.e(jArr2[jArr2.length - 1]) : j;
    }

    @Override // com.snap.camerakit.internal.bd2
    public final boolean a() {
        return true;
    }

    @Override // com.snap.camerakit.internal.ki3
    public final long b() {
        return -1L;
    }

    @Override // com.snap.camerakit.internal.bd2
    public final long c() {
        return this.c;
    }

    public static Pair c(long j, long[] jArr, long[] jArr2) {
        int iS = up3.s(jArr, j, true);
        long j2 = jArr[iS];
        long j3 = jArr2[iS];
        int i = iS + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        long j4 = jArr[i];
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((j4 == j2 ? 0.0d : (j - j2) / (j4 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // com.snap.camerakit.internal.ki3
    public final long a(long j) {
        return up3.e(((Long) c(j, this.a, this.b).second).longValue());
    }

    @Override // com.snap.camerakit.internal.bd2
    public final zs1 b(long j) {
        long j2 = this.c;
        int i = up3.a;
        Pair pairC = c(up3.t(Math.max(0L, Math.min(j, j2))), this.b, this.a);
        ox2 ox2Var = new ox2(up3.e(((Long) pairC.first).longValue()), ((Long) pairC.second).longValue());
        return new zs1(ox2Var, ox2Var);
    }
}
