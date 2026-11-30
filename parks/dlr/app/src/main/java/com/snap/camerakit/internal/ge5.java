package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ge5 implements kz1, mp1 {
    public final i6 a;
    public final long b;
    public final si3 c;
    public ln d;
    public kz1 e;
    public mp1 f;
    public long g = -9223372036854775807L;

    public ge5(i6 i6Var, si3 si3Var, long j) {
        this.a = i6Var;
        this.c = si3Var;
        this.b = j;
    }

    @Override // com.snap.camerakit.internal.mp1
    public final void a(kz1 kz1Var) {
        mp1 mp1Var = this.f;
        int i = up3.a;
        mp1Var.a(this);
    }

    @Override // com.snap.camerakit.internal.kz1
    public final ct2 b() {
        kz1 kz1Var = this.e;
        int i = up3.a;
        return kz1Var.b();
    }

    @Override // com.snap.camerakit.internal.kz1
    public final long c() {
        kz1 kz1Var = this.e;
        int i = up3.a;
        return kz1Var.c();
    }

    @Override // com.snap.camerakit.internal.kz1
    public final void d(mp1 mp1Var, long j) {
        this.f = mp1Var;
        kz1 kz1Var = this.e;
        if (kz1Var != null) {
            long j2 = this.b;
            long j3 = this.g;
            if (j3 != -9223372036854775807L) {
                j2 = j3;
            }
            kz1Var.d(this, j2);
        }
    }

    @Override // com.snap.camerakit.internal.kz1
    public final long e() {
        kz1 kz1Var = this.e;
        int i = up3.a;
        return kz1Var.e();
    }

    @Override // com.snap.camerakit.internal.kz1
    public final long f() {
        kz1 kz1Var = this.e;
        int i = up3.a;
        return kz1Var.f();
    }

    @Override // com.snap.camerakit.internal.kz1
    public final long g(ji0[] ji0VarArr, boolean[] zArr, tg3[] tg3VarArr, boolean[] zArr2, long j) {
        long j2 = this.g;
        if (j2 != -9223372036854775807L && j == this.b) {
            this.g = -9223372036854775807L;
            j = j2;
        }
        kz1 kz1Var = this.e;
        int i = up3.a;
        return kz1Var.g(ji0VarArr, zArr, tg3VarArr, zArr2, j);
    }

    @Override // com.snap.camerakit.internal.kz1
    public final long a(long j) {
        kz1 kz1Var = this.e;
        int i = up3.a;
        return kz1Var.a(j);
    }

    @Override // com.snap.camerakit.internal.kz1
    public final void b(long j) {
        kz1 kz1Var = this.e;
        int i = up3.a;
        kz1Var.b(j);
    }

    @Override // com.snap.camerakit.internal.kz1
    public final boolean c(long j) {
        kz1 kz1Var = this.e;
        return kz1Var != null && kz1Var.c(j);
    }

    @Override // com.snap.camerakit.internal.mp1
    public final void e(kz1 kz1Var) {
        mp1 mp1Var = this.f;
        int i = up3.a;
        mp1Var.e(this);
    }

    @Override // com.snap.camerakit.internal.kz1
    public final void f(long j) {
        kz1 kz1Var = this.e;
        int i = up3.a;
        kz1Var.f(j);
    }

    @Override // com.snap.camerakit.internal.kz1
    public final boolean a() {
        kz1 kz1Var = this.e;
        return kz1Var != null && kz1Var.a();
    }

    @Override // com.snap.camerakit.internal.kz1
    public final long c(long j, in2 in2Var) {
        kz1 kz1Var = this.e;
        int i = up3.a;
        return kz1Var.c(j, in2Var);
    }

    @Override // com.snap.camerakit.internal.kz1
    public final void d() {
        kz1 kz1Var = this.e;
        if (kz1Var != null) {
            kz1Var.d();
            return;
        }
        ln lnVar = this.d;
        if (lnVar != null) {
            lnVar.m();
        }
    }
}
