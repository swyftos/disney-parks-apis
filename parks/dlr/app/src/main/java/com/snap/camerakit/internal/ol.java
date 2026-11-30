package com.snap.camerakit.internal;

import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ol implements fr4 {
    public final fh4 a;
    public final long b;
    public final long c;
    public final vm1 d;
    public int e;
    public long f;
    public long g;
    public long h;
    public long i;
    public long j;
    public long k;
    public long l;

    public ol(vm1 vm1Var, long j, long j2, long j3, long j4, boolean z) {
        if (j < 0 || j2 <= j) {
            throw new IllegalArgumentException();
        }
        this.d = vm1Var;
        this.b = j;
        this.c = j2;
        if (j3 == j2 - j || z) {
            this.f = j4;
            this.e = 4;
        } else {
            this.e = 0;
        }
        this.a = new fh4();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00ce A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x00cf  */
    @Override // com.snap.camerakit.internal.fr4
    public final long a(fj5 fj5Var) throws IOException {
        long j;
        long j2;
        long j3;
        long jMax;
        int i = this.e;
        if (i == 0) {
            j = 0;
            long j4 = ((h23) fj5Var).d;
            this.g = j4;
            this.e = 1;
            long j5 = this.c - 65307;
            if (j5 > j4) {
                return j5;
            }
        } else if (i != 1) {
            if (i == 2) {
                long j6 = this.i;
                long j7 = this.j;
                if (j6 == j7) {
                    j2 = 2;
                } else {
                    h23 h23Var = (h23) fj5Var;
                    long j8 = h23Var.d;
                    if (this.a.a(fj5Var, j7)) {
                        this.a.b(fj5Var, false);
                        h23Var.f = 0;
                        long j9 = this.h;
                        fh4 fh4Var = this.a;
                        long j10 = fh4Var.b;
                        long j11 = j9 - j10;
                        j2 = 2;
                        int i2 = fh4Var.d + fh4Var.e;
                        if (0 > j11 || j11 >= 72000) {
                            if (j11 < 0) {
                                this.j = j8;
                                this.l = j10;
                            } else {
                                this.i = h23Var.d + ((long) i2);
                                this.k = j10;
                            }
                            long j12 = this.j;
                            long j13 = this.i;
                            long j14 = j12 - j13;
                            if (j14 < 100000) {
                                this.j = j13;
                                j3 = -1;
                                jMax = j13;
                            } else {
                                j3 = -1;
                                long j15 = h23Var.d - (((long) i2) * (j11 <= 0 ? 2L : 1L));
                                int i3 = up3.a;
                                jMax = Math.max(j13, Math.min(((j14 * j11) / (this.l - this.k)) + j15, j12 - 1));
                            }
                        }
                    } else {
                        long j16 = this.i;
                        if (j16 == j8) {
                            throw new IOException("No ogg page can be found.");
                        }
                        jMax = j16;
                        j3 = -1;
                        j2 = 2;
                    }
                    if (jMax != j3) {
                        return jMax;
                    }
                    this.e = 3;
                }
                jMax = -1;
                j3 = -1;
                if (jMax != j3) {
                    return jMax;
                }
                this.e = 3;
            } else {
                if (i != 3) {
                    if (i == 4) {
                        return -1L;
                    }
                    throw new IllegalStateException();
                }
                j3 = -1;
                j2 = 2;
            }
            while (true) {
                this.a.a(fj5Var, j3);
                this.a.b(fj5Var, false);
                fh4 fh4Var2 = this.a;
                if (fh4Var2.b > this.h) {
                    ((h23) fj5Var).f = 0;
                    this.e = 4;
                    return -(this.k + j2);
                }
                int i4 = fh4Var2.d + fh4Var2.e;
                h23 h23Var2 = (h23) fj5Var;
                h23Var2.h(i4);
                this.i = h23Var2.d;
                this.k = this.a.b;
                j3 = -1;
            }
        } else {
            j = 0;
        }
        fh4 fh4Var3 = this.a;
        fh4Var3.a = 0;
        fh4Var3.b = j;
        fh4Var3.c = 0;
        fh4Var3.d = 0;
        fh4Var3.e = 0;
        if (!fh4Var3.a(fj5Var, -1L)) {
            throw new EOFException();
        }
        this.a.b(fj5Var, false);
        fh4 fh4Var4 = this.a;
        int i5 = fh4Var4.d + fh4Var4.e;
        h23 h23Var3 = (h23) fj5Var;
        h23Var3.h(i5);
        long j17 = this.a.b;
        while (true) {
            fh4 fh4Var5 = this.a;
            if ((fh4Var5.a & 4) == 4 || !fh4Var5.a(fj5Var, -1L) || h23Var3.d >= this.c || !this.a.b(fj5Var, true)) {
                break;
            }
            fh4 fh4Var6 = this.a;
            try {
                ((h23) fj5Var).h(fh4Var6.d + fh4Var6.e);
                j17 = this.a.b;
            } catch (EOFException unused) {
            }
        }
        this.f = j17;
        this.e = 4;
        return this.g;
    }

    @Override // com.snap.camerakit.internal.fr4
    public final bd2 a() {
        if (this.f != 0) {
            return new cb(this);
        }
        return null;
    }

    @Override // com.snap.camerakit.internal.fr4
    public final void a(long j) {
        long j2 = this.f - 1;
        int i = up3.a;
        this.h = Math.max(0L, Math.min(j, j2));
        this.e = 2;
        this.i = this.b;
        this.j = this.c;
        this.k = 0L;
        this.l = this.f;
    }
}
