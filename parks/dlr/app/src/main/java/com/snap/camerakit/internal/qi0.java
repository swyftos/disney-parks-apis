package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qi0 implements bd2 {
    public final w21 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public qi0(w21 w21Var, long j, long j2, long j3, long j4, long j5) {
        this.a = w21Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = j5;
    }

    @Override // com.snap.camerakit.internal.bd2
    public final boolean a() {
        return true;
    }

    @Override // com.snap.camerakit.internal.bd2
    public final zs1 b(long j) {
        ox2 ox2Var = new ox2(j, bt0.a(this.a.a(j), 0L, this.c, this.d, this.e, this.f));
        return new zs1(ox2Var, ox2Var);
    }

    @Override // com.snap.camerakit.internal.bd2
    public final long c() {
        return this.b;
    }
}
