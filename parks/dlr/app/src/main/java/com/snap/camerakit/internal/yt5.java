package com.snap.camerakit.internal;

import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.Collections;
import kotlin.UByte;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yt5 implements f95 {
    public ct5 d;
    public m63 e;
    public jt3 g;
    public bq0 h;
    public int i;
    public int j;
    public bk5 k;
    public int l;
    public long m;
    public final byte[] a = new byte[42];
    public final t70 b = new t70(new byte[32768], 0);
    public final x36 c = new x36();
    public int f = 0;

    static {
        new x() { // from class: com.snap.camerakit.internal.xt5
            @Override // com.snap.camerakit.internal.x
            public final f95[] a() {
                return yt5.b();
            }
        };
    }

    public static /* synthetic */ f95[] b() {
        return new f95[]{new yt5()};
    }

    @Override // com.snap.camerakit.internal.f95
    public final void a(ct5 ct5Var) {
        this.d = ct5Var;
        a84 a84Var = (a84) ct5Var;
        a84Var.getClass();
        this.e = a84Var.e(new an3(0, false));
        a84Var.o();
    }

    @Override // com.snap.camerakit.internal.f95
    public final boolean c(h23 h23Var) {
        jt3 jt3VarA = new r10().a(h23Var, qg.b);
        if (jt3VarA != null) {
            int length = jt3VarA.a.length;
        }
        byte[] bArr = new byte[4];
        h23Var.g(bArr, 0, 4, false);
        return (((((((long) bArr[0]) & 255) << 24) | ((((long) bArr[1]) & 255) << 16)) | ((((long) bArr[2]) & 255) << 8)) | (255 & ((long) bArr[3]))) == 1716281667;
    }

    /* JADX WARN: Code duplicated, block: B:181:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:193:0x0497  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [boolean, int] */
    @Override // com.snap.camerakit.internal.f95
    public final int d(fj5 fj5Var, rd rdVar) throws z11, EOFException, InterruptedIOException {
        int i;
        bq0 bq0Var;
        bd2 m32Var;
        boolean z;
        long j;
        boolean zA;
        int i2;
        boolean z2;
        yc1 yc1Var;
        int i3 = this.f;
        bt0 bt0Var = null;
        int i4 = 1;
        if (i3 == 0) {
            h23 h23Var = (h23) fj5Var;
            h23Var.f = 0;
            long j2 = h23Var.d + ((long) 0);
            jt3 jt3VarA = new r10().a(fj5Var, null);
            if (jt3VarA == null || jt3VarA.a.length == 0) {
                jt3VarA = null;
            }
            h23Var.h((int) ((h23Var.d + ((long) h23Var.f)) - j2));
            this.g = jt3VarA;
            this.f = 1;
            return 0;
        }
        if (i3 == 1) {
            byte[] bArr = this.a;
            h23 h23Var2 = (h23) fj5Var;
            h23Var2.g(bArr, 0, bArr.length, false);
            h23Var2.f = 0;
            this.f = 2;
            return 0;
        }
        int i5 = 24;
        if (i3 == 2) {
            byte[] bArr2 = new byte[4];
            ((h23) fj5Var).i(bArr2, 0, 4, false);
            if (((((long) bArr2[3]) & 255) | ((((long) bArr2[0]) & 255) << 24) | ((((long) bArr2[1]) & 255) << 16) | ((((long) bArr2[2]) & 255) << 8)) != 1716281667) {
                throw new z11("Failed to read FLAC stream marker.", null, true, 1);
            }
            this.f = 3;
            return 0;
        }
        int i6 = 7;
        if (i3 == 3) {
            ?? r6 = 0;
            bq0 bq0Var2 = this.h;
            boolean z3 = false;
            while (!z3) {
                h23 h23Var3 = (h23) fj5Var;
                h23Var3.f = r6;
                um umVar = new um(new byte[4]);
                h23Var3.g(umVar.a, r6, 4, r6);
                boolean zC = umVar.c();
                int iA = umVar.a(i6);
                int iA2 = umVar.a(i5) + 4;
                if (iA == 0) {
                    byte[] bArr3 = new byte[38];
                    h23Var3.i(bArr3, r6, 38, r6);
                    bq0Var2 = new bq0(bArr3, 4);
                    i = i5;
                } else {
                    if (bq0Var2 == null) {
                        throw new IllegalArgumentException();
                    }
                    if (iA == 3) {
                        t70 t70Var = new t70(iA2);
                        h23Var3.i(t70Var.a, r6, iA2, r6);
                        i = i5;
                        bq0Var = new bq0(bq0Var2.a, bq0Var2.b, bq0Var2.c, bq0Var2.d, bq0Var2.e, bq0Var2.g, bq0Var2.h, bq0Var2.j, ja.a(t70Var), bq0Var2.l);
                    } else {
                        i = i5;
                        if (iA == 4) {
                            t70 t70Var2 = new t70(iA2);
                            h23Var3.i(t70Var2.a, 0, iA2, false);
                            t70Var2.l(t70Var2.b + 4);
                            jt3 jt3VarB = bq0.b(Arrays.asList(ls.b(t70Var2, false, false).a), Collections.EMPTY_LIST);
                            jt3 jt3Var = bq0Var2.l;
                            if (jt3Var != null) {
                                if (jt3VarB == null) {
                                    jt3VarB = jt3Var;
                                } else {
                                    et3[] et3VarArr = jt3VarB.a;
                                    if (et3VarArr.length == 0) {
                                        jt3VarB = jt3Var;
                                    } else {
                                        jt3VarB = new jt3((et3[]) up3.r(jt3Var.a, et3VarArr));
                                    }
                                }
                            }
                            bq0Var = new bq0(bq0Var2.a, bq0Var2.b, bq0Var2.c, bq0Var2.d, bq0Var2.e, bq0Var2.g, bq0Var2.h, bq0Var2.j, bq0Var2.k, jt3VarB);
                        } else if (iA == 6) {
                            t70 t70Var3 = new t70(iA2);
                            h23Var3.i(t70Var3.a, 0, iA2, false);
                            t70Var3.l(t70Var3.b + 4);
                            int iA3 = t70Var3.a();
                            String strB = t70Var3.b(t70Var3.a(), ox0.a);
                            String strB2 = t70Var3.b(t70Var3.a(), ox0.b);
                            int iA4 = t70Var3.a();
                            int iA5 = t70Var3.a();
                            int iA6 = t70Var3.a();
                            int iA7 = t70Var3.a();
                            int iA8 = t70Var3.a();
                            byte[] bArr4 = new byte[iA8];
                            t70Var3.d(bArr4, 0, iA8);
                            jt3 jt3VarB2 = bq0.b(Collections.EMPTY_LIST, Collections.singletonList(new qf4(iA3, strB, strB2, iA4, iA5, iA6, iA7, bArr4)));
                            jt3 jt3Var2 = bq0Var2.l;
                            if (jt3Var2 != null) {
                                if (jt3VarB2 == null) {
                                    jt3VarB2 = jt3Var2;
                                } else {
                                    et3[] et3VarArr2 = jt3VarB2.a;
                                    if (et3VarArr2.length == 0) {
                                        jt3VarB2 = jt3Var2;
                                    } else {
                                        jt3VarB2 = new jt3((et3[]) up3.r(jt3Var2.a, et3VarArr2));
                                    }
                                }
                            }
                            bq0Var = new bq0(bq0Var2.a, bq0Var2.b, bq0Var2.c, bq0Var2.d, bq0Var2.e, bq0Var2.g, bq0Var2.h, bq0Var2.j, bq0Var2.k, jt3VarB2);
                        } else {
                            h23Var3.h(iA2);
                        }
                    }
                    bq0Var2 = bq0Var;
                }
                int i7 = up3.a;
                this.h = bq0Var2;
                z3 = zC;
                i5 = i;
                r6 = 0;
                i6 = 7;
            }
            this.h.getClass();
            this.i = Math.max(this.h.c, 6);
            m63 m63Var = this.e;
            int i8 = up3.a;
            m63Var.a(this.h.c(this.a, this.g));
            this.f = 4;
            return 0;
        }
        long j3 = 0;
        if (i3 == 4) {
            h23 h23Var4 = (h23) fj5Var;
            h23Var4.f = 0;
            byte[] bArr5 = new byte[2];
            h23Var4.g(bArr5, 0, 2, false);
            int i9 = (bArr5[1] & UByte.MAX_VALUE) | ((bArr5[0] & UByte.MAX_VALUE) << 8);
            if ((i9 >> 2) != 16382) {
                h23Var4.f = 0;
                throw new z11("First frame does not start with sync code.", null, true, 1);
            }
            h23Var4.f = 0;
            this.j = i9;
            ct5 ct5Var = this.d;
            int i10 = up3.a;
            long j4 = h23Var4.d;
            long j5 = h23Var4.c;
            this.h.getClass();
            bq0 bq0Var3 = this.h;
            if (bq0Var3.k != null) {
                m32Var = new r50(bq0Var3, j4);
            } else if (j5 == -1 || bq0Var3.j <= 0) {
                long j6 = bq0Var3.j;
                m32Var = new m32(j6 == 0 ? -9223372036854775807L : (j6 * 1000000) / ((long) bq0Var3.e));
            } else {
                bk5 bk5Var = new bk5(bq0Var3, this.j, j4, j5);
                this.k = bk5Var;
                m32Var = bk5Var.a;
            }
            ((a84) ct5Var).m(m32Var);
            this.f = 5;
            return 0;
        }
        if (i3 != 5) {
            throw new IllegalStateException();
        }
        this.e.getClass();
        this.h.getClass();
        bk5 bk5Var2 = this.k;
        if (bk5Var2 != null && bk5Var2.c != null) {
            while (true) {
                bt0 bt0Var2 = bk5Var2.c;
                if (bt0Var2 == null) {
                    throw new IllegalStateException();
                }
                long j7 = bt0Var2.f;
                long j8 = bt0Var2.g;
                long j9 = bt0Var2.h;
                int i11 = i4;
                if (j8 - j7 <= bk5Var2.d) {
                    bk5Var2.c = bt0Var;
                    if (j7 != ((h23) fj5Var).d) {
                        rdVar.a = j7;
                        return i11;
                    }
                } else {
                    h23 h23Var5 = (h23) fj5Var;
                    long j10 = h23Var5.d;
                    long j11 = j9 - j10;
                    if (j11 >= 0 && j11 <= 262144) {
                        h23Var5.h((int) j11);
                        h23Var5.f = 0;
                        aa5 aa5Var = bk5Var2.b;
                        long j12 = bt0Var2.b;
                        long j13 = h23Var5.d;
                        long jA = aa5Var.a(fj5Var);
                        long j14 = h23Var5.d + ((long) h23Var5.f);
                        h23Var5.f(Math.max(6, aa5Var.a.c), false);
                        long jA2 = aa5Var.a(fj5Var);
                        long j15 = h23Var5.d;
                        long j16 = j15 + ((long) h23Var5.f);
                        if (jA > j12 || jA2 <= j12) {
                            yc1Var = jA2 <= j12 ? new yc1(-2, jA2, j16) : new yc1(-1, jA, j13);
                        } else {
                            yc1Var = new yc1(0, -9223372036854775807L, j14);
                        }
                        int i12 = yc1Var.a;
                        if (i12 != -3) {
                            if (i12 == -2) {
                                long j17 = yc1Var.b;
                                long j18 = yc1Var.c;
                                bt0Var2.d = j17;
                                bt0Var2.f = j18;
                                bt0Var2.h = bt0.a(bt0Var2.b, j17, bt0Var2.e, j18, bt0Var2.g, bt0Var2.c);
                            } else if (i12 == -1) {
                                long j19 = yc1Var.b;
                                long j20 = yc1Var.c;
                                bt0Var2.e = j19;
                                bt0Var2.g = j20;
                                bt0Var2.h = bt0.a(bt0Var2.b, bt0Var2.d, j19, bt0Var2.f, j20, bt0Var2.c);
                            } else {
                                if (i12 != 0) {
                                    throw new IllegalStateException("Invalid case");
                                }
                                long j21 = yc1Var.c - j15;
                                if (j21 >= 0 && j21 <= 262144) {
                                    h23Var5.h((int) j21);
                                }
                                bk5Var2.c = null;
                                long j22 = yc1Var.c;
                                if (j22 != h23Var5.d) {
                                    rdVar.a = j22;
                                    return i11;
                                }
                            }
                            i4 = i11;
                            bt0Var = null;
                        } else {
                            bk5Var2.c = null;
                            if (j9 != j15) {
                                rdVar.a = j9;
                                return i11;
                            }
                        }
                    } else if (j9 != j10) {
                        rdVar.a = j9;
                        return i11;
                    }
                }
            }
        } else {
            if (this.m != -1) {
                t70 t70Var4 = this.b;
                int i13 = t70Var4.c;
                if (i13 < 32768) {
                    int iA9 = ((h23) fj5Var).a(t70Var4.a, i13, 32768 - i13);
                    z = iA9 == -1;
                    if (z) {
                        t70 t70Var5 = this.b;
                        if (t70Var5.c - t70Var5.b == 0) {
                            long j23 = this.m * 1000000;
                            bq0 bq0Var4 = this.h;
                            int i14 = up3.a;
                            this.e.c(j23 / ((long) bq0Var4.e), 1, this.l, 0, null);
                            return -1;
                        }
                    } else {
                        this.b.j(i13 + iA9);
                    }
                } else {
                    z = false;
                }
                t70 t70Var6 = this.b;
                int i15 = t70Var6.b;
                int i16 = this.l;
                int i17 = this.i;
                if (i16 < i17) {
                    t70Var6.l(t70Var6.b + Math.min(i17 - i16, t70Var6.c - i15));
                }
                t70 t70Var7 = this.b;
                this.h.getClass();
                int i18 = t70Var7.b;
                while (true) {
                    if (i18 > t70Var7.c - 16) {
                        if (z) {
                            while (true) {
                                int i19 = t70Var7.c;
                                if (i18 <= i19 - this.i) {
                                    t70Var7.l(i18);
                                    try {
                                        zA = s0.a(t70Var7, this.h, this.j, this.c);
                                    } catch (IndexOutOfBoundsException unused) {
                                        zA = false;
                                    }
                                    if (t70Var7.b > t70Var7.c) {
                                        zA = false;
                                    }
                                    if (zA) {
                                        t70Var7.l(i18);
                                        j = this.c.a;
                                        break;
                                    }
                                    i18++;
                                } else {
                                    t70Var7.l(i19);
                                }
                            }
                        } else {
                            t70Var7.l(i18);
                        }
                        j = -1;
                        break;
                    }
                    t70Var7.l(i18);
                    if (s0.a(t70Var7, this.h, this.j, this.c)) {
                        t70Var7.l(i18);
                        j = this.c.a;
                        break;
                    }
                    i18++;
                }
                t70 t70Var8 = this.b;
                int i20 = t70Var8.b - i15;
                t70Var8.l(i15);
                this.e.g(i20, this.b);
                int i21 = this.l + i20;
                this.l = i21;
                if (j != -1) {
                    long j24 = this.m * 1000000;
                    bq0 bq0Var5 = this.h;
                    int i22 = up3.a;
                    this.e.c(j24 / ((long) bq0Var5.e), 1, i21, 0, null);
                    i2 = 0;
                    this.l = 0;
                    this.m = j;
                } else {
                    i2 = 0;
                }
                t70 t70Var9 = this.b;
                int i23 = t70Var9.c;
                int i24 = t70Var9.b;
                int i25 = i23 - i24;
                if (i25 >= 16) {
                    return i2;
                }
                byte[] bArr6 = t70Var9.a;
                System.arraycopy(bArr6, i24, bArr6, i2, i25);
                this.b.l(i2);
                this.b.j(i25);
                return i2;
            }
            bq0 bq0Var6 = this.h;
            h23 h23Var6 = (h23) fj5Var;
            h23Var6.f = 0;
            h23Var6.f(1, false);
            byte[] bArr7 = new byte[1];
            h23Var6.g(bArr7, 0, 1, false);
            boolean z4 = (bArr7[0] & 1) == 1;
            h23Var6.f(2, false);
            i6 = z4 ? 7 : 6;
            t70 t70Var10 = new t70(i6);
            t70Var10.j(d36.a(fj5Var, t70Var10.a, 0, i6));
            h23Var6.f = 0;
            try {
                long jV = t70Var10.v();
                if (!z4) {
                    jV *= (long) bq0Var6.b;
                }
                j3 = jV;
                z2 = true;
            } catch (NumberFormatException unused2) {
                z2 = false;
            }
            long j25 = j3;
            if (!z2) {
                throw new z11(null, null, true, 1);
            }
            this.m = j25;
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004e  */
    /* JADX WARN: Code duplicated, block: B:17:0x0051  */
    @Override // com.snap.camerakit.internal.f95
    public final void e(long j, long j2) {
        bt0 bt0Var;
        int i;
        long j3;
        if (j != 0) {
            bk5 bk5Var = this.k;
            if (bk5Var != null && ((bt0Var = bk5Var.c) == null || bt0Var.a != j2)) {
                long jA = bk5Var.a.a.a(j2);
                qi0 qi0Var = bk5Var.a;
                i = 0;
                bk5Var.c = new bt0(j2, jA, qi0Var.c, qi0Var.d, qi0Var.e, qi0Var.f);
            }
            if (j2 == r14) {
                j3 = 0;
            } else {
                j3 = -1;
            }
            this.m = j3;
            this.l = i;
            this.b.h(i);
        }
        this.f = 0;
        i = 0;
        if (j2 == r14) {
            j3 = 0;
        } else {
            j3 = -1;
        }
        this.m = j3;
        this.l = i;
        this.b.h(i);
    }
}
