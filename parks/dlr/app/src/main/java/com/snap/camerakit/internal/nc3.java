package com.snap.camerakit.internal;

import java.io.Closeable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nc3 implements Closeable {
    public ox3 a;
    public boolean b;
    public kd4 c;
    public byte[] e;
    public long d = -1;
    public int f = -1;
    public int g = -1;

    public final void b(long j) {
        ox3 ox3Var = this.a;
        if (ox3Var == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        if (!this.b) {
            throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
        }
        long j2 = ox3Var.b;
        if (j <= j2) {
            if (j < 0) {
                throw new IllegalArgumentException(jx.a("newSize < 0: ", j).toString());
            }
            long j3 = j2 - j;
            while (j3 > 0) {
                kd4 kd4Var = ox3Var.a;
                vc0.d(kd4Var);
                kd4 kd4Var2 = kd4Var.g;
                vc0.d(kd4Var2);
                int i = kd4Var2.c;
                long j4 = i - kd4Var2.b;
                if (j4 > j3) {
                    kd4Var2.c = i - ((int) j3);
                    break;
                } else {
                    ox3Var.a = kd4Var2.a();
                    jp4.b(kd4Var2);
                    j3 -= j4;
                }
            }
            this.c = null;
            this.d = j;
            this.e = null;
            this.f = -1;
            this.g = -1;
        } else if (j > j2) {
            long j5 = j - j2;
            int i2 = 1;
            boolean z = true;
            for (long j6 = 0; j5 > j6; j6 = 0) {
                kd4 kd4VarY = ox3Var.Y(i2);
                int iMin = (int) Math.min(j5, 8192 - kd4VarY.c);
                int i3 = kd4VarY.c + iMin;
                kd4VarY.c = i3;
                j5 -= (long) iMin;
                if (z) {
                    this.c = kd4VarY;
                    this.d = j2;
                    this.e = kd4VarY.a;
                    this.f = i3 - iMin;
                    this.g = i3;
                    z = false;
                }
                i2 = 1;
            }
        }
        ox3Var.b = j;
    }

    public final int c(long j) {
        ox3 ox3Var = this.a;
        if (ox3Var == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        if (j >= -1) {
            long j2 = ox3Var.b;
            if (j <= j2) {
                if (j == -1 || j == j2) {
                    this.c = null;
                    this.d = j;
                    this.e = null;
                    this.f = -1;
                    this.g = -1;
                    return -1;
                }
                kd4 kd4Var = ox3Var.a;
                kd4 kd4VarB = this.c;
                long j3 = 0;
                if (kd4VarB != null) {
                    long j4 = this.d - ((long) (this.f - kd4VarB.b));
                    if (j4 > j) {
                        kd4VarB = kd4Var;
                        kd4Var = kd4VarB;
                        j2 = j4;
                    } else {
                        j3 = j4;
                    }
                } else {
                    kd4VarB = kd4Var;
                }
                if (j2 - j > j - j3) {
                    while (true) {
                        vc0.d(kd4VarB);
                        long j5 = ((long) (kd4VarB.c - kd4VarB.b)) + j3;
                        if (j < j5) {
                            break;
                        }
                        kd4VarB = kd4VarB.f;
                        j3 = j5;
                    }
                } else {
                    while (j2 > j) {
                        vc0.d(kd4Var);
                        kd4Var = kd4Var.g;
                        vc0.d(kd4Var);
                        j2 -= (long) (kd4Var.c - kd4Var.b);
                    }
                    kd4VarB = kd4Var;
                    j3 = j2;
                }
                if (this.b) {
                    vc0.d(kd4VarB);
                    if (kd4VarB.d) {
                        kd4 kd4VarD = kd4VarB.d();
                        if (ox3Var.a == kd4VarB) {
                            ox3Var.a = kd4VarD;
                        }
                        kd4VarB = kd4VarB.b(kd4VarD);
                        kd4 kd4Var2 = kd4VarB.g;
                        vc0.d(kd4Var2);
                        kd4Var2.a();
                    }
                }
                this.c = kd4VarB;
                this.d = j;
                vc0.d(kd4VarB);
                this.e = kd4VarB.a;
                int i = kd4VarB.b + ((int) (j - j3));
                this.f = i;
                int i2 = kd4VarB.c;
                this.g = i2;
                return i2 - i;
            }
        }
        throw new ArrayIndexOutOfBoundsException("offset=" + j + " > size=" + ox3Var.b);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.a == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        this.a = null;
        this.c = null;
        this.d = -1L;
        this.e = null;
        this.f = -1;
        this.g = -1;
    }
}
