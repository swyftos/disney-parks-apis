package com.snap.camerakit.internal;

import android.util.Pair;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.UByte;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public final class lb2 implements f95, bd2 {
    public int i;
    public long j;
    public int k;
    public t70 l;
    public int n;
    public int o;
    public int p;
    public ct5 q;
    public l12[] r;
    public long[][] s;
    public int t;
    public long u;
    public int v;
    public int h = 0;
    public final f34 f = new f34();
    public final ArrayList g = new ArrayList();
    public final t70 d = new t70(16);
    public final ArrayDeque e = new ArrayDeque();
    public final t70 a = new t70(c26.a);
    public final t70 b = new t70(4);
    public final t70 c = new t70();
    public int m = -1;

    static {
        new x() { // from class: com.snap.camerakit.internal.jb2
            @Override // com.snap.camerakit.internal.x
            public final f95[] a() {
                return lb2.i();
            }
        };
    }

    public static /* synthetic */ ry1 f(ry1 ry1Var) {
        return ry1Var;
    }

    public static /* synthetic */ f95[] i() {
        return new f95[]{new lb2()};
    }

    @Override // com.snap.camerakit.internal.bd2
    public final boolean a() {
        return true;
    }

    @Override // com.snap.camerakit.internal.bd2
    public final zs1 b(long j) {
        long jMin;
        long jMin2;
        long j2;
        long j3;
        long j4;
        int iA;
        long j5 = j;
        l12[] l12VarArr = this.r;
        l12VarArr.getClass();
        if (l12VarArr.length == 0) {
            ox2 ox2Var = ox2.c;
            return new zs1(ox2Var, ox2Var);
        }
        int i = this.t;
        if (i != -1) {
            xn3 xn3Var = this.r[i].b;
            int iS = up3.s(xn3Var.f, j5, false);
            while (true) {
                if (iS < 0) {
                    iS = -1;
                    break;
                }
                if ((xn3Var.g[iS] & 1) != 0) {
                    break;
                }
                iS--;
            }
            if (iS == -1) {
                iS = xn3Var.a(j5);
            }
            if (iS == -1) {
                ox2 ox2Var2 = ox2.c;
                return new zs1(ox2Var2, ox2Var2);
            }
            long j6 = xn3Var.f[iS];
            jMin = xn3Var.c[iS];
            if (j6 >= j5 || iS >= xn3Var.b - 1 || (iA = xn3Var.a(j5)) == -1 || iA == iS) {
                j4 = -1;
                j2 = -9223372036854775807L;
            } else {
                j2 = xn3Var.f[iA];
                j4 = xn3Var.c[iA];
            }
            jMin2 = j4;
            j5 = j6;
        } else {
            jMin = LongCompanionObject.MAX_VALUE;
            jMin2 = -1;
            j2 = -9223372036854775807L;
        }
        int i2 = 0;
        while (true) {
            l12[] l12VarArr2 = this.r;
            if (i2 >= l12VarArr2.length) {
                break;
            }
            if (i2 != this.t) {
                xn3 xn3Var2 = l12VarArr2[i2].b;
                int iS2 = up3.s(xn3Var2.f, j5, false);
                while (true) {
                    if (iS2 < 0) {
                        j3 = -9223372036854775807L;
                        iS2 = -1;
                        break;
                    }
                    j3 = -9223372036854775807L;
                    if ((xn3Var2.g[iS2] & 1) != 0) {
                        break;
                    }
                    iS2--;
                }
                if (iS2 == -1) {
                    iS2 = xn3Var2.a(j5);
                }
                if (iS2 != -1) {
                    jMin = Math.min(xn3Var2.c[iS2], jMin);
                }
                if (j2 != j3) {
                    int iS3 = up3.s(xn3Var2.f, j2, false);
                    while (true) {
                        if (iS3 < 0) {
                            iS3 = -1;
                            break;
                        }
                        if ((xn3Var2.g[iS3] & 1) != 0) {
                            break;
                        }
                        iS3--;
                    }
                    if (iS3 == -1) {
                        iS3 = xn3Var2.a(j2);
                    }
                    if (iS3 != -1) {
                        jMin2 = Math.min(xn3Var2.c[iS3], jMin2);
                    }
                }
            }
            i2++;
        }
        ox2 ox2Var3 = new ox2(j5, jMin);
        return j2 == -9223372036854775807L ? new zs1(ox2Var3, ox2Var3) : new zs1(ox2Var3, new ox2(j2, jMin2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v8 */
    @Override // com.snap.camerakit.internal.f95
    public final boolean c(h23 h23Var) throws EOFException, InterruptedIOException {
        boolean z;
        long j;
        int i;
        long j2 = h23Var.c;
        long j3 = -1;
        int i2 = (j2 > (-1L) ? 1 : (j2 == (-1L) ? 0 : -1));
        long j4 = 4096;
        if (i2 != 0 && j2 <= 4096) {
            j4 = j2;
        }
        int i3 = (int) j4;
        t70 t70Var = new t70(64);
        ?? r8 = 0;
        int i4 = 0;
        boolean z2 = false;
        while (true) {
            if (i4 < i3) {
                t70Var.h(8);
                if (h23Var.g(t70Var.a, r8, 8, true)) {
                    long jQ = t70Var.q();
                    int iA = t70Var.a();
                    if (jQ == 1) {
                        h23Var.g(t70Var.a, 8, 8, r8);
                        t70Var.j(16);
                        long j5 = j3;
                        i = 16;
                        jQ = t70Var.m();
                        j = j5;
                        i4 = i4;
                    } else {
                        if (jQ == 0) {
                            j = j3;
                            long j6 = h23Var.c;
                            if (j6 != j) {
                                jQ = (j6 - (h23Var.d + ((long) h23Var.f))) + ((long) 8);
                            }
                            i = 8;
                        } else {
                            j = j3;
                        }
                        i = 8;
                    }
                    long j7 = i;
                    if (jQ < j7) {
                        return false;
                    }
                    int i5 = i4 + i;
                    if (iA == 1836019574) {
                        i3 += (int) jQ;
                        if (i2 != 0 && i3 > j2) {
                            i3 = (int) j2;
                        }
                        i4 = i5;
                    } else {
                        if (iA == 1836019558 || iA == 1836475768) {
                            z = true;
                            return z2 && !z;
                        }
                        long j8 = jQ;
                        int i6 = i2;
                        if ((((long) i5) + j8) - j7 < i3) {
                            int i7 = (int) (j8 - j7);
                            i4 = i5 + i7;
                            if (iA == 1718909296) {
                                if (i7 < 8) {
                                    return false;
                                }
                                t70Var.h(i7);
                                h23Var.g(t70Var.a, 0, i7, false);
                                int i8 = i7 / 4;
                                for (int i9 = 0; i9 < i8; i9++) {
                                    if (i9 != 1) {
                                        int iA2 = t70Var.a();
                                        if ((iA2 >>> 8) != 3368816) {
                                            int[] iArr = bq2.a;
                                            int i10 = 0;
                                            while (true) {
                                                if (i10 >= 29) {
                                                    continue;
                                                } else if (iArr[i10] != iA2) {
                                                    i10++;
                                                }
                                            }
                                        }
                                        z2 = true;
                                        break;
                                    }
                                    t70Var.l(t70Var.b + 4);
                                }
                                if (!z2) {
                                    return false;
                                }
                            } else if (i7 != 0) {
                                h23Var.f(i7, false);
                            }
                            i2 = i6;
                        }
                    }
                    j3 = j;
                    r8 = 0;
                }
            }
            z = false;
            if (z2) {
                return false;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x008e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.snap.camerakit.internal.f95
    public final int d(fj5 fj5Var, rd rdVar) throws z11, EOFException, InterruptedIOException {
        long j;
        char c;
        ArrayList arrayList;
        boolean z;
        ng0 ng0Var;
        while (true) {
            int i = this.h;
            RuntimeException runtimeException = null;
            if (i == 0) {
                if (this.k == 0) {
                    if (!((h23) fj5Var).i(this.d.a, 0, 8, true)) {
                        return -1;
                    }
                    this.k = 8;
                    this.d.l(0);
                    this.j = this.d.q();
                    this.i = this.d.a();
                }
                long j2 = this.j;
                if (j2 == 1) {
                    ((h23) fj5Var).i(this.d.a, 8, 8, false);
                    this.k += 8;
                    this.j = this.d.t();
                } else if (j2 == 0) {
                    h23 h23Var = (h23) fj5Var;
                    long j3 = h23Var.c;
                    if (j3 == -1 && (ng0Var = (ng0) this.e.peek()) != null) {
                        j3 = ng0Var.b;
                    }
                    if (j3 != -1) {
                        this.j = (j3 - h23Var.d) + ((long) this.k);
                    }
                }
                long j4 = this.j;
                int i2 = this.k;
                long j5 = i2;
                if (j4 < j5) {
                    throw new z11("Atom size less than header length (unsupported).", null, false, 1);
                }
                int i3 = this.i;
                if (i3 == 1836019574 || i3 == 1953653099 || i3 == 1835297121 || i3 == 1835626086 || i3 == 1937007212 || i3 == 1701082227 || i3 == 1835365473) {
                    h23 h23Var2 = (h23) fj5Var;
                    long j6 = (h23Var2.d + j4) - j5;
                    if (j4 != j5 && i3 == 1835365473) {
                        this.c.h(8);
                        h23Var2.g(this.c.a, 0, 8, false);
                        t70 t70Var = this.c;
                        byte[] bArr = gp2.a;
                        int i4 = t70Var.b;
                        int i5 = i4 + 4;
                        t70Var.l(i5);
                        if (t70Var.a() != 1751411826) {
                            i4 = i5;
                        }
                        t70Var.l(i4);
                        h23Var2.h(this.c.b);
                        h23Var2.f = 0;
                    }
                    this.e.push(new ng0(this.i, j6));
                    if (this.j == this.k) {
                        h(j6);
                    } else {
                        this.h = 0;
                        this.k = 0;
                    }
                } else if (i3 == 1835296868 || i3 == 1836476516 || i3 == 1751411826 || i3 == 1937011556 || i3 == 1937011827 || i3 == 1937011571 || i3 == 1668576371 || i3 == 1701606260 || i3 == 1937011555 || i3 == 1937011578 || i3 == 1937013298 || i3 == 1937007471 || i3 == 1668232756 || i3 == 1953196132 || i3 == 1718909296 || i3 == 1969517665 || i3 == 1801812339 || i3 == 1768715124) {
                    if (i2 != 8) {
                        throw new IllegalStateException();
                    }
                    if (j4 > 2147483647L) {
                        throw new IllegalStateException();
                    }
                    t70 t70Var2 = new t70((int) j4);
                    System.arraycopy(this.d.a, 0, t70Var2.a, 0, 8);
                    this.l = t70Var2;
                    this.h = 1;
                } else {
                    long j7 = ((h23) fj5Var).d;
                    this.l = null;
                    this.h = 1;
                }
            } else {
                if (i != 1) {
                    if (i == 2) {
                        h23 h23Var3 = (h23) fj5Var;
                        long j8 = h23Var3.d;
                        if (this.m == -1) {
                            boolean z2 = true;
                            boolean z3 = true;
                            int i6 = 0;
                            int i7 = -1;
                            int i8 = -1;
                            long j9 = LongCompanionObject.MAX_VALUE;
                            long j10 = LongCompanionObject.MAX_VALUE;
                            long j11 = LongCompanionObject.MAX_VALUE;
                            while (true) {
                                l12[] l12VarArr = this.r;
                                int i9 = up3.a;
                                if (i6 >= l12VarArr.length) {
                                    break;
                                }
                                l12 l12Var = l12VarArr[i6];
                                int i10 = l12Var.e;
                                xn3 xn3Var = l12Var.b;
                                if (i10 != xn3Var.b) {
                                    long j12 = xn3Var.c[i10];
                                    long j13 = this.s[i6][i10];
                                    long j14 = j12 - j8;
                                    boolean z4 = j14 < 0 || j14 >= 262144;
                                    if ((!z4 && z2) || (z4 == z2 && j14 < j11)) {
                                        i8 = i6;
                                        z2 = z4;
                                        j11 = j14;
                                        j10 = j13;
                                    }
                                    if (j13 < j9) {
                                        i7 = i6;
                                        z3 = z4;
                                        j9 = j13;
                                    }
                                }
                                i6++;
                            }
                            j = 262144;
                            if (j9 == LongCompanionObject.MAX_VALUE || !z3 || j10 < j9 + 10485760) {
                                i7 = i8;
                            }
                            this.m = i7;
                            if (i7 == -1) {
                                return -1;
                            }
                        } else {
                            j = 262144;
                        }
                        l12[] l12VarArr2 = this.r;
                        int i11 = up3.a;
                        l12 l12Var2 = l12VarArr2[this.m];
                        m63 m63Var = l12Var2.c;
                        int i12 = l12Var2.e;
                        xn3 xn3Var2 = l12Var2.b;
                        long j15 = xn3Var2.c[i12];
                        int i13 = xn3Var2.d[i12];
                        qf qfVar = l12Var2.d;
                        long j16 = (j15 - j8) + ((long) this.n);
                        if (j16 < 0 || j16 >= j) {
                            rdVar.a = j15;
                            return 1;
                        }
                        if (l12Var2.a.g == 1) {
                            j16 += 8;
                            i13 -= 8;
                        }
                        h23Var3.h((int) j16);
                        ry1 ry1Var = l12Var2.a;
                        int i14 = ry1Var.j;
                        if (i14 == 0) {
                            if ("audio/ac4".equals(ry1Var.f.l)) {
                                if (this.o == 0) {
                                    t70 t70Var3 = this.c;
                                    t70Var3.h(7);
                                    byte[] bArr2 = t70Var3.a;
                                    bArr2[0] = -84;
                                    bArr2[1] = 64;
                                    bArr2[2] = -1;
                                    bArr2[3] = -1;
                                    bArr2[4] = (byte) ((i13 >> 16) & 255);
                                    bArr2[5] = (byte) ((i13 >> 8) & 255);
                                    bArr2[6] = (byte) (i13 & 255);
                                    m63Var.g(7, this.c);
                                    this.o += 7;
                                }
                                i13 += 7;
                            } else if (qfVar != null) {
                                qfVar.b(fj5Var);
                            }
                            while (true) {
                                int i15 = this.o;
                                if (i15 >= i13) {
                                    break;
                                }
                                int iB = m63Var.b(fj5Var, i13 - i15, false);
                                this.n += iB;
                                this.o += iB;
                                this.p -= iB;
                            }
                        } else {
                            byte[] bArr3 = this.b.a;
                            ?? r11 = 0;
                            bArr3[0] = 0;
                            bArr3[1] = 0;
                            bArr3[2] = 0;
                            int i16 = 4 - i14;
                            while (this.o < i13) {
                                int i17 = this.p;
                                if (i17 == 0) {
                                    h23Var3.i(bArr3, i16, i14, r11);
                                    this.n += i14;
                                    this.b.l(r11);
                                    int iA = this.b.a();
                                    if (iA < 0) {
                                        throw new z11("Invalid NAL length", null, true, 1);
                                    }
                                    this.p = iA;
                                    this.a.l(r11);
                                    m63Var.g(4, this.a);
                                    this.o += 4;
                                    i13 += i16;
                                } else {
                                    int iB2 = m63Var.b(fj5Var, i17, r11);
                                    this.n += iB2;
                                    this.o += iB2;
                                    this.p -= iB2;
                                }
                                r11 = 0;
                            }
                        }
                        int i18 = i13;
                        xn3 xn3Var3 = l12Var2.b;
                        long j17 = xn3Var3.f[i12];
                        int i19 = xn3Var3.g[i12];
                        if (qfVar != null) {
                            qfVar.a(m63Var, j17, i19, i18, 0, null);
                            if (i12 + 1 == l12Var2.b.b && qfVar.c > 0) {
                                m63Var.c(qfVar.d, qfVar.e, qfVar.f, qfVar.g, null);
                                qfVar.c = 0;
                            }
                        } else {
                            m63Var.c(j17, i19, i18, 0, null);
                        }
                        l12Var2.e++;
                        this.m = -1;
                        this.n = 0;
                        this.o = 0;
                        this.p = 0;
                        return 0;
                    }
                    if (i != 3) {
                        throw new IllegalStateException();
                    }
                    f34 f34Var = this.f;
                    ArrayList arrayList2 = this.g;
                    int i20 = f34Var.b;
                    if (i20 == 0) {
                        long j18 = ((h23) fj5Var).c;
                        rdVar.a = (j18 == -1 || j18 < 8) ? 0L : j18 - 8;
                        f34Var.b = 1;
                    } else if (i20 == 1) {
                        t70 t70Var4 = new t70(8);
                        h23 h23Var4 = (h23) fj5Var;
                        h23Var4.i(t70Var4.a, 0, 8, false);
                        f34Var.c = t70Var4.e() + 8;
                        if (t70Var4.a() != 1397048916) {
                            rdVar.a = 0L;
                        } else {
                            rdVar.a = h23Var4.d - ((long) (f34Var.c - 12));
                            f34Var.b = 2;
                        }
                    } else if (i20 == 2) {
                        h23 h23Var5 = (h23) fj5Var;
                        long j19 = h23Var5.c;
                        int i21 = f34Var.c - 20;
                        t70 t70Var5 = new t70(i21);
                        h23Var5.i(t70Var5.a, 0, i21, false);
                        for (int i22 = 0; i22 < i21 / 12; i22++) {
                            t70Var5.l(t70Var5.b + 2);
                            byte[] bArr4 = t70Var5.a;
                            int i23 = t70Var5.b;
                            int i24 = i23 + 1;
                            t70Var5.b = i24;
                            int i25 = bArr4[i23] & UByte.MAX_VALUE;
                            t70Var5.b = i23 + 2;
                            short s = (short) (((bArr4[i24] & UByte.MAX_VALUE) << 8) | i25);
                            if (s == 2192 || s == 2816) {
                                f34Var.a.add(new cs3(t70Var5.e(), (j19 - ((long) f34Var.c)) - ((long) t70Var5.e())));
                            } else if (s == 2817) {
                                f34Var.a.add(new cs3(t70Var5.e(), (j19 - ((long) f34Var.c)) - ((long) t70Var5.e())));
                            } else if (s == 2819 || s == 2820) {
                                f34Var.a.add(new cs3(t70Var5.e(), (j19 - ((long) f34Var.c)) - ((long) t70Var5.e())));
                            } else {
                                t70Var5.l(i23 + 10);
                            }
                        }
                        if (f34Var.a.isEmpty()) {
                            rdVar.a = 0L;
                        } else {
                            f34Var.b = 3;
                            rdVar.a = ((cs3) f34Var.a.get(0)).a;
                        }
                    } else {
                        if (i20 != 3) {
                            throw new IllegalStateException();
                        }
                        h23 h23Var6 = (h23) fj5Var;
                        long j20 = h23Var6.d;
                        int i26 = (int) ((h23Var6.c - j20) - ((long) f34Var.c));
                        byte[] bArr5 = new byte[i26];
                        h23Var6.i(bArr5, 0, i26, false);
                        int i27 = 0;
                        while (i27 < f34Var.a.size()) {
                            cs3 cs3Var = (cs3) f34Var.a.get(i27);
                            ArrayList arrayList3 = arrayList2;
                            int i28 = (int) (cs3Var.a - j20);
                            if (i28 < 0 || i28 > i26) {
                                throw new IllegalArgumentException();
                            }
                            int i29 = i28 + 4;
                            if (i29 < 0 || i29 > i26) {
                                throw new IllegalArgumentException();
                            }
                            int i30 = i28 + 7;
                            int i31 = ((bArr5[i28 + 6] & UByte.MAX_VALUE) << 16) | (bArr5[i29] & UByte.MAX_VALUE) | ((bArr5[i28 + 5] & UByte.MAX_VALUE) << 8);
                            int i32 = i28 + 8;
                            int i33 = i31 | ((bArr5[i30] & UByte.MAX_VALUE) << 24);
                            Charset charset = ox0.b;
                            String str = new String(bArr5, i32, i33, charset);
                            int i34 = i32 + i33;
                            switch (str) {
                                case "SlowMotion_Data":
                                    c = 2192;
                                    break;
                                case "Super_SlowMotion_Edit_Data":
                                    c = 2819;
                                    break;
                                case "Super_SlowMotion_Data":
                                    c = 2816;
                                    break;
                                case "Super_SlowMotion_Deflickering_On":
                                    c = 2820;
                                    break;
                                case "Super_SlowMotion_BGM":
                                    c = 2817;
                                    break;
                                default:
                                    throw new z11("Invalid SEF name", runtimeException, true, 1);
                            }
                            int i35 = cs3Var.b - (i33 + 8);
                            if (c == 2192) {
                                ArrayList arrayList4 = new ArrayList();
                                String str2 = new String(bArr5, i34, i35, charset);
                                q03 q03Var = f34.e;
                                q03Var.getClass();
                                fg2 fg2Var = new fg2(q03Var.b, q03Var, str2);
                                ArrayList arrayList5 = new ArrayList();
                                while (fg2Var.hasNext()) {
                                    arrayList5.add(fg2Var.next());
                                }
                                List listUnmodifiableList = Collections.unmodifiableList(arrayList5);
                                for (int i36 = 0; i36 < listUnmodifiableList.size(); i36++) {
                                    q03 q03Var2 = f34.d;
                                    CharSequence charSequence = (CharSequence) listUnmodifiableList.get(i36);
                                    q03Var2.getClass();
                                    charSequence.getClass();
                                    fg2 fg2Var2 = new fg2(q03Var2.b, q03Var2, charSequence);
                                    ArrayList arrayList6 = new ArrayList();
                                    while (fg2Var2.hasNext()) {
                                        arrayList6.add(fg2Var2.next());
                                    }
                                    List listUnmodifiableList2 = Collections.unmodifiableList(arrayList6);
                                    if (listUnmodifiableList2.size() != 3) {
                                        throw new z11(null, null, true, 1);
                                    }
                                    try {
                                        arrayList4.add(new za5(1 << (Integer.parseInt((String) listUnmodifiableList2.get(2)) - 1), Long.parseLong((String) listUnmodifiableList2.get(0)), Long.parseLong((String) listUnmodifiableList2.get(1))));
                                    } catch (NumberFormatException e) {
                                        throw new z11(null, e, true, 1);
                                    }
                                }
                                arrayList = arrayList3;
                                arrayList.add(new ab5(arrayList4));
                            } else {
                                if (c != 2816 && c != 2817 && c != 2819 && c != 2820) {
                                    throw new IllegalStateException();
                                }
                                arrayList = arrayList3;
                            }
                            i27++;
                            arrayList2 = arrayList;
                            runtimeException = null;
                        }
                        rdVar.a = 0L;
                    }
                    if (rdVar.a == 0) {
                        this.h = 0;
                        this.k = 0;
                    }
                    return 1;
                }
                long j21 = this.j;
                int i37 = this.k;
                long j22 = j21 - ((long) i37);
                h23 h23Var7 = (h23) fj5Var;
                long j23 = h23Var7.d + j22;
                t70 t70Var6 = this.l;
                if (t70Var6 != null) {
                    h23Var7.i(t70Var6.a, i37, (int) j22, false);
                    if (this.i == 1718909296) {
                        t70Var6.l(8);
                        int iA2 = t70Var6.a();
                        int i38 = iA2 != 1751476579 ? iA2 != 1903435808 ? 0 : 1 : 2;
                        if (i38 == 0) {
                            t70Var6.l(t70Var6.b + 4);
                            do {
                                if (t70Var6.c - t70Var6.b <= 0) {
                                    i38 = 0;
                                    break;
                                }
                                int iA3 = t70Var6.a();
                                i38 = iA3 != 1751476579 ? iA3 != 1903435808 ? 0 : 1 : 2;
                            } while (i38 == 0);
                        }
                        this.v = i38;
                    } else if (!this.e.isEmpty()) {
                        ((ng0) this.e.peek()).c.add(new ar0(this.i, t70Var6));
                    }
                } else {
                    if (j22 < 262144) {
                        h23Var7.h((int) j22);
                    } else {
                        rdVar.a = j23;
                        z = true;
                    }
                    h(j23);
                    if (z && this.h != 2) {
                        return 1;
                    }
                }
                z = false;
                h(j23);
                if (z) {
                    continue;
                }
            }
        }
    }

    @Override // com.snap.camerakit.internal.f95
    public final void e(long j, long j2) {
        this.e.clear();
        this.k = 0;
        this.m = -1;
        this.n = 0;
        this.o = 0;
        this.p = 0;
        if (j == 0) {
            if (this.h != 3) {
                this.h = 0;
                this.k = 0;
                return;
            } else {
                f34 f34Var = this.f;
                f34Var.a.clear();
                f34Var.b = 0;
                this.g.clear();
                return;
            }
        }
        l12[] l12VarArr = this.r;
        if (l12VarArr != null) {
            for (l12 l12Var : l12VarArr) {
                xn3 xn3Var = l12Var.b;
                int iS = up3.s(xn3Var.f, j2, false);
                while (true) {
                    if (iS < 0) {
                        iS = -1;
                        break;
                    } else if ((xn3Var.g[iS] & 1) != 0) {
                        break;
                    } else {
                        iS--;
                    }
                }
                if (iS == -1) {
                    iS = xn3Var.a(j2);
                }
                l12Var.e = iS;
                qf qfVar = l12Var.d;
                if (qfVar != null) {
                    qfVar.b = false;
                    qfVar.c = 0;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:127:0x0241 A[Catch: all -> 0x00ca, TRY_LEAVE, TryCatch #0 {all -> 0x00ca, blocks: (B:31:0x00ae, B:33:0x00be, B:38:0x00d5, B:40:0x00db, B:43:0x00e3, B:44:0x00eb, B:36:0x00cd, B:47:0x00fa, B:50:0x0107, B:53:0x0114, B:56:0x0124, B:59:0x0131, B:62:0x013c, B:65:0x0149, B:68:0x0156, B:71:0x0163, B:74:0x0170, B:77:0x017d, B:80:0x018a, B:83:0x0199, B:86:0x01a7, B:89:0x01b4, B:92:0x01c1, B:127:0x0241, B:93:0x01c7, B:95:0x01d0, B:108:0x01f3, B:111:0x0200, B:114:0x020c, B:117:0x0218, B:120:0x0224, B:123:0x0230, B:126:0x023a, B:129:0x0259, B:130:0x0260), top: B:297:0x00ae }] */
    /* JADX WARN: Code duplicated, block: B:205:0x043f  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e0  */
    /* JADX WARN: Instruction removed from duplicated block: B:127:0x0241, please report this as an issue */
    public final void g(ng0 ng0Var) throws z11 {
        int i;
        int i2;
        jt3 jt3Var;
        jt3 jt3Var2;
        jt3 jt3Var3;
        jt3 jt3Var4;
        ct5 ct5Var;
        int i3;
        int i4;
        int i5;
        jt3 jt3Var5;
        char c;
        en3 en3Var;
        cs2 cs2VarF;
        int iP;
        String str;
        ArrayList arrayList = new ArrayList();
        boolean z = this.v == 1;
        vx vxVar = new vx();
        ar0 ar0VarC = ng0Var.c(1969517665);
        int i6 = 1768715124;
        int i7 = 1751411826;
        int i8 = 1835365473;
        int i9 = 8;
        if (ar0VarC != null) {
            byte[] bArr = gp2.a;
            t70 t70Var = ar0VarC.b;
            t70Var.l(8);
            jt3 jt3Var6 = null;
            jt3 jt3Var7 = null;
            while (true) {
                int i10 = 12;
                int i11 = t70Var.c;
                int i12 = t70Var.b;
                if (i11 - i12 < i9) {
                    break;
                }
                int iA = t70Var.a();
                int i13 = i9;
                int iA2 = t70Var.a();
                if (iA2 == i8) {
                    t70Var.l(i12);
                    int i14 = i12 + iA;
                    t70Var.l(t70Var.b + 8);
                    int i15 = t70Var.b;
                    int i16 = i15 + 4;
                    t70Var.l(i16);
                    if (t70Var.a() != i7) {
                        i15 = i16;
                    }
                    t70Var.l(i15);
                    while (true) {
                        int i17 = t70Var.b;
                        if (i17 < i14) {
                            int iA3 = t70Var.a();
                            if (t70Var.a() == i6) {
                                t70Var.l(i17);
                                int i18 = i17 + iA3;
                                t70Var.l(t70Var.b + 8);
                                ArrayList arrayList2 = new ArrayList();
                                while (true) {
                                    int i19 = t70Var.b;
                                    if (i19 >= i18) {
                                        break;
                                    }
                                    int iA4 = t70Var.a() + i19;
                                    int iA5 = t70Var.a();
                                    int i20 = (iA5 >> 24) & 255;
                                    int i21 = i18;
                                    if (i20 == 169 || i20 == 253) {
                                        int i22 = 16777215 & iA5;
                                        if (i22 == 6516084) {
                                            cs2VarF = nk2.b(iA5, t70Var);
                                        } else if (i22 == 7233901 || i22 == 7631467) {
                                            cs2VarF = nk2.f(iA5, t70Var, "TIT2");
                                        } else if (i22 == 6516589 || i22 == 7828084) {
                                            cs2VarF = nk2.f(iA5, t70Var, "TCOM");
                                        } else if (i22 == 6578553) {
                                            cs2VarF = nk2.f(iA5, t70Var, "TDRC");
                                        } else if (i22 == 4280916) {
                                            cs2VarF = nk2.f(iA5, t70Var, "TPE1");
                                        } else if (i22 == 7630703) {
                                            cs2VarF = nk2.f(iA5, t70Var, "TSSE");
                                        } else if (i22 == 6384738) {
                                            cs2VarF = nk2.f(iA5, t70Var, "TALB");
                                        } else if (i22 == 7108978) {
                                            cs2VarF = nk2.f(iA5, t70Var, "USLT");
                                        } else if (i22 == 6776174) {
                                            cs2VarF = nk2.f(iA5, t70Var, "TCON");
                                        } else if (i22 == 6779504) {
                                            cs2VarF = nk2.f(iA5, t70Var, "TIT1");
                                        } else {
                                            LogInstrumentation.d("MetadataUtil", "Skipped unknown metadata entry: " + y01.a(iA5));
                                            t70Var.l(iA4);
                                            cs2VarF = null;
                                        }
                                        t70Var.l(iA4);
                                    } else {
                                        if (iA5 == 1735291493) {
                                            try {
                                                t70Var.l(t70Var.b + 4);
                                                if (t70Var.a() == 1684108385) {
                                                    t70Var.l(t70Var.b + 8);
                                                    iP = t70Var.p();
                                                } else {
                                                    LogInstrumentation.w("MetadataUtil", "Failed to parse uint8 attribute value");
                                                    iP = -1;
                                                }
                                                if (iP > 0) {
                                                    String[] strArr = nk2.a;
                                                    if (iP <= 192) {
                                                        str = strArr[iP - 1];
                                                    } else {
                                                        str = null;
                                                    }
                                                } else {
                                                    str = null;
                                                }
                                                if (str != null) {
                                                    cs2VarF = new nh5("TCON", null, str);
                                                } else {
                                                    LogInstrumentation.w("MetadataUtil", "Failed to parse standard genre code");
                                                    cs2VarF = null;
                                                }
                                            } catch (Throwable th) {
                                                t70Var.l(iA4);
                                                throw th;
                                            }
                                        } else if (iA5 == 1684632427) {
                                            cs2VarF = nk2.c(iA5, t70Var, "TPOS");
                                        } else if (iA5 == 1953655662) {
                                            cs2VarF = nk2.c(iA5, t70Var, "TRCK");
                                        } else if (iA5 == 1953329263) {
                                            cs2VarF = nk2.a(iA5, "TBPM", t70Var, true, false);
                                        } else if (iA5 == 1668311404) {
                                            cs2VarF = nk2.a(iA5, "TCMP", t70Var, true, true);
                                        } else if (iA5 == 1668249202) {
                                            cs2VarF = nk2.d(t70Var);
                                        } else if (iA5 == 1631670868) {
                                            cs2VarF = nk2.f(iA5, t70Var, "TPE2");
                                        } else if (iA5 == 1936682605) {
                                            cs2VarF = nk2.f(iA5, t70Var, "TSOT");
                                        } else if (iA5 == 1936679276) {
                                            cs2VarF = nk2.f(iA5, t70Var, "TSO2");
                                        } else if (iA5 == 1936679282) {
                                            cs2VarF = nk2.f(iA5, t70Var, "TSOA");
                                        } else if (iA5 == 1936679265) {
                                            cs2VarF = nk2.f(iA5, t70Var, "TSOP");
                                        } else if (iA5 == 1936679791) {
                                            cs2VarF = nk2.f(iA5, t70Var, "TSOC");
                                        } else if (iA5 == 1920233063) {
                                            cs2VarF = nk2.a(iA5, "ITUNESADVISORY", t70Var, false, false);
                                        } else if (iA5 == 1885823344) {
                                            cs2VarF = nk2.a(iA5, "ITUNESGAPLESS", t70Var, false, true);
                                        } else if (iA5 == 1936683886) {
                                            cs2VarF = nk2.f(iA5, t70Var, "TVSHOWSORT");
                                        } else if (iA5 == 1953919848) {
                                            cs2VarF = nk2.f(iA5, t70Var, "TVSHOW");
                                        } else if (iA5 == 757935405) {
                                            cs2VarF = nk2.e(iA4, t70Var);
                                        } else {
                                            LogInstrumentation.d("MetadataUtil", "Skipped unknown metadata entry: " + y01.a(iA5));
                                            t70Var.l(iA4);
                                            cs2VarF = null;
                                        }
                                        t70Var.l(iA4);
                                    }
                                    if (cs2VarF != null) {
                                        arrayList2.add(cs2VarF);
                                    }
                                    i18 = i21;
                                }
                                if (!arrayList2.isEmpty()) {
                                    jt3Var6 = new jt3(arrayList2);
                                    break;
                                }
                            } else {
                                t70Var.l(i17 + iA3);
                                i6 = 1768715124;
                            }
                        }
                        jt3Var6 = null;
                        break;
                    }
                } else if (iA2 == 1936553057) {
                    t70Var.l(i12);
                    int i23 = i12 + iA;
                    t70Var.l(t70Var.b + 12);
                    while (true) {
                        int i24 = t70Var.b;
                        if (i24 < i23) {
                            int iA6 = t70Var.a();
                            if (t70Var.a() != 1935766900) {
                                t70Var.l(i24 + iA6);
                                i10 = 12;
                            } else if (iA6 >= 14) {
                                t70Var.l(t70Var.b + 5);
                                int iP2 = t70Var.p();
                                int i25 = i10;
                                if (iP2 == i25 || iP2 == 13) {
                                    float f = iP2 == i25 ? 240.0f : 120.0f;
                                    t70Var.l(t70Var.b + 1);
                                    jt3Var7 = new jt3(new lb5(t70Var.p(), f));
                                    break;
                                }
                            }
                        }
                        jt3Var7 = null;
                        break;
                    }
                }
                t70Var.l(i12 + iA);
                i9 = i13;
                i6 = 1768715124;
                i7 = 1751411826;
                i8 = 1835365473;
            }
            i = i9;
            Pair pairCreate = Pair.create(jt3Var6, jt3Var7);
            jt3Var2 = (jt3) pairCreate.first;
            jt3Var = (jt3) pairCreate.second;
            if (jt3Var2 != null) {
                vxVar.a(jt3Var2);
            }
            i2 = 1835365473;
        } else {
            i = 8;
            i2 = 1835365473;
            jt3Var = null;
            jt3Var2 = null;
        }
        ng0 ng0VarB = ng0Var.b(i2);
        char c2 = 16;
        if (ng0VarB != null) {
            byte[] bArr2 = gp2.a;
            ar0 ar0VarC2 = ng0VarB.c(1751411826);
            ar0 ar0VarC3 = ng0VarB.c(1801812339);
            ar0 ar0VarC4 = ng0VarB.c(1768715124);
            if (ar0VarC2 == null || ar0VarC3 == null || ar0VarC4 == null) {
                jt3Var3 = jt3Var2;
                jt3Var4 = null;
            } else {
                t70 t70Var2 = ar0VarC2.b;
                t70Var2.l(16);
                if (t70Var2.a() != 1835299937) {
                    jt3Var3 = jt3Var2;
                } else {
                    t70 t70Var3 = ar0VarC3.b;
                    t70Var3.l(12);
                    int iA7 = t70Var3.a();
                    String[] strArr2 = new String[iA7];
                    for (int i26 = 0; i26 < iA7; i26++) {
                        int iA8 = t70Var3.a();
                        t70Var3.l(t70Var3.b + 4);
                        strArr2[i26] = t70Var3.b(iA8 - 8, ox0.b);
                    }
                    t70 t70Var4 = ar0VarC4.b;
                    int i27 = i;
                    t70Var4.l(i27);
                    ArrayList arrayList3 = new ArrayList();
                    while (true) {
                        int i28 = t70Var4.c;
                        int i29 = t70Var4.b;
                        if (i28 - i29 <= i27) {
                            break;
                        }
                        int iA9 = t70Var4.a();
                        int iA10 = t70Var4.a() - 1;
                        if (iA10 < 0 || iA10 >= iA7) {
                            jt3Var5 = jt3Var2;
                            c = c2;
                            iA7 = iA7;
                            strArr2 = strArr2;
                            LogInstrumentation.w("AtomParsers", "Skipped metadata with unknown key index: " + iA10);
                        } else {
                            String str2 = strArr2[iA10];
                            c = c2;
                            int i30 = i29 + iA9;
                            while (true) {
                                int i31 = t70Var4.b;
                                if (i31 >= i30) {
                                    jt3Var5 = jt3Var2;
                                    en3Var = null;
                                    break;
                                }
                                int iA11 = t70Var4.a();
                                jt3Var5 = jt3Var2;
                                int i32 = i30;
                                if (t70Var4.a() == 1684108385) {
                                    int iA12 = t70Var4.a();
                                    int iA13 = t70Var4.a();
                                    int i33 = iA11 - 16;
                                    byte[] bArr3 = new byte[i33];
                                    t70Var4.d(bArr3, 0, i33);
                                    en3Var = new en3(iA13, iA12, str2, bArr3);
                                    break;
                                }
                                t70Var4.l(i31 + iA11);
                                jt3Var2 = jt3Var5;
                                i30 = i32;
                            }
                            if (en3Var != null) {
                                arrayList3.add(en3Var);
                            }
                        }
                        t70Var4.l(i29 + iA9);
                        c2 = c;
                        jt3Var2 = jt3Var5;
                        iA7 = iA7;
                        strArr2 = strArr2;
                        i27 = 8;
                    }
                    jt3Var3 = jt3Var2;
                    if (!arrayList3.isEmpty()) {
                        jt3Var4 = new jt3(arrayList3);
                    }
                }
                jt3Var4 = null;
            }
        } else {
            jt3Var3 = jt3Var2;
            jt3Var4 = null;
        }
        ArrayList arrayListE = gp2.e(ng0Var, vxVar, z, new v2() { // from class: com.snap.camerakit.internal.kb2
            @Override // com.snap.camerakit.internal.v2
            public final Object a(Object obj) {
                return lb2.f((ry1) obj);
            }
        });
        ct5 ct5Var2 = this.q;
        ct5Var2.getClass();
        int i34 = 0;
        long j = -9223372036854775807L;
        int size = -1;
        for (int size2 = arrayListE.size(); i34 < size2; size2 = size2) {
            xn3 xn3Var = (xn3) arrayListE.get(i34);
            if (xn3Var.b == 0) {
                ct5Var = ct5Var2;
            } else {
                ry1 ry1Var = xn3Var.a;
                long j2 = ry1Var.e;
                if (j2 == -9223372036854775807L) {
                    j2 = xn3Var.h;
                }
                long jMax = Math.max(j, j2);
                ct5Var = ct5Var2;
                l12 l12Var = new l12(ry1Var, xn3Var, ((a84) ct5Var).e(new an3(i34, false)));
                int i35 = "audio/true-hd".equals(ry1Var.f.l) ? xn3Var.e * 16 : xn3Var.e + 30;
                th4 th4Var = ry1Var.f;
                th4Var.getClass();
                s54 s54Var = new s54(th4Var);
                s54Var.l = i35;
                int i36 = ry1Var.b;
                if (i36 != 2 || j2 <= 0) {
                    i3 = 1;
                } else {
                    int i37 = xn3Var.b;
                    i3 = 1;
                    if (i37 > 1) {
                        s54Var.r = i37 / (j2 / 1000000.0f);
                    }
                }
                if (i36 == i3 && (i4 = vxVar.a) != -1 && (i5 = vxVar.b) != -1) {
                    s54Var.A = i4;
                    s54Var.B = i5;
                }
                jt3[] jt3VarArr = {jt3Var, this.g.isEmpty() ? null : new jt3(this.g)};
                jt3 jt3Var8 = new jt3(new et3[0]);
                if (i36 != 1) {
                    if (i36 == 2 && jt3Var4 != null) {
                        int i38 = 0;
                        while (true) {
                            et3[] et3VarArr = jt3Var4.a;
                            if (i38 >= et3VarArr.length) {
                                break;
                            }
                            et3 et3Var = et3VarArr[i38];
                            if (et3Var instanceof en3) {
                                en3 en3Var2 = (en3) et3Var;
                                if ("com.android.capture.fps".equals(en3Var2.a)) {
                                    jt3Var8 = new jt3(en3Var2);
                                    break;
                                }
                            }
                            i38++;
                        }
                    }
                } else if (jt3Var3 != null) {
                    jt3Var8 = jt3Var3;
                }
                for (int i39 = 0; i39 < 2; i39++) {
                    jt3 jt3Var9 = jt3VarArr[i39];
                    if (jt3Var9 != null) {
                        et3[] et3VarArr2 = jt3Var9.a;
                        jt3Var8.getClass();
                        if (et3VarArr2.length != 0) {
                            jt3Var8 = new jt3((et3[]) up3.r(jt3Var8.a, et3VarArr2));
                        }
                    }
                }
                if (jt3Var8.a.length > 0) {
                    s54Var.i = jt3Var8;
                }
                l12Var.c.a(new th4(s54Var));
                if (ry1Var.b == 2 && size == -1) {
                    size = arrayList.size();
                }
                arrayList.add(l12Var);
                j = jMax;
            }
            i34++;
            arrayListE = arrayListE;
            ct5Var2 = ct5Var;
        }
        ct5 ct5Var3 = ct5Var2;
        int i40 = -1;
        this.t = size;
        this.u = j;
        l12[] l12VarArr = (l12[]) arrayList.toArray(new l12[0]);
        this.r = l12VarArr;
        long[][] jArr = new long[l12VarArr.length][];
        int[] iArr = new int[l12VarArr.length];
        long[] jArr2 = new long[l12VarArr.length];
        boolean[] zArr = new boolean[l12VarArr.length];
        for (int i41 = 0; i41 < l12VarArr.length; i41++) {
            jArr[i41] = new long[l12VarArr[i41].b.b];
            jArr2[i41] = l12VarArr[i41].b.f[0];
        }
        int i42 = 0;
        long j3 = 0;
        while (i42 < l12VarArr.length) {
            long j4 = LongCompanionObject.MAX_VALUE;
            int i43 = i40;
            for (int i44 = 0; i44 < l12VarArr.length; i44++) {
                if (!zArr[i44]) {
                    long j5 = jArr2[i44];
                    if (j5 <= j4) {
                        i43 = i44;
                        j4 = j5;
                    }
                }
            }
            int i45 = iArr[i43];
            long[] jArr3 = jArr[i43];
            jArr3[i45] = j3;
            xn3 xn3Var2 = l12VarArr[i43].b;
            int[] iArr2 = iArr;
            j3 += (long) xn3Var2.d[i45];
            int i46 = i45 + 1;
            iArr2[i43] = i46;
            if (i46 < jArr3.length) {
                jArr2[i43] = xn3Var2.f[i46];
            } else {
                zArr[i43] = true;
                i42++;
            }
            iArr = iArr2;
            i40 = -1;
        }
        this.s = jArr;
        a84 a84Var = (a84) ct5Var3;
        a84Var.o();
        a84Var.m(this);
    }

    public final void h(long j) throws z11 {
        while (!this.e.isEmpty() && ((ng0) this.e.peek()).b == j) {
            ng0 ng0Var = (ng0) this.e.pop();
            if (ng0Var.a == 1836019574) {
                g(ng0Var);
                this.e.clear();
                this.h = 2;
            } else if (!this.e.isEmpty()) {
                ((ng0) this.e.peek()).d.add(ng0Var);
            }
        }
        if (this.h != 2) {
            this.h = 0;
            this.k = 0;
        }
    }

    @Override // com.snap.camerakit.internal.f95
    public final void a(ct5 ct5Var) {
        this.q = ct5Var;
    }

    @Override // com.snap.camerakit.internal.bd2
    public final long c() {
        return this.u;
    }
}
