package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class md0 implements ki3 {
    public final long a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;
    public final long[] f;

    public md0(long j, int i, long j2, long j3, long[] jArr) {
        this.a = j;
        this.b = i;
        this.c = j2;
        this.f = jArr;
        this.d = j3;
        this.e = j3 != -1 ? j + j3 : -1L;
    }

    @Override // com.snap.camerakit.internal.bd2
    public final boolean a() {
        return this.f != null;
    }

    @Override // com.snap.camerakit.internal.bd2
    public final zs1 b(long j) {
        if (!a()) {
            ox2 ox2Var = new ox2(0L, this.a + ((long) this.b));
            return new zs1(ox2Var, ox2Var);
        }
        long j2 = this.c;
        int i = up3.a;
        long jMax = Math.max(0L, Math.min(j, j2));
        double d = (jMax * 100.0d) / this.c;
        double d2 = 0.0d;
        if (d > 0.0d) {
            if (d >= 100.0d) {
                d2 = 256.0d;
            } else {
                int i2 = (int) d;
                long[] jArr = this.f;
                if (jArr == null) {
                    throw new IllegalStateException();
                }
                double d3 = jArr[i2];
                d2 = d3 + (((i2 == 99 ? 256.0d : jArr[i2 + 1]) - d3) * (d - ((double) i2)));
            }
        }
        ox2 ox2Var2 = new ox2(jMax, this.a + Math.max(this.b, Math.min(Math.round((d2 / 256.0d) * this.d), this.d - 1)));
        return new zs1(ox2Var2, ox2Var2);
    }

    @Override // com.snap.camerakit.internal.bd2
    public final long c() {
        return this.c;
    }

    @Override // com.snap.camerakit.internal.ki3
    public final long a(long j) {
        long j2 = j - this.a;
        if (!a() || j2 <= this.b) {
            return 0L;
        }
        long[] jArr = this.f;
        if (jArr == null) {
            throw new IllegalStateException();
        }
        double d = (j2 * 256.0d) / this.d;
        int iS = up3.s(jArr, (long) d, true);
        long j3 = this.c;
        long j4 = (((long) iS) * j3) / 100;
        long j5 = jArr[iS];
        int i = iS + 1;
        long j6 = (j3 * ((long) i)) / 100;
        long j7 = iS == 99 ? 256L : jArr[i];
        return Math.round((j5 == j7 ? 0.0d : (d - j5) / (j7 - j5)) * (j6 - j4)) + j4;
    }

    @Override // com.snap.camerakit.internal.ki3
    public final long b() {
        return this.e;
    }
}
