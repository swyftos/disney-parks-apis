package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xv2 implements bd2 {
    public final m12 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public xv2(m12 m12Var, int i, long j, long j2) {
        this.a = m12Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / ((long) m12Var.c);
        this.d = j3;
        this.e = up3.f(j3 * ((long) i), 1000000L, m12Var.b);
    }

    @Override // com.snap.camerakit.internal.bd2
    public final boolean a() {
        return true;
    }

    @Override // com.snap.camerakit.internal.bd2
    public final zs1 b(long j) {
        long j2 = (((long) this.a.b) * j) / (((long) this.b) * 1000000);
        long j3 = this.d - 1;
        int i = up3.a;
        long jMax = Math.max(0L, Math.min(j2, j3));
        long j4 = this.c;
        m12 m12Var = this.a;
        long j5 = (((long) m12Var.c) * jMax) + j4;
        long jF = up3.f(jMax * ((long) this.b), 1000000L, m12Var.b);
        ox2 ox2Var = new ox2(jF, j5);
        if (jF >= j || jMax == this.d - 1) {
            return new zs1(ox2Var, ox2Var);
        }
        long j6 = jMax + 1;
        long j7 = this.c;
        m12 m12Var2 = this.a;
        return new zs1(ox2Var, new ox2(up3.f(j6 * ((long) this.b), 1000000L, m12Var2.b), (((long) m12Var2.c) * j6) + j7));
    }

    @Override // com.snap.camerakit.internal.bd2
    public final long c() {
        return this.e;
    }
}
