package com.snap.camerakit.internal;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.EOFException;
import java.io.InterruptedIOException;
import kotlin.io.ConstantsKt;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public final class kr1 implements f95 {
    public ct5 e;
    public m63 f;
    public int h;
    public jt3 i;
    public long k;
    public long l;
    public int m;
    public ki3 n;
    public boolean o;
    public final t70 a = new t70(10);
    public final ll2 b = new ll2();
    public final vx c = new vx();
    public long j = -9223372036854775807L;
    public final r10 d = new r10();
    public ad3 g = new g71();

    static {
        new x() { // from class: com.snap.camerakit.internal.ir1
            @Override // com.snap.camerakit.internal.x
            public final f95[] a() {
                return kr1.h();
            }
        };
        new w96() { // from class: com.snap.camerakit.internal.jr1
            @Override // com.snap.camerakit.internal.w96
            public final boolean a(int i, int i2, int i3, int i4, int i5) {
                return kr1.f(i, i2, i3, i4, i5);
            }
        };
    }

    public static /* synthetic */ boolean f(int i, int i2, int i3, int i4, int i5) {
        if (i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2)) {
            return true;
        }
        if (i2 == 77 && i3 == 76 && i4 == 76) {
            return i5 == 84 || i == 2;
        }
        return false;
    }

    public static /* synthetic */ f95[] h() {
        return new f95[]{new kr1()};
    }

    @Override // com.snap.camerakit.internal.f95
    public final void a(ct5 ct5Var) {
        this.e = ct5Var;
        a84 a84Var = (a84) ct5Var;
        a84Var.getClass();
        m63 m63VarE = a84Var.e(new an3(0, false));
        this.f = m63VarE;
        this.g = m63VarE;
        ((a84) this.e).o();
    }

    public final b46 b(fj5 fj5Var) {
        h23 h23Var = (h23) fj5Var;
        h23Var.g(this.a.a, 0, 4, false);
        this.a.l(0);
        this.b.a(this.a.a());
        return new b46(h23Var.c, h23Var.d, this.b);
    }

    @Override // com.snap.camerakit.internal.f95
    public final boolean c(h23 h23Var) {
        return g(h23Var, true);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0043  */
    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    /* JADX WARN: Code duplicated, block: B:28:0x0070  */
    /* JADX WARN: Code duplicated, block: B:30:0x0079  */
    /* JADX WARN: Code duplicated, block: B:31:0x007b  */
    @Override // com.snap.camerakit.internal.f95
    public final int d(fj5 fj5Var, rd rdVar) throws z11, EOFException, InterruptedIOException {
        long j;
        long j2;
        int i;
        int iA;
        h23 h23Var;
        ki3 ki3VarB;
        int iS;
        md0 md0Var;
        wh whVar;
        ki3 ki3VarB2;
        long jE;
        h23 h23Var2;
        int iP;
        if (this.f == null) {
            throw new IllegalStateException();
        }
        int i2 = up3.a;
        if (this.h == 0) {
            try {
                g(fj5Var, false);
            } catch (EOFException unused) {
            }
        }
        if (this.n == null) {
            t70 t70Var = new t70(this.b.c);
            h23 h23Var3 = (h23) fj5Var;
            h23Var3.g(t70Var.a, 0, this.b.c, false);
            ll2 ll2Var = this.b;
            if ((ll2Var.a & 1) != 0) {
                if (ll2Var.e != 1) {
                    i = 36;
                } else {
                    i = 21;
                }
            } else if (ll2Var.e != 1) {
                i = 21;
            } else {
                i = 13;
            }
            j = -9223372036854775807L;
            long j3 = 0;
            if (t70Var.c >= i + 4) {
                t70Var.l(i);
                iA = t70Var.a();
                if (iA != 1483304551 && iA != 1231971951) {
                    if (t70Var.c >= 40) {
                        t70Var.l(36);
                        if (t70Var.a() == 1447187017) {
                            iA = 1447187017;
                        } else {
                            iA = 0;
                        }
                    } else {
                        iA = 0;
                    }
                }
            } else if (t70Var.c >= 40) {
                t70Var.l(36);
                if (t70Var.a() == 1447187017) {
                    iA = 1447187017;
                } else {
                    iA = 0;
                }
            } else {
                iA = 0;
            }
            ki3 ki3Var = null;
            if (iA == 1483304551 || iA == 1231971951) {
                h23Var = h23Var3;
                j2 = 1000000;
                long j4 = h23Var.c;
                long j5 = h23Var.d;
                ll2 ll2Var2 = this.b;
                int i3 = ll2Var2.g;
                int i4 = ll2Var2.d;
                int iA2 = t70Var.a();
                if ((iA2 & 1) != 1 || (iS = t70Var.s()) == 0) {
                    ki3VarB = null;
                } else {
                    long jF = up3.f(iS, ((long) i3) * 1000000, i4);
                    if ((iA2 & 6) != 6) {
                        md0Var = new md0(j5, ll2Var2.c, jF, -1L, null);
                    } else {
                        long jQ = t70Var.q();
                        long[] jArr = new long[100];
                        for (int i5 = 0; i5 < 100; i5++) {
                            jArr[i5] = t70Var.p();
                        }
                        if (j4 != -1) {
                            long j6 = j5 + jQ;
                            if (j4 != j6) {
                                LogInstrumentation.w("XingSeeker", "XING data size mismatch: " + j4 + ", " + j6);
                            }
                        }
                        md0Var = new md0(j5, ll2Var2.c, jF, jQ, jArr);
                    }
                    ki3VarB = md0Var;
                }
                if (ki3VarB != null) {
                    vx vxVar = this.c;
                    if (vxVar.a == -1 || vxVar.b == -1) {
                        h23Var.f = 0;
                        h23Var.f(i + n36.MERLIN_AUTH_MAGIC_CODE_SUBMIT_FIELD_NUMBER, false);
                        h23Var.g(this.a.a, 0, 3, false);
                        this.a.l(0);
                        vx vxVar2 = this.c;
                        int iR = this.a.r();
                        vxVar2.getClass();
                        int i6 = iR >> 12;
                        int i7 = iR & 4095;
                        if (i6 > 0 || i7 > 0) {
                            vxVar2.a = i6;
                            vxVar2.b = i7;
                        }
                    }
                }
                h23Var.h(this.b.c);
                if (ki3VarB != null && !ki3VarB.a() && iA == 1231971951) {
                    ki3VarB = b(fj5Var);
                }
            } else if (iA == 1447187017) {
                long j7 = h23Var3.c;
                long j8 = h23Var3.d;
                ll2 ll2Var3 = this.b;
                j2 = 1000000;
                t70Var.l(t70Var.b + 10);
                int iA3 = t70Var.a();
                if (iA3 <= 0) {
                    h23Var2 = h23Var3;
                } else {
                    int i8 = ll2Var3.d;
                    long jF2 = up3.f(iA3, ((long) (i8 >= 32000 ? 1152 : n36.COUNTDOWN_CREATE_COMPLETE_EVENT_SERVER_FIELD_NUMBER)) * 1000000, i8);
                    int iU = t70Var.u();
                    int iU2 = t70Var.u();
                    int iU3 = t70Var.u();
                    t70Var.l(t70Var.b + 2);
                    long j9 = ((long) ll2Var3.c) + j8;
                    long[] jArr2 = new long[iU];
                    long[] jArr3 = new long[iU];
                    int i9 = 0;
                    while (true) {
                        if (i9 >= iU) {
                            h23Var2 = h23Var3;
                            long[] jArr4 = jArr3;
                            if (j7 != -1 && j7 != j8) {
                                LogInstrumentation.w("VbriSeeker", "VBRI data size mismatch: " + j7 + ", " + j8);
                            }
                            ki3VarB = new x65(jArr2, jArr4, jF2, j8);
                            break;
                        }
                        h23Var2 = h23Var3;
                        long[] jArr5 = jArr3;
                        jArr2[i9] = (((long) i9) * jF2) / ((long) iU);
                        jArr5[i9] = Math.max(j8, j9);
                        if (iU3 == 1) {
                            iP = t70Var.p();
                        } else if (iU3 == 2) {
                            iP = t70Var.u();
                        } else if (iU3 == 3) {
                            iP = t70Var.r();
                        } else if (iU3 == 4) {
                            iP = t70Var.s();
                        }
                        j8 += (long) (iP * iU2);
                        i9++;
                        h23Var3 = h23Var2;
                        jArr3 = jArr5;
                    }
                    h23Var = h23Var2;
                    h23Var.h(this.b.c);
                }
                ki3VarB = null;
                h23Var = h23Var2;
                h23Var.h(this.b.c);
            } else {
                h23Var = h23Var3;
                j2 = 1000000;
                h23Var.f = 0;
                ki3VarB = null;
            }
            jt3 jt3Var = this.i;
            long j10 = h23Var.d;
            if (jt3Var == null) {
                whVar = null;
                break;
            }
            int length = jt3Var.a.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    whVar = null;
                    break;
                }
                et3[] et3VarArr = jt3Var.a;
                et3 et3Var = et3VarArr[i10];
                if (et3Var instanceof aw3) {
                    aw3 aw3Var = (aw3) et3Var;
                    int length2 = et3VarArr.length;
                    int i11 = 0;
                    while (true) {
                        if (i11 >= length2) {
                            jE = -9223372036854775807L;
                            break;
                        }
                        et3 et3Var2 = jt3Var.a[i11];
                        if (et3Var2 instanceof nh5) {
                            nh5 nh5Var = (nh5) et3Var2;
                            if (nh5Var.a.equals("TLEN")) {
                                jE = up3.e(Long.parseLong(nh5Var.c));
                                break;
                            }
                        }
                        i11++;
                    }
                    int length3 = aw3Var.e.length;
                    int i12 = length3 + 1;
                    long[] jArr6 = new long[i12];
                    long[] jArr7 = new long[i12];
                    jArr6[0] = j10;
                    jArr7[0] = 0;
                    for (int i13 = 1; i13 <= length3; i13++) {
                        int i14 = i13 - 1;
                        j10 += (long) (aw3Var.c + aw3Var.e[i14]);
                        j3 += (long) (aw3Var.d + aw3Var.f[i14]);
                        jArr6[i13] = j10;
                        jArr7[i13] = j3;
                    }
                    whVar = new wh(jE, jArr6, jArr7);
                    break;
                }
                i10++;
            }
            if (this.o) {
                ki3VarB2 = new h73();
            } else {
                if (whVar != null) {
                    ki3Var = whVar;
                } else if (ki3VarB != null) {
                    ki3Var = ki3VarB;
                }
                ki3VarB2 = ki3Var != null ? ki3Var : b(fj5Var);
            }
            this.n = ki3VarB2;
            ((a84) this.e).m(ki3VarB2);
            ad3 ad3Var = this.g;
            s54 s54Var = new s54();
            ll2 ll2Var4 = this.b;
            s54Var.k = ll2Var4.b;
            s54Var.l = ConstantsKt.DEFAULT_BLOCK_SIZE;
            s54Var.x = ll2Var4.e;
            s54Var.y = ll2Var4.d;
            vx vxVar3 = this.c;
            s54Var.A = vxVar3.a;
            s54Var.B = vxVar3.b;
            s54Var.i = this.i;
            ad3Var.a(new th4(s54Var));
            this.l = h23Var.d;
        } else {
            j = -9223372036854775807L;
            j2 = 1000000;
            long j11 = this.l;
            if (j11 != 0) {
                h23 h23Var4 = (h23) fj5Var;
                long j12 = h23Var4.d;
                if (j12 < j11) {
                    h23Var4.h((int) (j11 - j12));
                }
            }
        }
        if (this.m == 0) {
            h23 h23Var5 = (h23) fj5Var;
            h23Var5.f = 0;
            if (!i(fj5Var)) {
                this.a.l(0);
                int iA4 = this.a.a();
                if (((-128000) & iA4) != (((long) this.h) & (-128000)) || uv2.a(iA4) == -1) {
                    h23Var5.h(1);
                    this.h = 0;
                    return 0;
                }
                this.b.a(iA4);
                if (this.j == j) {
                    this.j = this.n.a(h23Var5.d);
                }
                this.m = this.b.c;
            }
            return -1;
        }
        int iB = this.g.b(fj5Var, this.m, true);
        if (iB == -1) {
            return -1;
        }
        int i15 = this.m - iB;
        this.m = i15;
        if (i15 > 0) {
            return 0;
        }
        ad3 ad3Var2 = this.g;
        long j13 = this.k;
        long j14 = this.j;
        ll2 ll2Var5 = this.b;
        ad3Var2.c(((j13 * j2) / ((long) ll2Var5.d)) + j14, 1, ll2Var5.c, 0, null);
        this.k += (long) this.b.g;
        this.m = 0;
        return 0;
    }

    @Override // com.snap.camerakit.internal.f95
    public final void e(long j, long j2) {
        this.h = 0;
        this.j = -9223372036854775807L;
        this.k = 0L;
        this.m = 0;
    }

    public final boolean g(fj5 fj5Var, boolean z) throws z11, EOFException, InterruptedIOException {
        int i;
        int i2;
        int iA;
        int i3 = z ? 32768 : 131072;
        h23 h23Var = (h23) fj5Var;
        h23Var.f = 0;
        if (h23Var.d == 0) {
            jt3 jt3VarA = this.d.a(fj5Var, null);
            this.i = jt3VarA;
            if (jt3VarA != null) {
                this.c.a(jt3VarA);
            }
            i = (int) (h23Var.d + ((long) h23Var.f));
            if (!z) {
                h23Var.h(i);
            }
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = i2;
        int i5 = i4;
        while (true) {
            if (i(fj5Var)) {
                if (i4 > 0) {
                    break;
                }
                throw new EOFException();
            }
            this.a.l(0);
            int iA2 = this.a.a();
            if ((i2 == 0 || ((-128000) & iA2) == (((long) i2) & (-128000))) && (iA = uv2.a(iA2)) != -1) {
                i4++;
                if (i4 != 1) {
                    if (i4 == 4) {
                        break;
                    }
                } else {
                    this.b.a(iA2);
                    i2 = iA2;
                }
                h23Var.f(iA - 4, false);
            } else {
                int i6 = i5 + 1;
                if (i5 == i3) {
                    if (z) {
                        return false;
                    }
                    throw new z11("Searched too many bytes.", null, true, 1);
                }
                if (z) {
                    h23Var.f = 0;
                    h23Var.f(i + i6, false);
                } else {
                    h23Var.h(1);
                }
                i4 = 0;
                i5 = i6;
                i2 = 0;
            }
        }
        if (z) {
            h23Var.h(i + i5);
        } else {
            h23Var.f = 0;
        }
        this.h = i2;
        return true;
    }

    public final boolean i(fj5 fj5Var) {
        ki3 ki3Var = this.n;
        if (ki3Var != null) {
            long jB = ki3Var.b();
            if (jB != -1) {
                h23 h23Var = (h23) fj5Var;
                if (h23Var.d + ((long) h23Var.f) > jB - 4) {
                    return true;
                }
            }
        }
        try {
            return !((h23) fj5Var).g(this.a.a, 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }
}
