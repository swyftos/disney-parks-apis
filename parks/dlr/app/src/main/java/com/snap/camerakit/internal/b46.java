package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class b46 implements ki3, bd2 {
    public final long a;
    public final long b;
    public final int c;
    public final long d;
    public final int e;
    public final long f;

    public b46(long j, long j2, ll2 ll2Var) {
        int i = ll2Var.f;
        int i2 = ll2Var.c;
        this.a = j;
        this.b = j2;
        this.c = i2 == -1 ? 1 : i2;
        this.e = i;
        if (j == -1) {
            this.d = -1L;
            this.f = -9223372036854775807L;
        } else {
            long j3 = j - j2;
            this.d = j3;
            this.f = (Math.max(0L, j3) * 8000000) / ((long) i);
        }
    }

    @Override // com.snap.camerakit.internal.bd2
    public final boolean a() {
        return this.d != -1;
    }

    @Override // com.snap.camerakit.internal.ki3
    public final long b() {
        return -1L;
    }

    @Override // com.snap.camerakit.internal.bd2
    public final long c() {
        return this.f;
    }

    @Override // com.snap.camerakit.internal.ki3
    public final long a(long j) {
        return (Math.max(0L, j - this.b) * 8000000) / ((long) this.e);
    }

    @Override // com.snap.camerakit.internal.bd2
    public final zs1 b(long j) {
        long j2 = this.d;
        if (j2 == -1) {
            ox2 ox2Var = new ox2(0L, this.b);
            return new zs1(ox2Var, ox2Var);
        }
        long j3 = (((long) this.e) * j) / 8000000;
        long j4 = this.c;
        long jMin = (j3 / j4) * j4;
        if (j2 != -1) {
            jMin = Math.min(jMin, j2 - j4);
        }
        long jMax = Math.max(jMin, 0L);
        long j5 = this.b;
        long j6 = jMax + j5;
        long jMax2 = (Math.max(0L, j6 - j5) * 8000000) / ((long) this.e);
        ox2 ox2Var2 = new ox2(jMax2, j6);
        if (this.d != -1 && jMax2 < j) {
            long j7 = j6 + ((long) this.c);
            if (j7 < this.a) {
                return new zs1(ox2Var2, new ox2((Math.max(0L, j7 - this.b) * 8000000) / ((long) this.e), j7));
            }
        }
        return new zs1(ox2Var2, ox2Var2);
    }
}
