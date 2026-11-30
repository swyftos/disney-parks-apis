package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class r50 implements bd2 {
    public final bq0 a;
    public final long b;

    public r50(bq0 bq0Var, long j) {
        this.a = bq0Var;
        this.b = j;
    }

    @Override // com.snap.camerakit.internal.bd2
    public final boolean a() {
        return true;
    }

    @Override // com.snap.camerakit.internal.bd2
    public final zs1 b(long j) {
        bq0 bq0Var = this.a;
        of0 of0Var = bq0Var.k;
        if (of0Var == null) {
            throw new IllegalStateException();
        }
        long[] jArr = of0Var.a;
        long[] jArr2 = of0Var.b;
        int iS = up3.s(jArr, bq0Var.a(j), false);
        long j2 = iS == -1 ? 0L : jArr[iS];
        long j3 = iS != -1 ? jArr2[iS] : 0L;
        long j4 = this.a.e;
        long j5 = (j2 * 1000000) / j4;
        long j6 = this.b;
        ox2 ox2Var = new ox2(j5, j3 + j6);
        if (j5 == j || iS == jArr.length - 1) {
            return new zs1(ox2Var, ox2Var);
        }
        int i = iS + 1;
        return new zs1(ox2Var, new ox2((jArr[i] * 1000000) / j4, j6 + jArr2[i]));
    }

    @Override // com.snap.camerakit.internal.bd2
    public final long c() {
        bq0 bq0Var = this.a;
        long j = bq0Var.j;
        if (j == 0) {
            return -9223372036854775807L;
        }
        return (j * 1000000) / ((long) bq0Var.e);
    }
}
