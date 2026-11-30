package com.snap.camerakit.internal;

import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class k26 implements kz1, mp1 {
    public final ge5 a;
    public mp1 b;
    public is5[] c = new is5[0];
    public long d = 0;
    public long e;

    public k26(ge5 ge5Var, long j) {
        this.a = ge5Var;
        this.e = j;
    }

    @Override // com.snap.camerakit.internal.mp1
    public final void a(kz1 kz1Var) {
        mp1 mp1Var = this.b;
        mp1Var.getClass();
        mp1Var.a(this);
    }

    @Override // com.snap.camerakit.internal.kz1
    public final ct2 b() {
        return this.a.b();
    }

    @Override // com.snap.camerakit.internal.kz1
    public final long c() {
        long jC = this.a.c();
        if (jC != Long.MIN_VALUE) {
            long j = this.e;
            if (j == Long.MIN_VALUE || jC < j) {
                return jC;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.snap.camerakit.internal.kz1
    public final void d(mp1 mp1Var, long j) {
        this.b = mp1Var;
        this.a.d(this, j);
    }

    @Override // com.snap.camerakit.internal.kz1
    public final long e() {
        long jE = this.a.e();
        if (jE != Long.MIN_VALUE) {
            long j = this.e;
            if (j == Long.MIN_VALUE || jE < j) {
                return jE;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.snap.camerakit.internal.kz1
    public final long f() {
        long j = this.d;
        if (j != -9223372036854775807L) {
            this.d = -9223372036854775807L;
            long jF = f();
            return jF != -9223372036854775807L ? jF : j;
        }
        long jF2 = this.a.f();
        if (jF2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        if (jF2 < 0) {
            throw new IllegalStateException();
        }
        long j2 = this.e;
        if (j2 == Long.MIN_VALUE || jF2 <= j2) {
            return jF2;
        }
        throw new IllegalStateException();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0044, code lost:
    
        if (r10 > r13) goto L18;
     */
    @Override // com.snap.camerakit.internal.kz1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long g(ji0[] ji0VarArr, boolean[] zArr, tg3[] tg3VarArr, boolean[] zArr2, long j) {
        this.c = new is5[tg3VarArr.length];
        tg3[] tg3VarArr2 = new tg3[tg3VarArr.length];
        int i = 0;
        while (true) {
            tg3 tg3Var = null;
            if (i >= tg3VarArr.length) {
                break;
            }
            is5[] is5VarArr = this.c;
            is5 is5Var = (is5) tg3VarArr[i];
            is5VarArr[i] = is5Var;
            if (is5Var != null) {
                tg3Var = is5Var.a;
            }
            tg3VarArr2[i] = tg3Var;
            i++;
        }
        long jG = this.a.g(ji0VarArr, zArr, tg3VarArr2, zArr2, j);
        this.d = -9223372036854775807L;
        if (jG != j) {
            if (jG >= 0) {
                long j2 = this.e;
                if (j2 != Long.MIN_VALUE) {
                }
            }
            throw new IllegalStateException();
        }
        for (int i2 = 0; i2 < tg3VarArr.length; i2++) {
            tg3 tg3Var2 = tg3VarArr2[i2];
            if (tg3Var2 == null) {
                this.c[i2] = null;
            } else {
                is5[] is5VarArr2 = this.c;
                is5 is5Var2 = is5VarArr2[i2];
                if (is5Var2 == null || is5Var2.a != tg3Var2) {
                    is5VarArr2[i2] = new is5(this, tg3Var2);
                }
            }
            tg3VarArr[i2] = this.c[i2];
        }
        return jG;
    }

    @Override // com.snap.camerakit.internal.kz1
    public final void b(long j) {
        this.a.b(j);
    }

    @Override // com.snap.camerakit.internal.kz1
    public final boolean c(long j) {
        return this.a.c(j);
    }

    @Override // com.snap.camerakit.internal.kz1
    public final void d() {
        this.a.d();
    }

    @Override // com.snap.camerakit.internal.mp1
    public final void e(kz1 kz1Var) {
        mp1 mp1Var = this.b;
        mp1Var.getClass();
        mp1Var.e(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        if (r0 > r5) goto L17;
     */
    @Override // com.snap.camerakit.internal.kz1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long a(long j) {
        this.d = -9223372036854775807L;
        for (is5 is5Var : this.c) {
            if (is5Var != null) {
                is5Var.b = false;
            }
        }
        long jA = this.a.a(j);
        if (jA != j) {
            if (jA >= 0) {
                long j2 = this.e;
                if (j2 != Long.MIN_VALUE) {
                }
            }
            throw new IllegalStateException();
        }
        return jA;
    }

    @Override // com.snap.camerakit.internal.kz1
    public final long c(long j, in2 in2Var) {
        if (j == 0) {
            return 0L;
        }
        long j2 = in2Var.a;
        int i = up3.a;
        long jMax = Math.max(0L, Math.min(j2, j));
        long j3 = in2Var.b;
        long j4 = this.e;
        long jMax2 = Math.max(0L, Math.min(j3, j4 == Long.MIN_VALUE ? LongCompanionObject.MAX_VALUE : j4 - j));
        if (jMax != in2Var.a || jMax2 != in2Var.b) {
            in2Var = new in2(jMax, jMax2);
        }
        return this.a.c(j, in2Var);
    }

    @Override // com.snap.camerakit.internal.kz1
    public final void f(long j) {
        this.a.f(j);
    }

    @Override // com.snap.camerakit.internal.kz1
    public final boolean a() {
        return this.a.a();
    }
}
