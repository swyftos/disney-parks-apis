package com.snap.camerakit.internal;

import android.util.Pair;
import android.util.SparseArray;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.UByte;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public final class y90 implements f95 {
    public static final byte[] b0;
    public static final byte[] c0;
    public static final byte[] d0;
    public static final UUID e0;
    public static final Map f0;
    public long A;
    public long B;
    public ft0 C;
    public ft0 D;
    public boolean E;
    public boolean F;
    public int G;
    public long H;
    public long I;
    public int J;
    public int K;
    public int[] L;
    public int M;
    public int N;
    public int O;
    public int P;
    public boolean Q;
    public int R;
    public int S;
    public int T;
    public boolean U;
    public boolean V;
    public boolean W;
    public int X;
    public byte Y;
    public boolean Z;
    public final vt4 a;
    public ct5 a0;
    public final ww4 b;
    public final SparseArray c;
    public final boolean d;
    public final t70 e;
    public final t70 f;
    public final t70 g;
    public final t70 h;
    public final t70 i;
    public final t70 j;
    public final t70 k;
    public final t70 l;
    public final t70 m;
    public final t70 n;
    public ByteBuffer o;
    public long p;
    public long q;
    public long r;
    public long s;
    public long t;
    public sz u;
    public boolean v;
    public int w;
    public long x;
    public boolean y;
    public long z;

    static {
        new x() { // from class: com.snap.camerakit.internal.x90
            @Override // com.snap.camerakit.internal.x
            public final f95[] a() {
                return y90.l();
            }
        };
        b0 = new byte[]{49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
        c0 = up3.w("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");
        d0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        e0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap map = new HashMap();
        map.put("htc_video_rotA-000", 0);
        map.put("htc_video_rotA-090", 90);
        map.put("htc_video_rotA-180", Integer.valueOf(n36.MERLIN_AUTH_ERROR_EVENT_FIELD_NUMBER));
        map.put("htc_video_rotA-270", Integer.valueOf(n36.BITMOJI_APP_KEYBOARD_MAIN_VC_DID_APPEAR_COLD_FIELD_NUMBER));
        f0 = Collections.unmodifiableMap(map);
    }

    public y90() {
        vt4 vt4Var = new vt4();
        this.q = -1L;
        this.r = -9223372036854775807L;
        this.s = -9223372036854775807L;
        this.t = -9223372036854775807L;
        this.z = -1L;
        this.A = -1L;
        this.B = -9223372036854775807L;
        this.a = vt4Var;
        vt4Var.d = new dp(this);
        this.d = true;
        this.b = new ww4();
        this.c = new SparseArray();
        this.g = new t70(4);
        this.h = new t70(ByteBuffer.allocate(4).putInt(-1).array());
        this.i = new t70(4);
        this.e = new t70(c26.a);
        this.f = new t70(4);
        this.j = new t70();
        this.k = new t70();
        this.l = new t70(8);
        this.m = new t70();
        this.n = new t70();
        this.L = new int[1];
    }

    public static byte[] k(String str, long j, long j2) {
        if (j == -9223372036854775807L) {
            throw new IllegalArgumentException();
        }
        int i = (int) (j / 3600000000L);
        long j3 = j - (((long) (i * 3600)) * 1000000);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - (((long) (i2 * 60)) * 1000000);
        int i3 = (int) (j4 / 1000000);
        return up3.w(String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (((long) i3) * 1000000)) / j2))));
    }

    public static /* synthetic */ f95[] l() {
        return new f95[]{new y90()};
    }

    @Override // com.snap.camerakit.internal.f95
    public final void a(ct5 ct5Var) {
        this.a0 = ct5Var;
    }

    public final int b(fj5 fj5Var, sz szVar, int i) throws z11, EOFException, InterruptedIOException {
        int iB;
        int iB2;
        int i2;
        if ("S_TEXT/UTF8".equals(szVar.b)) {
            j(fj5Var, b0, i);
            int i3 = this.S;
            m();
            return i3;
        }
        if ("S_TEXT/ASS".equals(szVar.b)) {
            j(fj5Var, d0, i);
            int i4 = this.S;
            m();
            return i4;
        }
        m63 m63Var = szVar.X;
        if (!this.U) {
            if (szVar.h) {
                this.O &= -1073741825;
                boolean z = this.V;
                int i5 = n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER;
                if (!z) {
                    ((h23) fj5Var).i(this.g.a, 0, 1, false);
                    this.R++;
                    byte b = this.g.a[0];
                    if ((b & ByteCompanionObject.MIN_VALUE) == 128) {
                        throw new z11("Extension bit is set in signal byte", null, true, 1);
                    }
                    this.Y = b;
                    this.V = true;
                }
                byte b2 = this.Y;
                if ((b2 & 1) == 1) {
                    boolean z2 = (b2 & 2) == 2;
                    this.O |= 1073741824;
                    if (!this.Z) {
                        ((h23) fj5Var).i(this.l.a, 0, 8, false);
                        this.R += 8;
                        this.Z = true;
                        t70 t70Var = this.g;
                        byte[] bArr = t70Var.a;
                        if (!z2) {
                            i5 = 0;
                        }
                        bArr[0] = (byte) (i5 | 8);
                        t70Var.l(0);
                        m63Var.g(1, this.g);
                        this.S++;
                        this.l.l(0);
                        m63Var.g(8, this.l);
                        this.S += 8;
                    }
                    if (z2) {
                        if (!this.W) {
                            ((h23) fj5Var).i(this.g.a, 0, 1, false);
                            this.R++;
                            this.g.l(0);
                            this.X = this.g.p();
                            this.W = true;
                        }
                        int i6 = this.X * 4;
                        this.g.h(i6);
                        ((h23) fj5Var).i(this.g.a, 0, i6, false);
                        this.R += i6;
                        short s = (short) ((this.X / 2) + 1);
                        int i7 = (s * 6) + 2;
                        ByteBuffer byteBuffer = this.o;
                        if (byteBuffer == null || byteBuffer.capacity() < i7) {
                            this.o = ByteBuffer.allocate(i7);
                        }
                        this.o.position(0);
                        this.o.putShort(s);
                        int i8 = 0;
                        int i9 = 0;
                        while (true) {
                            i2 = this.X;
                            if (i8 >= i2) {
                                break;
                            }
                            int iS = this.g.s();
                            if (i8 % 2 == 0) {
                                this.o.putShort((short) (iS - i9));
                            } else {
                                this.o.putInt(iS - i9);
                            }
                            i8++;
                            i9 = iS;
                        }
                        int i10 = (i - this.R) - i9;
                        if (i2 % 2 == 1) {
                            this.o.putInt(i10);
                        } else {
                            this.o.putShort((short) i10);
                            this.o.putInt(0);
                        }
                        t70 t70Var2 = this.m;
                        t70Var2.a = this.o.array();
                        t70Var2.c = i7;
                        t70Var2.b = 0;
                        m63Var.g(i7, this.m);
                        this.S += i7;
                    }
                }
            } else {
                byte[] bArr2 = szVar.i;
                if (bArr2 != null) {
                    t70 t70Var3 = this.j;
                    int length = bArr2.length;
                    t70Var3.a = bArr2;
                    t70Var3.c = length;
                    t70Var3.b = 0;
                }
            }
            if (szVar.f > 0) {
                this.O |= 268435456;
                this.n.h(0);
                this.g.h(4);
                t70 t70Var4 = this.g;
                byte[] bArr3 = t70Var4.a;
                bArr3[0] = (byte) ((i >> 24) & 255);
                bArr3[1] = (byte) ((i >> 16) & 255);
                bArr3[2] = (byte) ((i >> 8) & 255);
                bArr3[3] = (byte) (i & 255);
                m63Var.g(4, t70Var4);
                this.S += 4;
            }
            this.U = true;
        }
        int i11 = i + this.j.c;
        if (!"V_MPEG4/ISO/AVC".equals(szVar.b) && !"V_MPEGH/ISO/HEVC".equals(szVar.b)) {
            qf qfVar = szVar.T;
            if (qfVar != null) {
                if (this.j.c != 0) {
                    throw new IllegalStateException();
                }
                qfVar.b(fj5Var);
            }
            while (true) {
                int i12 = this.R;
                if (i12 >= i11) {
                    break;
                }
                int i13 = i11 - i12;
                t70 t70Var5 = this.j;
                int i14 = t70Var5.c - t70Var5.b;
                if (i14 > 0) {
                    iB2 = Math.min(i13, i14);
                    m63Var.g(iB2, this.j);
                } else {
                    iB2 = m63Var.b(fj5Var, i13, false);
                }
                this.R += iB2;
                this.S += iB2;
            }
        } else {
            byte[] bArr4 = this.f.a;
            bArr4[0] = 0;
            bArr4[1] = 0;
            bArr4[2] = 0;
            int i15 = szVar.Y;
            int i16 = 4 - i15;
            while (this.R < i11) {
                int i17 = this.T;
                if (i17 == 0) {
                    t70 t70Var6 = this.j;
                    int iMin = Math.min(i15, t70Var6.c - t70Var6.b);
                    ((h23) fj5Var).i(bArr4, i16 + iMin, i15 - iMin, false);
                    if (iMin > 0) {
                        this.j.d(bArr4, i16, iMin);
                    }
                    this.R += i15;
                    this.f.l(0);
                    this.T = this.f.s();
                    this.e.l(0);
                    m63Var.g(4, this.e);
                    this.S += 4;
                } else {
                    t70 t70Var7 = this.j;
                    int i18 = t70Var7.c - t70Var7.b;
                    if (i18 > 0) {
                        iB = Math.min(i17, i18);
                        m63Var.g(iB, this.j);
                    } else {
                        iB = m63Var.b(fj5Var, i17, false);
                    }
                    this.R += iB;
                    this.S += iB;
                    this.T -= iB;
                }
            }
        }
        if ("A_VORBIS".equals(szVar.b)) {
            this.h.l(0);
            m63Var.g(4, this.h);
            this.S += 4;
        }
        int i19 = this.S;
        m();
        return i19;
    }

    @Override // com.snap.camerakit.internal.f95
    public final boolean c(h23 h23Var) throws EOFException, InterruptedIOException {
        j03 j03Var = new j03();
        long j = h23Var.c;
        long j2 = 1024;
        if (j != -1 && j <= 1024) {
            j2 = j;
        }
        int i = (int) j2;
        h23Var.g(j03Var.a.a, 0, 4, false);
        j03Var.b = 4;
        for (long jQ = j03Var.a.q(); jQ != 440786851; jQ = ((jQ << 8) & (-256)) | ((long) (j03Var.a.a[0] & UByte.MAX_VALUE))) {
            int i2 = j03Var.b + 1;
            j03Var.b = i2;
            if (i2 == i) {
                return false;
            }
            h23Var.g(j03Var.a.a, 0, 1, false);
        }
        long jA = j03Var.a(h23Var);
        long j3 = j03Var.b;
        if (jA != Long.MIN_VALUE && (j == -1 || j3 + jA < j)) {
            while (true) {
                long j4 = j03Var.b;
                long j5 = j3 + jA;
                if (j4 < j5) {
                    if (j03Var.a(h23Var) == Long.MIN_VALUE) {
                        break;
                    }
                    long jA2 = j03Var.a(h23Var);
                    if (jA2 < 0 || jA2 > 2147483647L) {
                        break;
                    }
                    if (jA2 != 0) {
                        int i3 = (int) jA2;
                        h23Var.f(i3, false);
                        j03Var.b += i3;
                    }
                } else if (j4 == j5) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.snap.camerakit.internal.f95
    public final int d(fj5 fj5Var, rd rdVar) throws z11, EOFException, InterruptedIOException {
        this.F = false;
        boolean zB = true;
        while (zB && !this.F) {
            zB = this.a.b(fj5Var);
            if (zB) {
                long j = ((h23) fj5Var).d;
                if (this.y) {
                    this.A = j;
                    rdVar.a = this.z;
                    this.y = false;
                } else if (this.v) {
                    long j2 = this.A;
                    if (j2 != -1) {
                        rdVar.a = j2;
                        this.A = -1L;
                    }
                } else {
                    continue;
                }
                return 1;
            }
        }
        if (zB) {
            return 0;
        }
        for (int i = 0; i < this.c.size(); i++) {
            sz szVar = (sz) this.c.valueAt(i);
            szVar.X.getClass();
            qf qfVar = szVar.T;
            if (qfVar != null) {
                m63 m63Var = szVar.X;
                z23 z23Var = szVar.j;
                if (qfVar.c > 0) {
                    m63Var.c(qfVar.d, qfVar.e, qfVar.f, qfVar.g, z23Var);
                    qfVar.c = 0;
                }
            }
        }
        return -1;
    }

    @Override // com.snap.camerakit.internal.f95
    public final void e(long j, long j2) {
        this.B = -9223372036854775807L;
        this.G = 0;
        this.a.a();
        ww4 ww4Var = this.b;
        ww4Var.b = 0;
        ww4Var.c = 0;
        m();
        for (int i = 0; i < this.c.size(); i++) {
            qf qfVar = ((sz) this.c.valueAt(i)).T;
            if (qfVar != null) {
                qfVar.b = false;
                qfVar.c = 0;
            }
        }
    }

    public final long f(long j) throws z11 {
        long j2 = this.r;
        if (j2 != -9223372036854775807L) {
            return up3.f(j, j2, 1000L);
        }
        throw new z11("Can't scale timecode prior to timecodeScale being set.", null, true, 1);
    }

    public final void g(int i) {
        if (this.u == null) {
            throw new z11(ax3.a("Element ", i, " must be in a TrackEntry"), null, true, 1);
        }
    }

    public final void h(sz szVar, long j, int i, int i2, int i3) {
        byte[] bArrK;
        int i4;
        int i5;
        int i6;
        int i7;
        qf qfVar = szVar.T;
        if (qfVar != null) {
            qfVar.a(szVar.X, j, i, i2, i3, szVar.j);
        } else {
            if ("S_TEXT/UTF8".equals(szVar.b) || "S_TEXT/ASS".equals(szVar.b)) {
                if (this.K > 1) {
                    LogInstrumentation.w("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j2 = this.I;
                    if (j2 == -9223372036854775807L) {
                        LogInstrumentation.w("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        String str = szVar.b;
                        byte[] bArr = this.k.a;
                        str.getClass();
                        if (str.equals("S_TEXT/ASS")) {
                            bArrK = k("%01d:%02d:%02d:%02d", j2, 10000L);
                            i4 = 21;
                        } else {
                            if (!str.equals("S_TEXT/UTF8")) {
                                throw new IllegalArgumentException();
                            }
                            bArrK = k("%02d:%02d:%02d,%03d", j2, 1000L);
                            i4 = 19;
                        }
                        System.arraycopy(bArrK, 0, bArr, i4, bArrK.length);
                        int i8 = this.k.b;
                        while (true) {
                            t70 t70Var = this.k;
                            if (i8 >= t70Var.c) {
                                break;
                            }
                            if (t70Var.a[i8] == 0) {
                                t70Var.j(i8);
                                break;
                            }
                            i8++;
                        }
                        m63 m63Var = szVar.X;
                        t70 t70Var2 = this.k;
                        m63Var.g(t70Var2.c, t70Var2);
                        i5 = i2 + this.k.c;
                    }
                }
                i5 = i2;
            } else {
                i5 = i2;
            }
            if ((i & 268435456) == 0) {
                i6 = i;
                i7 = i5;
            } else if (this.K > 1) {
                i7 = i5;
                i6 = i & (-268435457);
            } else {
                t70 t70Var3 = this.n;
                int i9 = t70Var3.c;
                szVar.X.g(i9, t70Var3);
                i5 += i9;
                i6 = i;
                i7 = i5;
            }
            szVar.X.c(j, i6, i7, i3, szVar.j);
        }
        this.F = true;
    }

    public final void i(fj5 fj5Var, int i) {
        t70 t70Var = this.g;
        if (t70Var.c >= i) {
            return;
        }
        byte[] bArr = t70Var.a;
        if (bArr.length < i) {
            t70Var.c(Math.max(bArr.length * 2, i));
        }
        t70 t70Var2 = this.g;
        byte[] bArr2 = t70Var2.a;
        int i2 = t70Var2.c;
        ((h23) fj5Var).i(bArr2, i2, i - i2, false);
        this.g.j(i);
    }

    public final void j(fj5 fj5Var, byte[] bArr, int i) throws EOFException, InterruptedIOException {
        int length = bArr.length + i;
        t70 t70Var = this.k;
        byte[] bArr2 = t70Var.a;
        if (bArr2.length < length) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, length + i);
            int length2 = bArrCopyOf.length;
            t70Var.a = bArrCopyOf;
            t70Var.c = length2;
            t70Var.b = 0;
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        ((h23) fj5Var).i(this.k.a, bArr.length, i, false);
        this.k.l(0);
        this.k.j(length);
    }

    public final void m() {
        this.R = 0;
        this.S = 0;
        this.T = 0;
        this.U = false;
        this.V = false;
        this.W = false;
        this.X = 0;
        this.Y = (byte) 0;
        this.Z = false;
        this.j.h(0);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:224:0x034b  */
    /* JADX WARN: Code duplicated, block: B:374:0x059c A[PHI: r8
  0x059c: PHI (r8v5 int) = (r8v2 int), (r8v1 int), (r8v4 int), (r8v6 int) binds: [B:481:0x07f3, B:376:0x05a3, B:379:0x05a8, B:371:0x0582] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:492:0x0830  */
    /* JADX WARN: Code duplicated, block: B:497:0x0845  */
    /* JADX WARN: Code duplicated, block: B:498:0x0848  */
    /* JADX WARN: Code duplicated, block: B:501:0x085d  */
    /* JADX WARN: Code duplicated, block: B:502:0x0869  */
    /* JADX WARN: Code duplicated, block: B:504:0x0875  */
    /* JADX WARN: Code duplicated, block: B:506:0x0879  */
    /* JADX WARN: Code duplicated, block: B:508:0x087e  */
    /* JADX WARN: Code duplicated, block: B:511:0x0886  */
    /* JADX WARN: Code duplicated, block: B:513:0x088b  */
    /* JADX WARN: Code duplicated, block: B:516:0x0892  */
    /* JADX WARN: Code duplicated, block: B:519:0x08a0  */
    /* JADX WARN: Code duplicated, block: B:522:0x08a5  */
    /* JADX WARN: Code duplicated, block: B:524:0x08ab  */
    /* JADX WARN: Code duplicated, block: B:544:0x0971  */
    /* JADX WARN: Code duplicated, block: B:546:0x097f  */
    /* JADX WARN: Code duplicated, block: B:549:0x0984  */
    /* JADX WARN: Code duplicated, block: B:551:0x098c  */
    /* JADX WARN: Code duplicated, block: B:552:0x099b  */
    /* JADX WARN: Code duplicated, block: B:555:0x09a1  */
    /* JADX WARN: Code duplicated, block: B:574:0x09ee  */
    /* JADX WARN: Code duplicated, block: B:576:0x0a07  */
    /* JADX WARN: Code duplicated, block: B:578:0x0a0f  */
    /* JADX WARN: Code duplicated, block: B:591:0x0a3e  */
    /* JADX WARN: Code duplicated, block: B:91:0x01a2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v3, types: [java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v9, types: [com.snap.camerakit.internal.sz, java.lang.Object] */
    public final void n(int i) {
        byte b;
        int i2;
        List list;
        Pair pair;
        String str;
        String str2;
        List list2;
        List list3;
        List list4;
        List listSingletonList;
        byte[] bArr;
        int i3;
        s54 s54Var;
        int i4;
        int i5;
        float f;
        ke0 ke0Var;
        String str3;
        int iIntValue;
        int i6;
        Map map;
        byte[] bArr2;
        int i7;
        int i8;
        int i9;
        String str4;
        vg1 vg1VarA;
        List list5;
        bd2 m32Var;
        int i10;
        int i11;
        ct5 ct5Var = this.a0;
        if (ct5Var == null) {
            throw new IllegalStateException();
        }
        if (i == 160) {
            if (this.G != 2) {
                return;
            }
            int i12 = 0;
            for (int i13 = 0; i13 < this.K; i13++) {
                i12 += this.L[i13];
            }
            sz szVar = (sz) this.c.get(this.M);
            szVar.X.getClass();
            int i14 = 0;
            while (i14 < this.K) {
                long j = this.H + ((long) ((szVar.e * i14) / 1000));
                int i15 = this.O;
                if (i14 == 0 && !this.Q) {
                    i15 |= 1;
                }
                int i16 = this.L[i14];
                int i17 = i12 - i16;
                sz szVar2 = szVar;
                h(szVar2, j, i15, i16, i17);
                i14++;
                szVar = szVar2;
                i12 = i17;
            }
            this.G = 0;
            return;
        }
        if (i != 174) {
            if (i == 19899) {
                int i18 = this.w;
                if (i18 != -1) {
                    long j2 = this.x;
                    if (j2 != -1) {
                        if (i18 == 475249515) {
                            this.z = j2;
                            return;
                        }
                        return;
                    }
                }
                throw new z11("Mandatory element SeekID or SeekPosition not found", null, true, 1);
            }
            if (i == 25152) {
                g(i);
                sz szVar3 = this.u;
                if (szVar3.h) {
                    z23 z23Var = szVar3.j;
                    if (z23Var == null) {
                        throw new z11("Encrypted Track found but ContentEncKeyID was not found", null, true, 1);
                    }
                    szVar3.l = new sv1(null, true, new rv1(zu4.a, null, "video/webm", z23Var.a));
                    return;
                }
                return;
            }
            if (i == 28032) {
                g(i);
                sz szVar4 = this.u;
                if (szVar4.h && szVar4.i != null) {
                    throw new z11("Combining encryption and compression is not supported", null, true, 1);
                }
                return;
            }
            if (i == 357149030) {
                if (this.r == -9223372036854775807L) {
                    this.r = 1000000L;
                }
                long j3 = this.s;
                if (j3 != -9223372036854775807L) {
                    this.t = f(j3);
                    return;
                }
                return;
            }
            if (i == 374648427) {
                if (this.c.size() == 0) {
                    throw new z11("No valid tracks were found", null, true, 1);
                }
                ((a84) this.a0).o();
                return;
            }
            if (i != 475249515) {
                return;
            }
            if (!this.v) {
                ft0 ft0Var = this.C;
                ft0 ft0Var2 = this.D;
                if (this.q == -1 || this.t == -9223372036854775807L || ft0Var == null || (i10 = ft0Var.a) == 0 || ft0Var2 == null || ft0Var2.a != i10) {
                    m32Var = new m32(this.t);
                } else {
                    int[] iArrCopyOf = new int[i10];
                    long[] jArrCopyOf = new long[i10];
                    long[] jArrCopyOf2 = new long[i10];
                    long[] jArrCopyOf3 = new long[i10];
                    for (int i19 = 0; i19 < i10; i19++) {
                        jArrCopyOf3[i19] = ft0Var.a(i19);
                        jArrCopyOf[i19] = ft0Var2.a(i19) + this.q;
                    }
                    int i20 = 0;
                    while (true) {
                        i11 = i10 - 1;
                        if (i20 >= i11) {
                            break;
                        }
                        int i21 = i20 + 1;
                        iArrCopyOf[i20] = (int) (jArrCopyOf[i21] - jArrCopyOf[i20]);
                        jArrCopyOf2[i20] = jArrCopyOf3[i21] - jArrCopyOf3[i20];
                        i20 = i21;
                    }
                    iArrCopyOf[i11] = (int) ((this.q + this.p) - jArrCopyOf[i11]);
                    long j4 = this.t - jArrCopyOf3[i11];
                    jArrCopyOf2[i11] = j4;
                    if (j4 <= 0) {
                        LogInstrumentation.w("MatroskaExtractor", "Discarding last cue point with unexpected duration: " + j4);
                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, i11);
                        jArrCopyOf = Arrays.copyOf(jArrCopyOf, i11);
                        jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i11);
                        jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i11);
                    }
                    m32Var = new fw2(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
                }
                ((a84) ct5Var).m(m32Var);
                this.v = true;
            }
            this.C = null;
            this.D = null;
            return;
        }
        ?? r1 = this.u;
        if (r1 == 0) {
            throw new IllegalStateException();
        }
        String str5 = r1.b;
        if (str5 == null) {
            throw new z11("CodecId is missing in TrackEntry element", null, true, 1);
        }
        ?? r15 = "V_MPEG4/ISO/AP";
        int iA = 3;
        switch (str5) {
            case "V_MPEG4/ISO/AP":
            case "V_MPEG4/ISO/SP":
            case "A_MS/ACM":
            case "A_TRUEHD":
            case "A_VORBIS":
            case "A_MPEG/L2":
            case "A_MPEG/L3":
            case "V_MS/VFW/FOURCC":
            case "S_DVBSUB":
            case "V_MPEG4/ISO/ASP":
            case "V_MPEG4/ISO/AVC":
            case "S_VOBSUB":
            case "A_DTS/LOSSLESS":
            case "A_AAC":
            case "A_AC3":
            case "A_DTS":
            case "V_AV1":
            case "V_VP8":
            case "V_VP9":
            case "S_HDMV/PGS":
            case "V_THEORA":
            case "A_DTS/EXPRESS":
            case "A_PCM/FLOAT/IEEE":
            case "A_PCM/INT/BIG":
            case "A_PCM/INT/LIT":
            case "S_TEXT/ASS":
            case "V_MPEGH/ISO/HEVC":
            case "S_TEXT/UTF8":
            case "V_MPEG2":
            case "A_EAC3":
            case "A_FLAC":
            case "A_OPUS":
                int i22 = r1.c;
                switch (str5) {
                    case "V_MPEG4/ISO/AP":
                        b = 0;
                        break;
                    case "V_MPEG4/ISO/SP":
                        b = 1;
                        break;
                    case "A_MS/ACM":
                        b = 2;
                        break;
                    case "A_TRUEHD":
                        b = 3;
                        break;
                    case "A_VORBIS":
                        b = 4;
                        break;
                    case "A_MPEG/L2":
                        b = 5;
                        break;
                    case "A_MPEG/L3":
                        b = 6;
                        break;
                    case "V_MS/VFW/FOURCC":
                        b = 7;
                        break;
                    case "S_DVBSUB":
                        b = 8;
                        break;
                    case "V_MPEG4/ISO/ASP":
                        b = 9;
                        break;
                    case "V_MPEG4/ISO/AVC":
                        b = 10;
                        break;
                    case "S_VOBSUB":
                        b = 11;
                        break;
                    case "A_DTS/LOSSLESS":
                        b = 12;
                        break;
                    case "A_AAC":
                        b = 13;
                        break;
                    case "A_AC3":
                        b = 14;
                        break;
                    case "A_DTS":
                        b = 15;
                        break;
                    case "V_AV1":
                        b = 16;
                        break;
                    case "V_VP8":
                        b = 17;
                        break;
                    case "V_VP9":
                        b = 18;
                        break;
                    case "S_HDMV/PGS":
                        b = 19;
                        break;
                    case "V_THEORA":
                        b = 20;
                        break;
                    case "A_DTS/EXPRESS":
                        b = 21;
                        break;
                    case "A_PCM/FLOAT/IEEE":
                        b = 22;
                        break;
                    case "A_PCM/INT/BIG":
                        b = 23;
                        break;
                    case "A_PCM/INT/LIT":
                        b = 24;
                        break;
                    case "S_TEXT/ASS":
                        b = 25;
                        break;
                    case "V_MPEGH/ISO/HEVC":
                        b = 26;
                        break;
                    case "S_TEXT/UTF8":
                        b = 27;
                        break;
                    case "V_MPEG2":
                        b = 28;
                        break;
                    case "A_EAC3":
                        b = 29;
                        break;
                    case "A_FLAC":
                        b = 30;
                        break;
                    case "A_OPUS":
                        b = 31;
                        break;
                    default:
                        b = -1;
                        break;
                }
                String str6 = "audio/raw";
                switch (b) {
                    case 0:
                    case 1:
                    case 9:
                        byte[] bArr3 = r1.k;
                        str6 = "video/mp4v-es";
                        listSingletonList = bArr3 == null ? null : Collections.singletonList(bArr3);
                        i2 = -1;
                        list = listSingletonList;
                        str2 = null;
                        list5 = list;
                        iA = -1;
                        list2 = list5;
                        bArr = r1.N;
                        if (bArr != null && (vg1VarA = vg1.a(new t70(bArr))) != null) {
                            str2 = vg1VarA.a;
                            str6 = "video/dolby-vision";
                        }
                        boolean z = r1.V;
                        if (r1.U) {
                            i3 = 2;
                        } else {
                            i3 = 0;
                        }
                        int i23 = (z ? 1 : 0) | i3;
                        s54Var = new s54();
                        if ("audio".equals(el2.c(str6))) {
                            s54Var.x = r1.O;
                            s54Var.y = r1.Q;
                            s54Var.z = iA;
                        } else if ("video".equals(el2.c(str6))) {
                            if (r1.q == 0) {
                                i8 = r1.o;
                                i4 = -1;
                                if (i8 == -1) {
                                    i8 = r1.m;
                                }
                                r1.o = i8;
                                i9 = r1.p;
                                if (i9 == -1) {
                                    i9 = r1.n;
                                }
                                r1.p = i9;
                            } else {
                                i4 = -1;
                            }
                            i5 = r1.o;
                            if (i5 != i4 || (i7 = r1.p) == i4) {
                                f = -1.0f;
                            } else {
                                f = (r1.n * i5) / (r1.m * i7);
                            }
                            if (r1.x) {
                                if (r1.D != -1.0f || r1.E == -1.0f || r1.F == -1.0f || r1.G == -1.0f || r1.H == -1.0f || r1.I == -1.0f || r1.J == -1.0f || r1.K == -1.0f || r1.L == -1.0f || r1.M == -1.0f) {
                                    bArr2 = null;
                                } else {
                                    bArr2 = new byte[25];
                                    ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr2).order(ByteOrder.LITTLE_ENDIAN);
                                    byteBufferOrder.put((byte) 0);
                                    byteBufferOrder.putShort((short) ((r1.D * 50000.0f) + 0.5f));
                                    byteBufferOrder.putShort((short) ((r1.E * 50000.0f) + 0.5f));
                                    byteBufferOrder.putShort((short) ((r1.F * 50000.0f) + 0.5f));
                                    byteBufferOrder.putShort((short) ((r1.G * 50000.0f) + 0.5f));
                                    byteBufferOrder.putShort((short) ((r1.H * 50000.0f) + 0.5f));
                                    byteBufferOrder.putShort((short) ((r1.I * 50000.0f) + 0.5f));
                                    byteBufferOrder.putShort((short) ((r1.J * 50000.0f) + 0.5f));
                                    byteBufferOrder.putShort((short) ((r1.K * 50000.0f) + 0.5f));
                                    byteBufferOrder.putShort((short) (r1.L + 0.5f));
                                    byteBufferOrder.putShort((short) (r1.M + 0.5f));
                                    byteBufferOrder.putShort((short) r1.B);
                                    byteBufferOrder.putShort((short) r1.C);
                                }
                                ke0Var = new ke0(r1.y, r1.A, r1.z, bArr2);
                            } else {
                                ke0Var = null;
                            }
                            str3 = r1.a;
                            if (str3 != null) {
                                map = f0;
                                if (map.containsKey(str3)) {
                                    iIntValue = ((Integer) map.get(r1.a)).intValue();
                                } else {
                                    iIntValue = -1;
                                }
                            } else {
                                iIntValue = -1;
                            }
                            if (r1.r == 0 || Float.compare(r1.s, 0.0f) != 0 || Float.compare(r1.t, 0.0f) != 0) {
                                i6 = iIntValue;
                            } else if (Float.compare(r1.u, 0.0f) == 0) {
                                i6 = 0;
                            } else if (Float.compare(r1.t, 90.0f) == 0) {
                                i6 = 90;
                            } else if (Float.compare(r1.t, -180.0f) == 0 || Float.compare(r1.t, 180.0f) == 0) {
                                i6 = n36.MERLIN_AUTH_ERROR_EVENT_FIELD_NUMBER;
                            } else if (Float.compare(r1.t, -90.0f) == 0) {
                                i6 = n36.BITMOJI_APP_KEYBOARD_MAIN_VC_DID_APPEAR_COLD_FIELD_NUMBER;
                            } else {
                                i6 = iIntValue;
                            }
                            s54Var.p = r1.m;
                            s54Var.q = r1.n;
                            s54Var.t = f;
                            s54Var.s = i6;
                            s54Var.u = r1.v;
                            s54Var.v = r1.w;
                            s54Var.w = ke0Var;
                        } else if (!"application/x-subrip".equals(str6) && !"text/x-ssa".equals(str6) && !"application/vobsub".equals(str6) && !"application/pgs".equals(str6) && !"application/dvbsubs".equals(str6)) {
                            throw new z11("Unexpected MIME type.", null, true, 1);
                        }
                        str4 = r1.a;
                        if (str4 != null && !f0.containsKey(str4)) {
                            s54Var.b = r1.a;
                        }
                        s54Var.a = Integer.toString(i22);
                        s54Var.k = str6;
                        s54Var.l = i2;
                        s54Var.c = r1.W;
                        s54Var.d = i23;
                        s54Var.m = list2;
                        s54Var.h = str2;
                        s54Var.n = r1.l;
                        th4 th4Var = new th4(s54Var);
                        m63 m63VarE = ((a84) ct5Var).e(new an3(r1.c, false));
                        r1.X = m63VarE;
                        m63VarE.a(th4Var);
                        this.c.put(r1.c, r1);
                        break;
                    case 2:
                        t70 t70Var = new t70(r1.a(str5));
                        try {
                            int iK = t70Var.k();
                            if (iK != 1) {
                                if (iK == 65534) {
                                    t70Var.l(24);
                                    long jM = t70Var.m();
                                    UUID uuid = e0;
                                    if (jM != uuid.getMostSignificantBits() || t70Var.m() != uuid.getLeastSignificantBits()) {
                                    }
                                    str6 = "audio/x-unknown";
                                    i2 = -1;
                                    list = listSingletonList;
                                    str2 = null;
                                    list5 = list;
                                    iA = -1;
                                    list2 = list5;
                                    bArr = r1.N;
                                    if (bArr != null) {
                                        str2 = vg1VarA.a;
                                        str6 = "video/dolby-vision";
                                    }
                                    boolean z2 = r1.V;
                                    if (r1.U) {
                                        i3 = 2;
                                    } else {
                                        i3 = 0;
                                    }
                                    int i24 = (z2 ? 1 : 0) | i3;
                                    s54Var = new s54();
                                    if ("audio".equals(el2.c(str6))) {
                                        s54Var.x = r1.O;
                                        s54Var.y = r1.Q;
                                        s54Var.z = iA;
                                    } else if ("video".equals(el2.c(str6))) {
                                        if (r1.q == 0) {
                                            i8 = r1.o;
                                            i4 = -1;
                                            if (i8 == -1) {
                                                i8 = r1.m;
                                            }
                                            r1.o = i8;
                                            i9 = r1.p;
                                            if (i9 == -1) {
                                                i9 = r1.n;
                                            }
                                            r1.p = i9;
                                        } else {
                                            i4 = -1;
                                        }
                                        i5 = r1.o;
                                        if (i5 != i4) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (r1.x) {
                                            if (r1.D != -1.0f) {
                                                bArr2 = null;
                                            } else {
                                                bArr2 = null;
                                            }
                                            ke0Var = new ke0(r1.y, r1.A, r1.z, bArr2);
                                        } else {
                                            ke0Var = null;
                                        }
                                        str3 = r1.a;
                                        if (str3 != null) {
                                            map = f0;
                                            if (map.containsKey(str3)) {
                                                iIntValue = ((Integer) map.get(r1.a)).intValue();
                                            } else {
                                                iIntValue = -1;
                                            }
                                        } else {
                                            iIntValue = -1;
                                        }
                                        if (r1.r == 0) {
                                            i6 = iIntValue;
                                        } else {
                                            i6 = iIntValue;
                                        }
                                        s54Var.p = r1.m;
                                        s54Var.q = r1.n;
                                        s54Var.t = f;
                                        s54Var.s = i6;
                                        s54Var.u = r1.v;
                                        s54Var.v = r1.w;
                                        s54Var.w = ke0Var;
                                    } else if (!"application/x-subrip".equals(str6)) {
                                        throw new z11("Unexpected MIME type.", null, true, 1);
                                    }
                                    str4 = r1.a;
                                    if (str4 != null) {
                                        s54Var.b = r1.a;
                                    }
                                    s54Var.a = Integer.toString(i22);
                                    s54Var.k = str6;
                                    s54Var.l = i2;
                                    s54Var.c = r1.W;
                                    s54Var.d = i24;
                                    s54Var.m = list2;
                                    s54Var.h = str2;
                                    s54Var.n = r1.l;
                                    th4 th4Var2 = new th4(s54Var);
                                    m63 m63VarE2 = ((a84) ct5Var).e(new an3(r1.c, false));
                                    r1.X = m63VarE2;
                                    m63VarE2.a(th4Var2);
                                    this.c.put(r1.c, r1);
                                }
                                LogInstrumentation.w("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                                str6 = "audio/x-unknown";
                                i2 = -1;
                                list = listSingletonList;
                                str2 = null;
                                list5 = list;
                                iA = -1;
                                list2 = list5;
                                bArr = r1.N;
                                if (bArr != null) {
                                    str2 = vg1VarA.a;
                                    str6 = "video/dolby-vision";
                                }
                                boolean z3 = r1.V;
                                if (r1.U) {
                                    i3 = 2;
                                } else {
                                    i3 = 0;
                                }
                                int i25 = (z3 ? 1 : 0) | i3;
                                s54Var = new s54();
                                if ("audio".equals(el2.c(str6))) {
                                    s54Var.x = r1.O;
                                    s54Var.y = r1.Q;
                                    s54Var.z = iA;
                                } else if ("video".equals(el2.c(str6))) {
                                    if (r1.q == 0) {
                                        i8 = r1.o;
                                        i4 = -1;
                                        if (i8 == -1) {
                                            i8 = r1.m;
                                        }
                                        r1.o = i8;
                                        i9 = r1.p;
                                        if (i9 == -1) {
                                            i9 = r1.n;
                                        }
                                        r1.p = i9;
                                    } else {
                                        i4 = -1;
                                    }
                                    i5 = r1.o;
                                    if (i5 != i4) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (r1.x) {
                                        if (r1.D != -1.0f) {
                                            bArr2 = null;
                                        } else {
                                            bArr2 = null;
                                        }
                                        ke0Var = new ke0(r1.y, r1.A, r1.z, bArr2);
                                    } else {
                                        ke0Var = null;
                                    }
                                    str3 = r1.a;
                                    if (str3 != null) {
                                        map = f0;
                                        if (map.containsKey(str3)) {
                                            iIntValue = ((Integer) map.get(r1.a)).intValue();
                                        } else {
                                            iIntValue = -1;
                                        }
                                    } else {
                                        iIntValue = -1;
                                    }
                                    if (r1.r == 0) {
                                        i6 = iIntValue;
                                    } else {
                                        i6 = iIntValue;
                                    }
                                    s54Var.p = r1.m;
                                    s54Var.q = r1.n;
                                    s54Var.t = f;
                                    s54Var.s = i6;
                                    s54Var.u = r1.v;
                                    s54Var.v = r1.w;
                                    s54Var.w = ke0Var;
                                } else if (!"application/x-subrip".equals(str6)) {
                                    throw new z11("Unexpected MIME type.", null, true, 1);
                                }
                                str4 = r1.a;
                                if (str4 != null) {
                                    s54Var.b = r1.a;
                                }
                                s54Var.a = Integer.toString(i22);
                                s54Var.k = str6;
                                s54Var.l = i2;
                                s54Var.c = r1.W;
                                s54Var.d = i25;
                                s54Var.m = list2;
                                s54Var.h = str2;
                                s54Var.n = r1.l;
                                th4 th4Var3 = new th4(s54Var);
                                m63 m63VarE3 = ((a84) ct5Var).e(new an3(r1.c, false));
                                r1.X = m63VarE3;
                                m63VarE3.a(th4Var3);
                                this.c.put(r1.c, r1);
                                break;
                            }
                            iA = up3.a(r1.P);
                            if (iA == 0) {
                                LogInstrumentation.w("MatroskaExtractor", "Unsupported PCM bit depth: " + r1.P + ". Setting mimeType to audio/x-unknown");
                                str6 = "audio/x-unknown";
                                i2 = -1;
                                list = listSingletonList;
                                str2 = null;
                                list5 = list;
                                iA = -1;
                                list2 = list5;
                            } else {
                                list2 = null;
                                i2 = -1;
                                str2 = null;
                            }
                            bArr = r1.N;
                            if (bArr != null) {
                                str2 = vg1VarA.a;
                                str6 = "video/dolby-vision";
                            }
                            boolean z4 = r1.V;
                            if (r1.U) {
                                i3 = 2;
                            } else {
                                i3 = 0;
                            }
                            int i26 = (z4 ? 1 : 0) | i3;
                            s54Var = new s54();
                            if ("audio".equals(el2.c(str6))) {
                                s54Var.x = r1.O;
                                s54Var.y = r1.Q;
                                s54Var.z = iA;
                            } else if ("video".equals(el2.c(str6))) {
                                if (r1.q == 0) {
                                    i8 = r1.o;
                                    i4 = -1;
                                    if (i8 == -1) {
                                        i8 = r1.m;
                                    }
                                    r1.o = i8;
                                    i9 = r1.p;
                                    if (i9 == -1) {
                                        i9 = r1.n;
                                    }
                                    r1.p = i9;
                                } else {
                                    i4 = -1;
                                }
                                i5 = r1.o;
                                if (i5 != i4) {
                                    f = -1.0f;
                                } else {
                                    f = -1.0f;
                                }
                                if (r1.x) {
                                    if (r1.D != -1.0f) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = null;
                                    }
                                    ke0Var = new ke0(r1.y, r1.A, r1.z, bArr2);
                                } else {
                                    ke0Var = null;
                                }
                                str3 = r1.a;
                                if (str3 != null) {
                                    map = f0;
                                    if (map.containsKey(str3)) {
                                        iIntValue = ((Integer) map.get(r1.a)).intValue();
                                    } else {
                                        iIntValue = -1;
                                    }
                                } else {
                                    iIntValue = -1;
                                }
                                if (r1.r == 0) {
                                    i6 = iIntValue;
                                } else {
                                    i6 = iIntValue;
                                }
                                s54Var.p = r1.m;
                                s54Var.q = r1.n;
                                s54Var.t = f;
                                s54Var.s = i6;
                                s54Var.u = r1.v;
                                s54Var.v = r1.w;
                                s54Var.w = ke0Var;
                            } else if (!"application/x-subrip".equals(str6)) {
                                throw new z11("Unexpected MIME type.", null, true, 1);
                            }
                            str4 = r1.a;
                            if (str4 != null) {
                                s54Var.b = r1.a;
                            }
                            s54Var.a = Integer.toString(i22);
                            s54Var.k = str6;
                            s54Var.l = i2;
                            s54Var.c = r1.W;
                            s54Var.d = i26;
                            s54Var.m = list2;
                            s54Var.h = str2;
                            s54Var.n = r1.l;
                            th4 th4Var4 = new th4(s54Var);
                            m63 m63VarE4 = ((a84) ct5Var).e(new an3(r1.c, false));
                            r1.X = m63VarE4;
                            m63VarE4.a(th4Var4);
                            this.c.put(r1.c, r1);
                        } catch (ArrayIndexOutOfBoundsException unused) {
                            throw new z11("Error parsing MS/ACM codec private", null, true, 1);
                        }
                        break;
                    case 3:
                        r1.T = new qf();
                        str6 = "audio/true-hd";
                        i2 = -1;
                        list = listSingletonList;
                        str2 = null;
                        list5 = list;
                        iA = -1;
                        list2 = list5;
                        bArr = r1.N;
                        if (bArr != null) {
                            str2 = vg1VarA.a;
                            str6 = "video/dolby-vision";
                        }
                        boolean z5 = r1.V;
                        if (r1.U) {
                            i3 = 2;
                        } else {
                            i3 = 0;
                        }
                        int i27 = (z5 ? 1 : 0) | i3;
                        s54Var = new s54();
                        if ("audio".equals(el2.c(str6))) {
                            s54Var.x = r1.O;
                            s54Var.y = r1.Q;
                            s54Var.z = iA;
                        } else if ("video".equals(el2.c(str6))) {
                            if (r1.q == 0) {
                                i8 = r1.o;
                                i4 = -1;
                                if (i8 == -1) {
                                    i8 = r1.m;
                                }
                                r1.o = i8;
                                i9 = r1.p;
                                if (i9 == -1) {
                                    i9 = r1.n;
                                }
                                r1.p = i9;
                            } else {
                                i4 = -1;
                            }
                            i5 = r1.o;
                            if (i5 != i4) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (r1.x) {
                                if (r1.D != -1.0f) {
                                    bArr2 = null;
                                } else {
                                    bArr2 = null;
                                }
                                ke0Var = new ke0(r1.y, r1.A, r1.z, bArr2);
                            } else {
                                ke0Var = null;
                            }
                            str3 = r1.a;
                            if (str3 != null) {
                                map = f0;
                                if (map.containsKey(str3)) {
                                    iIntValue = ((Integer) map.get(r1.a)).intValue();
                                } else {
                                    iIntValue = -1;
                                }
                            } else {
                                iIntValue = -1;
                            }
                            if (r1.r == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            s54Var.p = r1.m;
                            s54Var.q = r1.n;
                            s54Var.t = f;
                            s54Var.s = i6;
                            s54Var.u = r1.v;
                            s54Var.v = r1.w;
                            s54Var.w = ke0Var;
                        } else if (!"application/x-subrip".equals(str6)) {
                            throw new z11("Unexpected MIME type.", null, true, 1);
                        }
                        str4 = r1.a;
                        if (str4 != null) {
                            s54Var.b = r1.a;
                        }
                        s54Var.a = Integer.toString(i22);
                        s54Var.k = str6;
                        s54Var.l = i2;
                        s54Var.c = r1.W;
                        s54Var.d = i27;
                        s54Var.m = list2;
                        s54Var.h = str2;
                        s54Var.n = r1.l;
                        th4 th4Var5 = new th4(s54Var);
                        m63 m63VarE5 = ((a84) ct5Var).e(new an3(r1.c, false));
                        r1.X = m63VarE5;
                        m63VarE5.a(th4Var5);
                        this.c.put(r1.c, r1);
                        break;
                    case 4:
                        byte[] bArrA = r1.a(str5);
                        try {
                            try {
                                if (bArrA[0] != 2) {
                                    throw new z11("Error parsing vorbis codec private", null, true, 1);
                                }
                                int i28 = 1;
                                int i29 = 0;
                                while (true) {
                                    int i30 = bArrA[i28] & 255;
                                    if (i30 == 255) {
                                        i29 += 255;
                                        i28++;
                                    } else {
                                        int i31 = i28 + 1;
                                        int i32 = i29 + i30;
                                        int i33 = 0;
                                        while (true) {
                                            int i34 = bArrA[i31] & 255;
                                            if (i34 == 255) {
                                                i33 += 255;
                                                i31++;
                                            } else {
                                                int i35 = i31 + 1;
                                                int i36 = i33 + i34;
                                                try {
                                                    if (bArrA[i35] != 1) {
                                                        throw new z11("Error parsing vorbis codec private", null, true, 1);
                                                    }
                                                    byte[] bArr4 = new byte[i32];
                                                    System.arraycopy(bArrA, i35, bArr4, 0, i32);
                                                    int i37 = i35 + i32;
                                                    if (bArrA[i37] != 3) {
                                                        throw new z11("Error parsing vorbis codec private", null, true, 1);
                                                    }
                                                    int i38 = i37 + i36;
                                                    if (bArrA[i38] != 5) {
                                                        throw new z11("Error parsing vorbis codec private", null, true, 1);
                                                    }
                                                    byte[] bArr5 = new byte[bArrA.length - i38];
                                                    System.arraycopy(bArrA, i38, bArr5, 0, bArrA.length - i38);
                                                    ArrayList arrayList = new ArrayList(2);
                                                    arrayList.add(bArr4);
                                                    arrayList.add(bArr5);
                                                    str6 = "audio/vorbis";
                                                    i2 = 8192;
                                                    list = arrayList;
                                                    str2 = null;
                                                    list5 = list;
                                                    iA = -1;
                                                    list2 = list5;
                                                    bArr = r1.N;
                                                    if (bArr != null) {
                                                        str2 = vg1VarA.a;
                                                        str6 = "video/dolby-vision";
                                                    }
                                                    boolean z6 = r1.V;
                                                    if (r1.U) {
                                                        i3 = 2;
                                                    } else {
                                                        i3 = 0;
                                                    }
                                                    int i210 = (z6 ? 1 : 0) | i3;
                                                    s54Var = new s54();
                                                    if ("audio".equals(el2.c(str6))) {
                                                        s54Var.x = r1.O;
                                                        s54Var.y = r1.Q;
                                                        s54Var.z = iA;
                                                    } else if ("video".equals(el2.c(str6))) {
                                                        if (r1.q == 0) {
                                                            i8 = r1.o;
                                                            i4 = -1;
                                                            if (i8 == -1) {
                                                                i8 = r1.m;
                                                            }
                                                            r1.o = i8;
                                                            i9 = r1.p;
                                                            if (i9 == -1) {
                                                                i9 = r1.n;
                                                            }
                                                            r1.p = i9;
                                                        } else {
                                                            i4 = -1;
                                                        }
                                                        i5 = r1.o;
                                                        if (i5 != i4) {
                                                            f = -1.0f;
                                                        } else {
                                                            f = -1.0f;
                                                        }
                                                        if (r1.x) {
                                                            if (r1.D != -1.0f) {
                                                                bArr2 = null;
                                                            } else {
                                                                bArr2 = null;
                                                            }
                                                            ke0Var = new ke0(r1.y, r1.A, r1.z, bArr2);
                                                        } else {
                                                            ke0Var = null;
                                                        }
                                                        str3 = r1.a;
                                                        if (str3 != null) {
                                                            map = f0;
                                                            if (map.containsKey(str3)) {
                                                                iIntValue = ((Integer) map.get(r1.a)).intValue();
                                                            } else {
                                                                iIntValue = -1;
                                                            }
                                                        } else {
                                                            iIntValue = -1;
                                                        }
                                                        if (r1.r == 0) {
                                                            i6 = iIntValue;
                                                        } else {
                                                            i6 = iIntValue;
                                                        }
                                                        s54Var.p = r1.m;
                                                        s54Var.q = r1.n;
                                                        s54Var.t = f;
                                                        s54Var.s = i6;
                                                        s54Var.u = r1.v;
                                                        s54Var.v = r1.w;
                                                        s54Var.w = ke0Var;
                                                    } else if (!"application/x-subrip".equals(str6)) {
                                                        throw new z11("Unexpected MIME type.", null, true, 1);
                                                    }
                                                    str4 = r1.a;
                                                    if (str4 != null) {
                                                        s54Var.b = r1.a;
                                                    }
                                                    s54Var.a = Integer.toString(i22);
                                                    s54Var.k = str6;
                                                    s54Var.l = i2;
                                                    s54Var.c = r1.W;
                                                    s54Var.d = i210;
                                                    s54Var.m = list2;
                                                    s54Var.h = str2;
                                                    s54Var.n = r1.l;
                                                    th4 th4Var6 = new th4(s54Var);
                                                    m63 m63VarE6 = ((a84) ct5Var).e(new an3(r1.c, false));
                                                    r1.X = m63VarE6;
                                                    m63VarE6.a(th4Var6);
                                                    this.c.put(r1.c, r1);
                                                } catch (ArrayIndexOutOfBoundsException unused2) {
                                                    r1 = 1;
                                                    r15 = 0;
                                                    throw new z11("Error parsing vorbis codec private", r15, r1, r1);
                                                }
                                            }
                                        }
                                    }
                                }
                            } catch (ArrayIndexOutOfBoundsException unused3) {
                                throw new z11("Error parsing vorbis codec private", r15, r1, r1);
                            }
                        } catch (ArrayIndexOutOfBoundsException unused4) {
                            r1 = 1;
                        }
                        break;
                    case 5:
                        str6 = "audio/mpeg-L2";
                        i2 = ConstantsKt.DEFAULT_BLOCK_SIZE;
                        list = null;
                        str2 = null;
                        list5 = list;
                        iA = -1;
                        list2 = list5;
                        bArr = r1.N;
                        if (bArr != null) {
                            str2 = vg1VarA.a;
                            str6 = "video/dolby-vision";
                        }
                        boolean z7 = r1.V;
                        if (r1.U) {
                            i3 = 2;
                        } else {
                            i3 = 0;
                        }
                        int i211 = (z7 ? 1 : 0) | i3;
                        s54Var = new s54();
                        if ("audio".equals(el2.c(str6))) {
                            s54Var.x = r1.O;
                            s54Var.y = r1.Q;
                            s54Var.z = iA;
                        } else if ("video".equals(el2.c(str6))) {
                            if (r1.q == 0) {
                                i8 = r1.o;
                                i4 = -1;
                                if (i8 == -1) {
                                    i8 = r1.m;
                                }
                                r1.o = i8;
                                i9 = r1.p;
                                if (i9 == -1) {
                                    i9 = r1.n;
                                }
                                r1.p = i9;
                            } else {
                                i4 = -1;
                            }
                            i5 = r1.o;
                            if (i5 != i4) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (r1.x) {
                                if (r1.D != -1.0f) {
                                    bArr2 = null;
                                } else {
                                    bArr2 = null;
                                }
                                ke0Var = new ke0(r1.y, r1.A, r1.z, bArr2);
                            } else {
                                ke0Var = null;
                            }
                            str3 = r1.a;
                            if (str3 != null) {
                                map = f0;
                                if (map.containsKey(str3)) {
                                    iIntValue = ((Integer) map.get(r1.a)).intValue();
                                } else {
                                    iIntValue = -1;
                                }
                            } else {
                                iIntValue = -1;
                            }
                            if (r1.r == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            s54Var.p = r1.m;
                            s54Var.q = r1.n;
                            s54Var.t = f;
                            s54Var.s = i6;
                            s54Var.u = r1.v;
                            s54Var.v = r1.w;
                            s54Var.w = ke0Var;
                        } else if (!"application/x-subrip".equals(str6)) {
                            throw new z11("Unexpected MIME type.", null, true, 1);
                        }
                        str4 = r1.a;
                        if (str4 != null) {
                            s54Var.b = r1.a;
                        }
                        s54Var.a = Integer.toString(i22);
                        s54Var.k = str6;
                        s54Var.l = i2;
                        s54Var.c = r1.W;
                        s54Var.d = i211;
                        s54Var.m = list2;
                        s54Var.h = str2;
                        s54Var.n = r1.l;
                        th4 th4Var7 = new th4(s54Var);
                        m63 m63VarE7 = ((a84) ct5Var).e(new an3(r1.c, false));
                        r1.X = m63VarE7;
                        m63VarE7.a(th4Var7);
                        this.c.put(r1.c, r1);
                        break;
                    case 6:
                        str6 = "audio/mpeg";
                        i2 = ConstantsKt.DEFAULT_BLOCK_SIZE;
                        list = null;
                        str2 = null;
                        list5 = list;
                        iA = -1;
                        list2 = list5;
                        bArr = r1.N;
                        if (bArr != null) {
                            str2 = vg1VarA.a;
                            str6 = "video/dolby-vision";
                        }
                        boolean z8 = r1.V;
                        if (r1.U) {
                            i3 = 2;
                        } else {
                            i3 = 0;
                        }
                        int i212 = (z8 ? 1 : 0) | i3;
                        s54Var = new s54();
                        if ("audio".equals(el2.c(str6))) {
                            s54Var.x = r1.O;
                            s54Var.y = r1.Q;
                            s54Var.z = iA;
                        } else if ("video".equals(el2.c(str6))) {
                            if (r1.q == 0) {
                                i8 = r1.o;
                                i4 = -1;
                                if (i8 == -1) {
                                    i8 = r1.m;
                                }
                                r1.o = i8;
                                i9 = r1.p;
                                if (i9 == -1) {
                                    i9 = r1.n;
                                }
                                r1.p = i9;
                            } else {
                                i4 = -1;
                            }
                            i5 = r1.o;
                            if (i5 != i4) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (r1.x) {
                                if (r1.D != -1.0f) {
                                    bArr2 = null;
                                } else {
                                    bArr2 = null;
                                }
                                ke0Var = new ke0(r1.y, r1.A, r1.z, bArr2);
                            } else {
                                ke0Var = null;
                            }
                            str3 = r1.a;
                            if (str3 != null) {
                                map = f0;
                                if (map.containsKey(str3)) {
                                    iIntValue = ((Integer) map.get(r1.a)).intValue();
                                } else {
                                    iIntValue = -1;
                                }
                            } else {
                                iIntValue = -1;
                            }
                            if (r1.r == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            s54Var.p = r1.m;
                            s54Var.q = r1.n;
                            s54Var.t = f;
                            s54Var.s = i6;
                            s54Var.u = r1.v;
                            s54Var.v = r1.w;
                            s54Var.w = ke0Var;
                        } else if (!"application/x-subrip".equals(str6)) {
                            throw new z11("Unexpected MIME type.", null, true, 1);
                        }
                        str4 = r1.a;
                        if (str4 != null) {
                            s54Var.b = r1.a;
                        }
                        s54Var.a = Integer.toString(i22);
                        s54Var.k = str6;
                        s54Var.l = i2;
                        s54Var.c = r1.W;
                        s54Var.d = i212;
                        s54Var.m = list2;
                        s54Var.h = str2;
                        s54Var.n = r1.l;
                        th4 th4Var8 = new th4(s54Var);
                        m63 m63VarE8 = ((a84) ct5Var).e(new an3(r1.c, false));
                        r1.X = m63VarE8;
                        m63VarE8.a(th4Var8);
                        this.c.put(r1.c, r1);
                        break;
                    case 7:
                        byte[] bArrA2 = r1.a(str5);
                        try {
                            if (16 > bArrA2.length) {
                                throw new IllegalArgumentException();
                            }
                            long j5 = ((((long) bArrA2[18]) & 255) << 16) | ((((long) bArrA2[17]) & 255) << 8) | (((long) bArrA2[16]) & 255) | ((((long) bArrA2[19]) & 255) << 24);
                            if (j5 == 1482049860) {
                                pair = new Pair("video/divx", null);
                            } else if (j5 == 859189832) {
                                pair = new Pair("video/3gpp", null);
                            } else if (j5 == 826496599) {
                                int i39 = 40;
                                while (true) {
                                    if (i39 >= bArrA2.length - 4) {
                                        throw new z11("Failed to find FourCC VC1 initialization data", null, true, 1);
                                    }
                                    if (bArrA2[i39] == 0 && bArrA2[i39 + 1] == 0 && bArrA2[i39 + 2] == 1) {
                                        if (bArrA2[i39 + 3] == 15) {
                                            pair = new Pair("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArrA2, i39, bArrA2.length)));
                                        }
                                    }
                                    i39++;
                                }
                            } else {
                                LogInstrumentation.w("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                                pair = new Pair("video/x-unknown", null);
                            }
                            str6 = (String) pair.first;
                            listSingletonList = (List) pair.second;
                            i2 = -1;
                            list = listSingletonList;
                            str2 = null;
                            list5 = list;
                            iA = -1;
                            list2 = list5;
                            bArr = r1.N;
                            if (bArr != null) {
                                str2 = vg1VarA.a;
                                str6 = "video/dolby-vision";
                            }
                            boolean z9 = r1.V;
                            if (r1.U) {
                                i3 = 2;
                            } else {
                                i3 = 0;
                            }
                            int i213 = (z9 ? 1 : 0) | i3;
                            s54Var = new s54();
                            if ("audio".equals(el2.c(str6))) {
                                s54Var.x = r1.O;
                                s54Var.y = r1.Q;
                                s54Var.z = iA;
                            } else if ("video".equals(el2.c(str6))) {
                                if (r1.q == 0) {
                                    i8 = r1.o;
                                    i4 = -1;
                                    if (i8 == -1) {
                                        i8 = r1.m;
                                    }
                                    r1.o = i8;
                                    i9 = r1.p;
                                    if (i9 == -1) {
                                        i9 = r1.n;
                                    }
                                    r1.p = i9;
                                } else {
                                    i4 = -1;
                                }
                                i5 = r1.o;
                                if (i5 != i4) {
                                    f = -1.0f;
                                } else {
                                    f = -1.0f;
                                }
                                if (r1.x) {
                                    if (r1.D != -1.0f) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = null;
                                    }
                                    ke0Var = new ke0(r1.y, r1.A, r1.z, bArr2);
                                } else {
                                    ke0Var = null;
                                }
                                str3 = r1.a;
                                if (str3 != null) {
                                    map = f0;
                                    if (map.containsKey(str3)) {
                                        iIntValue = ((Integer) map.get(r1.a)).intValue();
                                    } else {
                                        iIntValue = -1;
                                    }
                                } else {
                                    iIntValue = -1;
                                }
                                if (r1.r == 0) {
                                    i6 = iIntValue;
                                } else {
                                    i6 = iIntValue;
                                }
                                s54Var.p = r1.m;
                                s54Var.q = r1.n;
                                s54Var.t = f;
                                s54Var.s = i6;
                                s54Var.u = r1.v;
                                s54Var.v = r1.w;
                                s54Var.w = ke0Var;
                            } else if (!"application/x-subrip".equals(str6)) {
                                throw new z11("Unexpected MIME type.", null, true, 1);
                            }
                            str4 = r1.a;
                            if (str4 != null) {
                                s54Var.b = r1.a;
                            }
                            s54Var.a = Integer.toString(i22);
                            s54Var.k = str6;
                            s54Var.l = i2;
                            s54Var.c = r1.W;
                            s54Var.d = i213;
                            s54Var.m = list2;
                            s54Var.h = str2;
                            s54Var.n = r1.l;
                            th4 th4Var9 = new th4(s54Var);
                            m63 m63VarE9 = ((a84) ct5Var).e(new an3(r1.c, false));
                            r1.X = m63VarE9;
                            m63VarE9.a(th4Var9);
                            this.c.put(r1.c, r1);
                        } catch (ArrayIndexOutOfBoundsException unused5) {
                            throw new z11("Error parsing FourCC private data", null, true, 1);
                        }
                        break;
                    case 8:
                        byte[] bArr6 = new byte[4];
                        System.arraycopy(r1.a(str5), 0, bArr6, 0, 4);
                        str6 = "application/dvbsubs";
                        listSingletonList = u43.h(bArr6);
                        i2 = -1;
                        list = listSingletonList;
                        str2 = null;
                        list5 = list;
                        iA = -1;
                        list2 = list5;
                        bArr = r1.N;
                        if (bArr != null) {
                            str2 = vg1VarA.a;
                            str6 = "video/dolby-vision";
                        }
                        boolean z10 = r1.V;
                        if (r1.U) {
                            i3 = 2;
                        } else {
                            i3 = 0;
                        }
                        int i214 = (z10 ? 1 : 0) | i3;
                        s54Var = new s54();
                        if ("audio".equals(el2.c(str6))) {
                            s54Var.x = r1.O;
                            s54Var.y = r1.Q;
                            s54Var.z = iA;
                        } else if ("video".equals(el2.c(str6))) {
                            if (r1.q == 0) {
                                i8 = r1.o;
                                i4 = -1;
                                if (i8 == -1) {
                                    i8 = r1.m;
                                }
                                r1.o = i8;
                                i9 = r1.p;
                                if (i9 == -1) {
                                    i9 = r1.n;
                                }
                                r1.p = i9;
                            } else {
                                i4 = -1;
                            }
                            i5 = r1.o;
                            if (i5 != i4) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (r1.x) {
                                if (r1.D != -1.0f) {
                                    bArr2 = null;
                                } else {
                                    bArr2 = null;
                                }
                                ke0Var = new ke0(r1.y, r1.A, r1.z, bArr2);
                            } else {
                                ke0Var = null;
                            }
                            str3 = r1.a;
                            if (str3 != null) {
                                map = f0;
                                if (map.containsKey(str3)) {
                                    iIntValue = ((Integer) map.get(r1.a)).intValue();
                                } else {
                                    iIntValue = -1;
                                }
                            } else {
                                iIntValue = -1;
                            }
                            if (r1.r == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            s54Var.p = r1.m;
                            s54Var.q = r1.n;
                            s54Var.t = f;
                            s54Var.s = i6;
                            s54Var.u = r1.v;
                            s54Var.v = r1.w;
                            s54Var.w = ke0Var;
                        } else if (!"application/x-subrip".equals(str6)) {
                            throw new z11("Unexpected MIME type.", null, true, 1);
                        }
                        str4 = r1.a;
                        if (str4 != null) {
                            s54Var.b = r1.a;
                        }
                        s54Var.a = Integer.toString(i22);
                        s54Var.k = str6;
                        s54Var.l = i2;
                        s54Var.c = r1.W;
                        s54Var.d = i214;
                        s54Var.m = list2;
                        s54Var.h = str2;
                        s54Var.n = r1.l;
                        th4 th4Var10 = new th4(s54Var);
                        m63 m63VarE10 = ((a84) ct5Var).e(new an3(r1.c, false));
                        r1.X = m63VarE10;
                        m63VarE10.a(th4Var10);
                        this.c.put(r1.c, r1);
                        break;
                    case 10:
                        x03 x03VarA = x03.a(new t70(r1.a(str5)));
                        ArrayList arrayList2 = x03VarA.a;
                        r1.Y = x03VarA.b;
                        str = x03VarA.d;
                        str6 = "video/avc";
                        list4 = arrayList2;
                        str2 = str;
                        list3 = list4;
                        i2 = -1;
                        list5 = list3;
                        iA = -1;
                        list2 = list5;
                        bArr = r1.N;
                        if (bArr != null) {
                            str2 = vg1VarA.a;
                            str6 = "video/dolby-vision";
                        }
                        boolean z11 = r1.V;
                        if (r1.U) {
                            i3 = 2;
                        } else {
                            i3 = 0;
                        }
                        int i215 = (z11 ? 1 : 0) | i3;
                        s54Var = new s54();
                        if ("audio".equals(el2.c(str6))) {
                            s54Var.x = r1.O;
                            s54Var.y = r1.Q;
                            s54Var.z = iA;
                        } else if ("video".equals(el2.c(str6))) {
                            if (r1.q == 0) {
                                i8 = r1.o;
                                i4 = -1;
                                if (i8 == -1) {
                                    i8 = r1.m;
                                }
                                r1.o = i8;
                                i9 = r1.p;
                                if (i9 == -1) {
                                    i9 = r1.n;
                                }
                                r1.p = i9;
                            } else {
                                i4 = -1;
                            }
                            i5 = r1.o;
                            if (i5 != i4) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (r1.x) {
                                if (r1.D != -1.0f) {
                                    bArr2 = null;
                                } else {
                                    bArr2 = null;
                                }
                                ke0Var = new ke0(r1.y, r1.A, r1.z, bArr2);
                            } else {
                                ke0Var = null;
                            }
                            str3 = r1.a;
                            if (str3 != null) {
                                map = f0;
                                if (map.containsKey(str3)) {
                                    iIntValue = ((Integer) map.get(r1.a)).intValue();
                                } else {
                                    iIntValue = -1;
                                }
                            } else {
                                iIntValue = -1;
                            }
                            if (r1.r == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            s54Var.p = r1.m;
                            s54Var.q = r1.n;
                            s54Var.t = f;
                            s54Var.s = i6;
                            s54Var.u = r1.v;
                            s54Var.v = r1.w;
                            s54Var.w = ke0Var;
                        } else if (!"application/x-subrip".equals(str6)) {
                            throw new z11("Unexpected MIME type.", null, true, 1);
                        }
                        str4 = r1.a;
                        if (str4 != null) {
                            s54Var.b = r1.a;
                        }
                        s54Var.a = Integer.toString(i22);
                        s54Var.k = str6;
                        s54Var.l = i2;
                        s54Var.c = r1.W;
                        s54Var.d = i215;
                        s54Var.m = list2;
                        s54Var.h = str2;
                        s54Var.n = r1.l;
                        th4 th4Var11 = new th4(s54Var);
                        m63 m63VarE11 = ((a84) ct5Var).e(new an3(r1.c, false));
                        r1.X = m63VarE11;
                        m63VarE11.a(th4Var11);
                        this.c.put(r1.c, r1);
                        break;
                    case 11:
                        str6 = "application/vobsub";
                        listSingletonList = u43.h(r1.a(str5));
                        i2 = -1;
                        list = listSingletonList;
                        str2 = null;
                        list5 = list;
                        iA = -1;
                        list2 = list5;
                        bArr = r1.N;
                        if (bArr != null) {
                            str2 = vg1VarA.a;
                            str6 = "video/dolby-vision";
                        }
                        boolean z12 = r1.V;
                        if (r1.U) {
                            i3 = 2;
                        } else {
                            i3 = 0;
                        }
                        int i216 = (z12 ? 1 : 0) | i3;
                        s54Var = new s54();
                        if ("audio".equals(el2.c(str6))) {
                            s54Var.x = r1.O;
                            s54Var.y = r1.Q;
                            s54Var.z = iA;
                        } else if ("video".equals(el2.c(str6))) {
                            if (r1.q == 0) {
                                i8 = r1.o;
                                i4 = -1;
                                if (i8 == -1) {
                                    i8 = r1.m;
                                }
                                r1.o = i8;
                                i9 = r1.p;
                                if (i9 == -1) {
                                    i9 = r1.n;
                                }
                                r1.p = i9;
                            } else {
                                i4 = -1;
                            }
                            i5 = r1.o;
                            if (i5 != i4) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (r1.x) {
                                if (r1.D != -1.0f) {
                                    bArr2 = null;
                                } else {
                                    bArr2 = null;
                                }
                                ke0Var = new ke0(r1.y, r1.A, r1.z, bArr2);
                            } else {
                                ke0Var = null;
                            }
                            str3 = r1.a;
                            if (str3 != null) {
                                map = f0;
                                if (map.containsKey(str3)) {
                                    iIntValue = ((Integer) map.get(r1.a)).intValue();
                                } else {
                                    iIntValue = -1;
                                }
                            } else {
                                iIntValue = -1;
                            }
                            if (r1.r == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            s54Var.p = r1.m;
                            s54Var.q = r1.n;
                            s54Var.t = f;
                            s54Var.s = i6;
                            s54Var.u = r1.v;
                            s54Var.v = r1.w;
                            s54Var.w = ke0Var;
                        } else if (!"application/x-subrip".equals(str6)) {
                            throw new z11("Unexpected MIME type.", null, true, 1);
                        }
                        str4 = r1.a;
                        if (str4 != null) {
                            s54Var.b = r1.a;
                        }
                        s54Var.a = Integer.toString(i22);
                        s54Var.k = str6;
                        s54Var.l = i2;
                        s54Var.c = r1.W;
                        s54Var.d = i216;
                        s54Var.m = list2;
                        s54Var.h = str2;
                        s54Var.n = r1.l;
                        th4 th4Var12 = new th4(s54Var);
                        m63 m63VarE12 = ((a84) ct5Var).e(new an3(r1.c, false));
                        r1.X = m63VarE12;
                        m63VarE12.a(th4Var12);
                        this.c.put(r1.c, r1);
                        break;
                    case 12:
                        str6 = "audio/vnd.dts.hd";
                        i2 = -1;
                        list = listSingletonList;
                        str2 = null;
                        list5 = list;
                        iA = -1;
                        list2 = list5;
                        bArr = r1.N;
                        if (bArr != null) {
                            str2 = vg1VarA.a;
                            str6 = "video/dolby-vision";
                        }
                        boolean z13 = r1.V;
                        if (r1.U) {
                            i3 = 2;
                        } else {
                            i3 = 0;
                        }
                        int i217 = (z13 ? 1 : 0) | i3;
                        s54Var = new s54();
                        if ("audio".equals(el2.c(str6))) {
                            s54Var.x = r1.O;
                            s54Var.y = r1.Q;
                            s54Var.z = iA;
                        } else if ("video".equals(el2.c(str6))) {
                            if (r1.q == 0) {
                                i8 = r1.o;
                                i4 = -1;
                                if (i8 == -1) {
                                    i8 = r1.m;
                                }
                                r1.o = i8;
                                i9 = r1.p;
                                if (i9 == -1) {
                                    i9 = r1.n;
                                }
                                r1.p = i9;
                            } else {
                                i4 = -1;
                            }
                            i5 = r1.o;
                            if (i5 != i4) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (r1.x) {
                                if (r1.D != -1.0f) {
                                    bArr2 = null;
                                } else {
                                    bArr2 = null;
                                }
                                ke0Var = new ke0(r1.y, r1.A, r1.z, bArr2);
                            } else {
                                ke0Var = null;
                            }
                            str3 = r1.a;
                            if (str3 != null) {
                                map = f0;
                                if (map.containsKey(str3)) {
                                    iIntValue = ((Integer) map.get(r1.a)).intValue();
                                } else {
                                    iIntValue = -1;
                                }
                            } else {
                                iIntValue = -1;
                            }
                            if (r1.r == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            s54Var.p = r1.m;
                            s54Var.q = r1.n;
                            s54Var.t = f;
                            s54Var.s = i6;
                            s54Var.u = r1.v;
                            s54Var.v = r1.w;
                            s54Var.w = ke0Var;
                        } else if (!"application/x-subrip".equals(str6)) {
                            throw new z11("Unexpected MIME type.", null, true, 1);
                        }
                        str4 = r1.a;
                        if (str4 != null) {
                            s54Var.b = r1.a;
                        }
                        s54Var.a = Integer.toString(i22);
                        s54Var.k = str6;
                        s54Var.l = i2;
                        s54Var.c = r1.W;
                        s54Var.d = i217;
                        s54Var.m = list2;
                        s54Var.h = str2;
                        s54Var.n = r1.l;
                        th4 th4Var13 = new th4(s54Var);
                        m63 m63VarE13 = ((a84) ct5Var).e(new an3(r1.c, false));
                        r1.X = m63VarE13;
                        m63VarE13.a(th4Var13);
                        this.c.put(r1.c, r1);
                        break;
                    case 13:
                        List listSingletonList2 = Collections.singletonList(r1.a(str5));
                        zu1 zu1VarA = l52.a(r1.k);
                        r1.Q = zu1VarA.a;
                        r1.O = zu1VarA.b;
                        str6 = "audio/mp4a-latm";
                        str2 = zu1VarA.c;
                        list3 = listSingletonList2;
                        i2 = -1;
                        list5 = list3;
                        iA = -1;
                        list2 = list5;
                        bArr = r1.N;
                        if (bArr != null) {
                            str2 = vg1VarA.a;
                            str6 = "video/dolby-vision";
                        }
                        boolean z14 = r1.V;
                        if (r1.U) {
                            i3 = 2;
                        } else {
                            i3 = 0;
                        }
                        int i218 = (z14 ? 1 : 0) | i3;
                        s54Var = new s54();
                        if ("audio".equals(el2.c(str6))) {
                            s54Var.x = r1.O;
                            s54Var.y = r1.Q;
                            s54Var.z = iA;
                        } else if ("video".equals(el2.c(str6))) {
                            if (r1.q == 0) {
                                i8 = r1.o;
                                i4 = -1;
                                if (i8 == -1) {
                                    i8 = r1.m;
                                }
                                r1.o = i8;
                                i9 = r1.p;
                                if (i9 == -1) {
                                    i9 = r1.n;
                                }
                                r1.p = i9;
                            } else {
                                i4 = -1;
                            }
                            i5 = r1.o;
                            if (i5 != i4) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (r1.x) {
                                if (r1.D != -1.0f) {
                                    bArr2 = null;
                                } else {
                                    bArr2 = null;
                                }
                                ke0Var = new ke0(r1.y, r1.A, r1.z, bArr2);
                            } else {
                                ke0Var = null;
                            }
                            str3 = r1.a;
                            if (str3 != null) {
                                map = f0;
                                if (map.containsKey(str3)) {
                                    iIntValue = ((Integer) map.get(r1.a)).intValue();
                                } else {
                                    iIntValue = -1;
                                }
                            } else {
                                iIntValue = -1;
                            }
                            if (r1.r == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            s54Var.p = r1.m;
                            s54Var.q = r1.n;
                            s54Var.t = f;
                            s54Var.s = i6;
                            s54Var.u = r1.v;
                            s54Var.v = r1.w;
                            s54Var.w = ke0Var;
                        } else if (!"application/x-subrip".equals(str6)) {
                            throw new z11("Unexpected MIME type.", null, true, 1);
                        }
                        str4 = r1.a;
                        if (str4 != null) {
                            s54Var.b = r1.a;
                        }
                        s54Var.a = Integer.toString(i22);
                        s54Var.k = str6;
                        s54Var.l = i2;
                        s54Var.c = r1.W;
                        s54Var.d = i218;
                        s54Var.m = list2;
                        s54Var.h = str2;
                        s54Var.n = r1.l;
                        th4 th4Var14 = new th4(s54Var);
                        m63 m63VarE14 = ((a84) ct5Var).e(new an3(r1.c, false));
                        r1.X = m63VarE14;
                        m63VarE14.a(th4Var14);
                        this.c.put(r1.c, r1);
                        break;
                    case 14:
                        str6 = "audio/ac3";
                        i2 = -1;
                        list = listSingletonList;
                        str2 = null;
                        list5 = list;
                        iA = -1;
                        list2 = list5;
                        bArr = r1.N;
                        if (bArr != null) {
                            str2 = vg1VarA.a;
                            str6 = "video/dolby-vision";
                        }
                        boolean z15 = r1.V;
                        if (r1.U) {
                            i3 = 2;
                        } else {
                            i3 = 0;
                        }
                        int i219 = (z15 ? 1 : 0) | i3;
                        s54Var = new s54();
                        if ("audio".equals(el2.c(str6))) {
                            s54Var.x = r1.O;
                            s54Var.y = r1.Q;
                            s54Var.z = iA;
                        } else if ("video".equals(el2.c(str6))) {
                            if (r1.q == 0) {
                                i8 = r1.o;
                                i4 = -1;
                                if (i8 == -1) {
                                    i8 = r1.m;
                                }
                                r1.o = i8;
                                i9 = r1.p;
                                if (i9 == -1) {
                                    i9 = r1.n;
                                }
                                r1.p = i9;
                            } else {
                                i4 = -1;
                            }
                            i5 = r1.o;
                            if (i5 != i4) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (r1.x) {
                                if (r1.D != -1.0f) {
                                    bArr2 = null;
                                } else {
                                    bArr2 = null;
                                }
                                ke0Var = new ke0(r1.y, r1.A, r1.z, bArr2);
                            } else {
                                ke0Var = null;
                            }
                            str3 = r1.a;
                            if (str3 != null) {
                                map = f0;
                                if (map.containsKey(str3)) {
                                    iIntValue = ((Integer) map.get(r1.a)).intValue();
                                } else {
                                    iIntValue = -1;
                                }
                            } else {
                                iIntValue = -1;
                            }
                            if (r1.r == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            s54Var.p = r1.m;
                            s54Var.q = r1.n;
                            s54Var.t = f;
                            s54Var.s = i6;
                            s54Var.u = r1.v;
                            s54Var.v = r1.w;
                            s54Var.w = ke0Var;
                        } else if (!"application/x-subrip".equals(str6)) {
                            throw new z11("Unexpected MIME type.", null, true, 1);
                        }
                        str4 = r1.a;
                        if (str4 != null) {
                            s54Var.b = r1.a;
                        }
                        s54Var.a = Integer.toString(i22);
                        s54Var.k = str6;
                        s54Var.l = i2;
                        s54Var.c = r1.W;
                        s54Var.d = i219;
                        s54Var.m = list2;
                        s54Var.h = str2;
                        s54Var.n = r1.l;
                        th4 th4Var15 = new th4(s54Var);
                        m63 m63VarE15 = ((a84) ct5Var).e(new an3(r1.c, false));
                        r1.X = m63VarE15;
                        m63VarE15.a(th4Var15);
                        this.c.put(r1.c, r1);
                        break;
                    case 15:
                    case 21:
                        str6 = "audio/vnd.dts";
                        i2 = -1;
                        list = listSingletonList;
                        str2 = null;
                        list5 = list;
                        iA = -1;
                        list2 = list5;
                        bArr = r1.N;
                        if (bArr != null) {
                            str2 = vg1VarA.a;
                            str6 = "video/dolby-vision";
                        }
                        boolean z16 = r1.V;
                        if (r1.U) {
                            i3 = 2;
                        } else {
                            i3 = 0;
                        }
                        int i2110 = (z16 ? 1 : 0) | i3;
                        s54Var = new s54();
                        if ("audio".equals(el2.c(str6))) {
                            s54Var.x = r1.O;
                            s54Var.y = r1.Q;
                            s54Var.z = iA;
                        } else if ("video".equals(el2.c(str6))) {
                            if (r1.q == 0) {
                                i8 = r1.o;
                                i4 = -1;
                                if (i8 == -1) {
                                    i8 = r1.m;
                                }
                                r1.o = i8;
                                i9 = r1.p;
                                if (i9 == -1) {
                                    i9 = r1.n;
                                }
                                r1.p = i9;
                            } else {
                                i4 = -1;
                            }
                            i5 = r1.o;
                            if (i5 != i4) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (r1.x) {
                                if (r1.D != -1.0f) {
                                    bArr2 = null;
                                } else {
                                    bArr2 = null;
                                }
                                ke0Var = new ke0(r1.y, r1.A, r1.z, bArr2);
                            } else {
                                ke0Var = null;
                            }
                            str3 = r1.a;
                            if (str3 != null) {
                                map = f0;
                                if (map.containsKey(str3)) {
                                    iIntValue = ((Integer) map.get(r1.a)).intValue();
                                } else {
                                    iIntValue = -1;
                                }
                            } else {
                                iIntValue = -1;
                            }
                            if (r1.r == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            s54Var.p = r1.m;
                            s54Var.q = r1.n;
                            s54Var.t = f;
                            s54Var.s = i6;
                            s54Var.u = r1.v;
                            s54Var.v = r1.w;
                            s54Var.w = ke0Var;
                        } else if (!"application/x-subrip".equals(str6)) {
                            throw new z11("Unexpected MIME type.", null, true, 1);
                        }
                        str4 = r1.a;
                        if (str4 != null) {
                            s54Var.b = r1.a;
                        }
                        s54Var.a = Integer.toString(i22);
                        s54Var.k = str6;
                        s54Var.l = i2;
                        s54Var.c = r1.W;
                        s54Var.d = i2110;
                        s54Var.m = list2;
                        s54Var.h = str2;
                        s54Var.n = r1.l;
                        th4 th4Var16 = new th4(s54Var);
                        m63 m63VarE16 = ((a84) ct5Var).e(new an3(r1.c, false));
                        r1.X = m63VarE16;
                        m63VarE16.a(th4Var16);
                        this.c.put(r1.c, r1);
                        break;
                    case 16:
                        str6 = "video/av01";
                        i2 = -1;
                        list = listSingletonList;
                        str2 = null;
                        list5 = list;
                        iA = -1;
                        list2 = list5;
                        bArr = r1.N;
                        if (bArr != null) {
                            str2 = vg1VarA.a;
                            str6 = "video/dolby-vision";
                        }
                        boolean z17 = r1.V;
                        if (r1.U) {
                            i3 = 2;
                        } else {
                            i3 = 0;
                        }
                        int i2111 = (z17 ? 1 : 0) | i3;
                        s54Var = new s54();
                        if ("audio".equals(el2.c(str6))) {
                            s54Var.x = r1.O;
                            s54Var.y = r1.Q;
                            s54Var.z = iA;
                        } else if ("video".equals(el2.c(str6))) {
                            if (r1.q == 0) {
                                i8 = r1.o;
                                i4 = -1;
                                if (i8 == -1) {
                                    i8 = r1.m;
                                }
                                r1.o = i8;
                                i9 = r1.p;
                                if (i9 == -1) {
                                    i9 = r1.n;
                                }
                                r1.p = i9;
                            } else {
                                i4 = -1;
                            }
                            i5 = r1.o;
                            if (i5 != i4) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (r1.x) {
                                if (r1.D != -1.0f) {
                                    bArr2 = null;
                                } else {
                                    bArr2 = null;
                                }
                                ke0Var = new ke0(r1.y, r1.A, r1.z, bArr2);
                            } else {
                                ke0Var = null;
                            }
                            str3 = r1.a;
                            if (str3 != null) {
                                map = f0;
                                if (map.containsKey(str3)) {
                                    iIntValue = ((Integer) map.get(r1.a)).intValue();
                                } else {
                                    iIntValue = -1;
                                }
                            } else {
                                iIntValue = -1;
                            }
                            if (r1.r == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            s54Var.p = r1.m;
                            s54Var.q = r1.n;
                            s54Var.t = f;
                            s54Var.s = i6;
                            s54Var.u = r1.v;
                            s54Var.v = r1.w;
                            s54Var.w = ke0Var;
                        } else if (!"application/x-subrip".equals(str6)) {
                            throw new z11("Unexpected MIME type.", null, true, 1);
                        }
                        str4 = r1.a;
                        if (str4 != null) {
                            s54Var.b = r1.a;
                        }
                        s54Var.a = Integer.toString(i22);
                        s54Var.k = str6;
                        s54Var.l = i2;
                        s54Var.c = r1.W;
                        s54Var.d = i2111;
                        s54Var.m = list2;
                        s54Var.h = str2;
                        s54Var.n = r1.l;
                        th4 th4Var17 = new th4(s54Var);
                        m63 m63VarE17 = ((a84) ct5Var).e(new an3(r1.c, false));
                        r1.X = m63VarE17;
                        m63VarE17.a(th4Var17);
                        this.c.put(r1.c, r1);
                        break;
                    case 17:
                        str6 = "video/x-vnd.on2.vp8";
                        i2 = -1;
                        list = listSingletonList;
                        str2 = null;
                        list5 = list;
                        iA = -1;
                        list2 = list5;
                        bArr = r1.N;
                        if (bArr != null) {
                            str2 = vg1VarA.a;
                            str6 = "video/dolby-vision";
                        }
                        boolean z18 = r1.V;
                        if (r1.U) {
                            i3 = 2;
                        } else {
                            i3 = 0;
                        }
                        int i2112 = (z18 ? 1 : 0) | i3;
                        s54Var = new s54();
                        if ("audio".equals(el2.c(str6))) {
                            s54Var.x = r1.O;
                            s54Var.y = r1.Q;
                            s54Var.z = iA;
                        } else if ("video".equals(el2.c(str6))) {
                            if (r1.q == 0) {
                                i8 = r1.o;
                                i4 = -1;
                                if (i8 == -1) {
                                    i8 = r1.m;
                                }
                                r1.o = i8;
                                i9 = r1.p;
                                if (i9 == -1) {
                                    i9 = r1.n;
                                }
                                r1.p = i9;
                            } else {
                                i4 = -1;
                            }
                            i5 = r1.o;
                            if (i5 != i4) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (r1.x) {
                                if (r1.D != -1.0f) {
                                    bArr2 = null;
                                } else {
                                    bArr2 = null;
                                }
                                ke0Var = new ke0(r1.y, r1.A, r1.z, bArr2);
                            } else {
                                ke0Var = null;
                            }
                            str3 = r1.a;
                            if (str3 != null) {
                                map = f0;
                                if (map.containsKey(str3)) {
                                    iIntValue = ((Integer) map.get(r1.a)).intValue();
                                } else {
                                    iIntValue = -1;
                                }
                            } else {
                                iIntValue = -1;
                            }
                            if (r1.r == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            s54Var.p = r1.m;
                            s54Var.q = r1.n;
                            s54Var.t = f;
                            s54Var.s = i6;
                            s54Var.u = r1.v;
                            s54Var.v = r1.w;
                            s54Var.w = ke0Var;
                        } else if (!"application/x-subrip".equals(str6)) {
                            throw new z11("Unexpected MIME type.", null, true, 1);
                        }
                        str4 = r1.a;
                        if (str4 != null) {
                            s54Var.b = r1.a;
                        }
                        s54Var.a = Integer.toString(i22);
                        s54Var.k = str6;
                        s54Var.l = i2;
                        s54Var.c = r1.W;
                        s54Var.d = i2112;
                        s54Var.m = list2;
                        s54Var.h = str2;
                        s54Var.n = r1.l;
                        th4 th4Var18 = new th4(s54Var);
                        m63 m63VarE18 = ((a84) ct5Var).e(new an3(r1.c, false));
                        r1.X = m63VarE18;
                        m63VarE18.a(th4Var18);
                        this.c.put(r1.c, r1);
                        break;
                    case 18:
                        str6 = "video/x-vnd.on2.vp9";
                        i2 = -1;
                        list = listSingletonList;
                        str2 = null;
                        list5 = list;
                        iA = -1;
                        list2 = list5;
                        bArr = r1.N;
                        if (bArr != null) {
                            str2 = vg1VarA.a;
                            str6 = "video/dolby-vision";
                        }
                        boolean z19 = r1.V;
                        if (r1.U) {
                            i3 = 2;
                        } else {
                            i3 = 0;
                        }
                        int i2113 = (z19 ? 1 : 0) | i3;
                        s54Var = new s54();
                        if ("audio".equals(el2.c(str6))) {
                            s54Var.x = r1.O;
                            s54Var.y = r1.Q;
                            s54Var.z = iA;
                        } else if ("video".equals(el2.c(str6))) {
                            if (r1.q == 0) {
                                i8 = r1.o;
                                i4 = -1;
                                if (i8 == -1) {
                                    i8 = r1.m;
                                }
                                r1.o = i8;
                                i9 = r1.p;
                                if (i9 == -1) {
                                    i9 = r1.n;
                                }
                                r1.p = i9;
                            } else {
                                i4 = -1;
                            }
                            i5 = r1.o;
                            if (i5 != i4) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (r1.x) {
                                if (r1.D != -1.0f) {
                                    bArr2 = null;
                                } else {
                                    bArr2 = null;
                                }
                                ke0Var = new ke0(r1.y, r1.A, r1.z, bArr2);
                            } else {
                                ke0Var = null;
                            }
                            str3 = r1.a;
                            if (str3 != null) {
                                map = f0;
                                if (map.containsKey(str3)) {
                                    iIntValue = ((Integer) map.get(r1.a)).intValue();
                                } else {
                                    iIntValue = -1;
                                }
                            } else {
                                iIntValue = -1;
                            }
                            if (r1.r == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            s54Var.p = r1.m;
                            s54Var.q = r1.n;
                            s54Var.t = f;
                            s54Var.s = i6;
                            s54Var.u = r1.v;
                            s54Var.v = r1.w;
                            s54Var.w = ke0Var;
                        } else if (!"application/x-subrip".equals(str6)) {
                            throw new z11("Unexpected MIME type.", null, true, 1);
                        }
                        str4 = r1.a;
                        if (str4 != null) {
                            s54Var.b = r1.a;
                        }
                        s54Var.a = Integer.toString(i22);
                        s54Var.k = str6;
                        s54Var.l = i2;
                        s54Var.c = r1.W;
                        s54Var.d = i2113;
                        s54Var.m = list2;
                        s54Var.h = str2;
                        s54Var.n = r1.l;
                        th4 th4Var19 = new th4(s54Var);
                        m63 m63VarE19 = ((a84) ct5Var).e(new an3(r1.c, false));
                        r1.X = m63VarE19;
                        m63VarE19.a(th4Var19);
                        this.c.put(r1.c, r1);
                        break;
                    case 19:
                        str6 = "application/pgs";
                        i2 = -1;
                        list = listSingletonList;
                        str2 = null;
                        list5 = list;
                        iA = -1;
                        list2 = list5;
                        bArr = r1.N;
                        if (bArr != null) {
                            str2 = vg1VarA.a;
                            str6 = "video/dolby-vision";
                        }
                        boolean z110 = r1.V;
                        if (r1.U) {
                            i3 = 2;
                        } else {
                            i3 = 0;
                        }
                        int i2114 = (z110 ? 1 : 0) | i3;
                        s54Var = new s54();
                        if ("audio".equals(el2.c(str6))) {
                            s54Var.x = r1.O;
                            s54Var.y = r1.Q;
                            s54Var.z = iA;
                        } else if ("video".equals(el2.c(str6))) {
                            if (r1.q == 0) {
                                i8 = r1.o;
                                i4 = -1;
                                if (i8 == -1) {
                                    i8 = r1.m;
                                }
                                r1.o = i8;
                                i9 = r1.p;
                                if (i9 == -1) {
                                    i9 = r1.n;
                                }
                                r1.p = i9;
                            } else {
                                i4 = -1;
                            }
                            i5 = r1.o;
                            if (i5 != i4) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (r1.x) {
                                if (r1.D != -1.0f) {
                                    bArr2 = null;
                                } else {
                                    bArr2 = null;
                                }
                                ke0Var = new ke0(r1.y, r1.A, r1.z, bArr2);
                            } else {
                                ke0Var = null;
                            }
                            str3 = r1.a;
                            if (str3 != null) {
                                map = f0;
                                if (map.containsKey(str3)) {
                                    iIntValue = ((Integer) map.get(r1.a)).intValue();
                                } else {
                                    iIntValue = -1;
                                }
                            } else {
                                iIntValue = -1;
                            }
                            if (r1.r == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            s54Var.p = r1.m;
                            s54Var.q = r1.n;
                            s54Var.t = f;
                            s54Var.s = i6;
                            s54Var.u = r1.v;
                            s54Var.v = r1.w;
                            s54Var.w = ke0Var;
                        } else if (!"application/x-subrip".equals(str6)) {
                            throw new z11("Unexpected MIME type.", null, true, 1);
                        }
                        str4 = r1.a;
                        if (str4 != null) {
                            s54Var.b = r1.a;
                        }
                        s54Var.a = Integer.toString(i22);
                        s54Var.k = str6;
                        s54Var.l = i2;
                        s54Var.c = r1.W;
                        s54Var.d = i2114;
                        s54Var.m = list2;
                        s54Var.h = str2;
                        s54Var.n = r1.l;
                        th4 th4Var110 = new th4(s54Var);
                        m63 m63VarE110 = ((a84) ct5Var).e(new an3(r1.c, false));
                        r1.X = m63VarE110;
                        m63VarE110.a(th4Var110);
                        this.c.put(r1.c, r1);
                        break;
                    case 20:
                        str6 = "video/x-unknown";
                        i2 = -1;
                        list = listSingletonList;
                        str2 = null;
                        list5 = list;
                        iA = -1;
                        list2 = list5;
                        bArr = r1.N;
                        if (bArr != null) {
                            str2 = vg1VarA.a;
                            str6 = "video/dolby-vision";
                        }
                        boolean z111 = r1.V;
                        if (r1.U) {
                            i3 = 2;
                        } else {
                            i3 = 0;
                        }
                        int i2115 = (z111 ? 1 : 0) | i3;
                        s54Var = new s54();
                        if ("audio".equals(el2.c(str6))) {
                            s54Var.x = r1.O;
                            s54Var.y = r1.Q;
                            s54Var.z = iA;
                        } else if ("video".equals(el2.c(str6))) {
                            if (r1.q == 0) {
                                i8 = r1.o;
                                i4 = -1;
                                if (i8 == -1) {
                                    i8 = r1.m;
                                }
                                r1.o = i8;
                                i9 = r1.p;
                                if (i9 == -1) {
                                    i9 = r1.n;
                                }
                                r1.p = i9;
                            } else {
                                i4 = -1;
                            }
                            i5 = r1.o;
                            if (i5 != i4) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (r1.x) {
                                if (r1.D != -1.0f) {
                                    bArr2 = null;
                                } else {
                                    bArr2 = null;
                                }
                                ke0Var = new ke0(r1.y, r1.A, r1.z, bArr2);
                            } else {
                                ke0Var = null;
                            }
                            str3 = r1.a;
                            if (str3 != null) {
                                map = f0;
                                if (map.containsKey(str3)) {
                                    iIntValue = ((Integer) map.get(r1.a)).intValue();
                                } else {
                                    iIntValue = -1;
                                }
                            } else {
                                iIntValue = -1;
                            }
                            if (r1.r == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            s54Var.p = r1.m;
                            s54Var.q = r1.n;
                            s54Var.t = f;
                            s54Var.s = i6;
                            s54Var.u = r1.v;
                            s54Var.v = r1.w;
                            s54Var.w = ke0Var;
                        } else if (!"application/x-subrip".equals(str6)) {
                            throw new z11("Unexpected MIME type.", null, true, 1);
                        }
                        str4 = r1.a;
                        if (str4 != null) {
                            s54Var.b = r1.a;
                        }
                        s54Var.a = Integer.toString(i22);
                        s54Var.k = str6;
                        s54Var.l = i2;
                        s54Var.c = r1.W;
                        s54Var.d = i2115;
                        s54Var.m = list2;
                        s54Var.h = str2;
                        s54Var.n = r1.l;
                        th4 th4Var111 = new th4(s54Var);
                        m63 m63VarE111 = ((a84) ct5Var).e(new an3(r1.c, false));
                        r1.X = m63VarE111;
                        m63VarE111.a(th4Var111);
                        this.c.put(r1.c, r1);
                        break;
                    case 22:
                        if (r1.P == 32) {
                            list2 = null;
                            i2 = -1;
                            str2 = null;
                            iA = 4;
                        } else {
                            LogInstrumentation.w("MatroskaExtractor", "Unsupported floating point PCM bit depth: " + r1.P + ". Setting mimeType to audio/x-unknown");
                            str6 = "audio/x-unknown";
                            i2 = -1;
                            list = listSingletonList;
                            str2 = null;
                            list5 = list;
                            iA = -1;
                            list2 = list5;
                        }
                        bArr = r1.N;
                        if (bArr != null) {
                            str2 = vg1VarA.a;
                            str6 = "video/dolby-vision";
                        }
                        boolean z112 = r1.V;
                        if (r1.U) {
                            i3 = 2;
                        } else {
                            i3 = 0;
                        }
                        int i2116 = (z112 ? 1 : 0) | i3;
                        s54Var = new s54();
                        if ("audio".equals(el2.c(str6))) {
                            s54Var.x = r1.O;
                            s54Var.y = r1.Q;
                            s54Var.z = iA;
                        } else if ("video".equals(el2.c(str6))) {
                            if (r1.q == 0) {
                                i8 = r1.o;
                                i4 = -1;
                                if (i8 == -1) {
                                    i8 = r1.m;
                                }
                                r1.o = i8;
                                i9 = r1.p;
                                if (i9 == -1) {
                                    i9 = r1.n;
                                }
                                r1.p = i9;
                            } else {
                                i4 = -1;
                            }
                            i5 = r1.o;
                            if (i5 != i4) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (r1.x) {
                                if (r1.D != -1.0f) {
                                    bArr2 = null;
                                } else {
                                    bArr2 = null;
                                }
                                ke0Var = new ke0(r1.y, r1.A, r1.z, bArr2);
                            } else {
                                ke0Var = null;
                            }
                            str3 = r1.a;
                            if (str3 != null) {
                                map = f0;
                                if (map.containsKey(str3)) {
                                    iIntValue = ((Integer) map.get(r1.a)).intValue();
                                } else {
                                    iIntValue = -1;
                                }
                            } else {
                                iIntValue = -1;
                            }
                            if (r1.r == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            s54Var.p = r1.m;
                            s54Var.q = r1.n;
                            s54Var.t = f;
                            s54Var.s = i6;
                            s54Var.u = r1.v;
                            s54Var.v = r1.w;
                            s54Var.w = ke0Var;
                        } else if (!"application/x-subrip".equals(str6)) {
                            throw new z11("Unexpected MIME type.", null, true, 1);
                        }
                        str4 = r1.a;
                        if (str4 != null) {
                            s54Var.b = r1.a;
                        }
                        s54Var.a = Integer.toString(i22);
                        s54Var.k = str6;
                        s54Var.l = i2;
                        s54Var.c = r1.W;
                        s54Var.d = i2116;
                        s54Var.m = list2;
                        s54Var.h = str2;
                        s54Var.n = r1.l;
                        th4 th4Var112 = new th4(s54Var);
                        m63 m63VarE112 = ((a84) ct5Var).e(new an3(r1.c, false));
                        r1.X = m63VarE112;
                        m63VarE112.a(th4Var112);
                        this.c.put(r1.c, r1);
                        break;
                    case 23:
                        int i40 = r1.P;
                        if (i40 != 8) {
                            if (i40 != 16) {
                                LogInstrumentation.w("MatroskaExtractor", "Unsupported big endian PCM bit depth: " + r1.P + ". Setting mimeType to audio/x-unknown");
                                str6 = "audio/x-unknown";
                                i2 = -1;
                                list = listSingletonList;
                                str2 = null;
                                list5 = list;
                                iA = -1;
                                list2 = list5;
                                bArr = r1.N;
                                if (bArr != null) {
                                    str2 = vg1VarA.a;
                                    str6 = "video/dolby-vision";
                                }
                                boolean z113 = r1.V;
                                if (r1.U) {
                                    i3 = 2;
                                } else {
                                    i3 = 0;
                                }
                                int i2117 = (z113 ? 1 : 0) | i3;
                                s54Var = new s54();
                                if ("audio".equals(el2.c(str6))) {
                                    s54Var.x = r1.O;
                                    s54Var.y = r1.Q;
                                    s54Var.z = iA;
                                } else if ("video".equals(el2.c(str6))) {
                                    if (r1.q == 0) {
                                        i8 = r1.o;
                                        i4 = -1;
                                        if (i8 == -1) {
                                            i8 = r1.m;
                                        }
                                        r1.o = i8;
                                        i9 = r1.p;
                                        if (i9 == -1) {
                                            i9 = r1.n;
                                        }
                                        r1.p = i9;
                                    } else {
                                        i4 = -1;
                                    }
                                    i5 = r1.o;
                                    if (i5 != i4) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (r1.x) {
                                        if (r1.D != -1.0f) {
                                            bArr2 = null;
                                        } else {
                                            bArr2 = null;
                                        }
                                        ke0Var = new ke0(r1.y, r1.A, r1.z, bArr2);
                                    } else {
                                        ke0Var = null;
                                    }
                                    str3 = r1.a;
                                    if (str3 != null) {
                                        map = f0;
                                        if (map.containsKey(str3)) {
                                            iIntValue = ((Integer) map.get(r1.a)).intValue();
                                        } else {
                                            iIntValue = -1;
                                        }
                                    } else {
                                        iIntValue = -1;
                                    }
                                    if (r1.r == 0) {
                                        i6 = iIntValue;
                                    } else {
                                        i6 = iIntValue;
                                    }
                                    s54Var.p = r1.m;
                                    s54Var.q = r1.n;
                                    s54Var.t = f;
                                    s54Var.s = i6;
                                    s54Var.u = r1.v;
                                    s54Var.v = r1.w;
                                    s54Var.w = ke0Var;
                                } else if (!"application/x-subrip".equals(str6)) {
                                    throw new z11("Unexpected MIME type.", null, true, 1);
                                }
                                str4 = r1.a;
                                if (str4 != null) {
                                    s54Var.b = r1.a;
                                }
                                s54Var.a = Integer.toString(i22);
                                s54Var.k = str6;
                                s54Var.l = i2;
                                s54Var.c = r1.W;
                                s54Var.d = i2117;
                                s54Var.m = list2;
                                s54Var.h = str2;
                                s54Var.n = r1.l;
                                th4 th4Var113 = new th4(s54Var);
                                m63 m63VarE113 = ((a84) ct5Var).e(new an3(r1.c, false));
                                r1.X = m63VarE113;
                                m63VarE113.a(th4Var113);
                                this.c.put(r1.c, r1);
                            } else {
                                iA = 268435456;
                            }
                        }
                        list2 = null;
                        i2 = -1;
                        str2 = null;
                        bArr = r1.N;
                        if (bArr != null) {
                            str2 = vg1VarA.a;
                            str6 = "video/dolby-vision";
                        }
                        boolean z114 = r1.V;
                        if (r1.U) {
                            i3 = 2;
                        } else {
                            i3 = 0;
                        }
                        int i2118 = (z114 ? 1 : 0) | i3;
                        s54Var = new s54();
                        if ("audio".equals(el2.c(str6))) {
                            s54Var.x = r1.O;
                            s54Var.y = r1.Q;
                            s54Var.z = iA;
                        } else if ("video".equals(el2.c(str6))) {
                            if (r1.q == 0) {
                                i8 = r1.o;
                                i4 = -1;
                                if (i8 == -1) {
                                    i8 = r1.m;
                                }
                                r1.o = i8;
                                i9 = r1.p;
                                if (i9 == -1) {
                                    i9 = r1.n;
                                }
                                r1.p = i9;
                            } else {
                                i4 = -1;
                            }
                            i5 = r1.o;
                            if (i5 != i4) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (r1.x) {
                                if (r1.D != -1.0f) {
                                    bArr2 = null;
                                } else {
                                    bArr2 = null;
                                }
                                ke0Var = new ke0(r1.y, r1.A, r1.z, bArr2);
                            } else {
                                ke0Var = null;
                            }
                            str3 = r1.a;
                            if (str3 != null) {
                                map = f0;
                                if (map.containsKey(str3)) {
                                    iIntValue = ((Integer) map.get(r1.a)).intValue();
                                } else {
                                    iIntValue = -1;
                                }
                            } else {
                                iIntValue = -1;
                            }
                            if (r1.r == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            s54Var.p = r1.m;
                            s54Var.q = r1.n;
                            s54Var.t = f;
                            s54Var.s = i6;
                            s54Var.u = r1.v;
                            s54Var.v = r1.w;
                            s54Var.w = ke0Var;
                        } else if (!"application/x-subrip".equals(str6)) {
                            throw new z11("Unexpected MIME type.", null, true, 1);
                        }
                        str4 = r1.a;
                        if (str4 != null) {
                            s54Var.b = r1.a;
                        }
                        s54Var.a = Integer.toString(i22);
                        s54Var.k = str6;
                        s54Var.l = i2;
                        s54Var.c = r1.W;
                        s54Var.d = i2118;
                        s54Var.m = list2;
                        s54Var.h = str2;
                        s54Var.n = r1.l;
                        th4 th4Var114 = new th4(s54Var);
                        m63 m63VarE114 = ((a84) ct5Var).e(new an3(r1.c, false));
                        r1.X = m63VarE114;
                        m63VarE114.a(th4Var114);
                        this.c.put(r1.c, r1);
                        break;
                    case 24:
                        iA = up3.a(r1.P);
                        if (iA == 0) {
                            LogInstrumentation.w("MatroskaExtractor", "Unsupported little endian PCM bit depth: " + r1.P + ". Setting mimeType to audio/x-unknown");
                            str6 = "audio/x-unknown";
                            i2 = -1;
                            list = listSingletonList;
                            str2 = null;
                            list5 = list;
                            iA = -1;
                            list2 = list5;
                        } else {
                            list2 = null;
                            i2 = -1;
                            str2 = null;
                        }
                        bArr = r1.N;
                        if (bArr != null) {
                            str2 = vg1VarA.a;
                            str6 = "video/dolby-vision";
                        }
                        boolean z115 = r1.V;
                        if (r1.U) {
                            i3 = 2;
                        } else {
                            i3 = 0;
                        }
                        int i2119 = (z115 ? 1 : 0) | i3;
                        s54Var = new s54();
                        if ("audio".equals(el2.c(str6))) {
                            s54Var.x = r1.O;
                            s54Var.y = r1.Q;
                            s54Var.z = iA;
                        } else if ("video".equals(el2.c(str6))) {
                            if (r1.q == 0) {
                                i8 = r1.o;
                                i4 = -1;
                                if (i8 == -1) {
                                    i8 = r1.m;
                                }
                                r1.o = i8;
                                i9 = r1.p;
                                if (i9 == -1) {
                                    i9 = r1.n;
                                }
                                r1.p = i9;
                            } else {
                                i4 = -1;
                            }
                            i5 = r1.o;
                            if (i5 != i4) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (r1.x) {
                                if (r1.D != -1.0f) {
                                    bArr2 = null;
                                } else {
                                    bArr2 = null;
                                }
                                ke0Var = new ke0(r1.y, r1.A, r1.z, bArr2);
                            } else {
                                ke0Var = null;
                            }
                            str3 = r1.a;
                            if (str3 != null) {
                                map = f0;
                                if (map.containsKey(str3)) {
                                    iIntValue = ((Integer) map.get(r1.a)).intValue();
                                } else {
                                    iIntValue = -1;
                                }
                            } else {
                                iIntValue = -1;
                            }
                            if (r1.r == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            s54Var.p = r1.m;
                            s54Var.q = r1.n;
                            s54Var.t = f;
                            s54Var.s = i6;
                            s54Var.u = r1.v;
                            s54Var.v = r1.w;
                            s54Var.w = ke0Var;
                        } else if (!"application/x-subrip".equals(str6)) {
                            throw new z11("Unexpected MIME type.", null, true, 1);
                        }
                        str4 = r1.a;
                        if (str4 != null) {
                            s54Var.b = r1.a;
                        }
                        s54Var.a = Integer.toString(i22);
                        s54Var.k = str6;
                        s54Var.l = i2;
                        s54Var.c = r1.W;
                        s54Var.d = i2119;
                        s54Var.m = list2;
                        s54Var.h = str2;
                        s54Var.n = r1.l;
                        th4 th4Var115 = new th4(s54Var);
                        m63 m63VarE115 = ((a84) ct5Var).e(new an3(r1.c, false));
                        r1.X = m63VarE115;
                        m63VarE115.a(th4Var115);
                        this.c.put(r1.c, r1);
                        break;
                    case 25:
                        str6 = "text/x-ssa";
                        listSingletonList = u43.h(c0, r1.a(str5));
                        i2 = -1;
                        list = listSingletonList;
                        str2 = null;
                        list5 = list;
                        iA = -1;
                        list2 = list5;
                        bArr = r1.N;
                        if (bArr != null) {
                            str2 = vg1VarA.a;
                            str6 = "video/dolby-vision";
                        }
                        boolean z116 = r1.V;
                        if (r1.U) {
                            i3 = 2;
                        } else {
                            i3 = 0;
                        }
                        int i21110 = (z116 ? 1 : 0) | i3;
                        s54Var = new s54();
                        if ("audio".equals(el2.c(str6))) {
                            s54Var.x = r1.O;
                            s54Var.y = r1.Q;
                            s54Var.z = iA;
                        } else if ("video".equals(el2.c(str6))) {
                            if (r1.q == 0) {
                                i8 = r1.o;
                                i4 = -1;
                                if (i8 == -1) {
                                    i8 = r1.m;
                                }
                                r1.o = i8;
                                i9 = r1.p;
                                if (i9 == -1) {
                                    i9 = r1.n;
                                }
                                r1.p = i9;
                            } else {
                                i4 = -1;
                            }
                            i5 = r1.o;
                            if (i5 != i4) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (r1.x) {
                                if (r1.D != -1.0f) {
                                    bArr2 = null;
                                } else {
                                    bArr2 = null;
                                }
                                ke0Var = new ke0(r1.y, r1.A, r1.z, bArr2);
                            } else {
                                ke0Var = null;
                            }
                            str3 = r1.a;
                            if (str3 != null) {
                                map = f0;
                                if (map.containsKey(str3)) {
                                    iIntValue = ((Integer) map.get(r1.a)).intValue();
                                } else {
                                    iIntValue = -1;
                                }
                            } else {
                                iIntValue = -1;
                            }
                            if (r1.r == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            s54Var.p = r1.m;
                            s54Var.q = r1.n;
                            s54Var.t = f;
                            s54Var.s = i6;
                            s54Var.u = r1.v;
                            s54Var.v = r1.w;
                            s54Var.w = ke0Var;
                        } else if (!"application/x-subrip".equals(str6)) {
                            throw new z11("Unexpected MIME type.", null, true, 1);
                        }
                        str4 = r1.a;
                        if (str4 != null) {
                            s54Var.b = r1.a;
                        }
                        s54Var.a = Integer.toString(i22);
                        s54Var.k = str6;
                        s54Var.l = i2;
                        s54Var.c = r1.W;
                        s54Var.d = i21110;
                        s54Var.m = list2;
                        s54Var.h = str2;
                        s54Var.n = r1.l;
                        th4 th4Var116 = new th4(s54Var);
                        m63 m63VarE116 = ((a84) ct5Var).e(new an3(r1.c, false));
                        r1.X = m63VarE116;
                        m63VarE116.a(th4Var116);
                        this.c.put(r1.c, r1);
                        break;
                    case 26:
                        xu0 xu0VarA = xu0.a(new t70(r1.a(str5)));
                        List list6 = xu0VarA.a;
                        r1.Y = xu0VarA.b;
                        str = xu0VarA.d;
                        str6 = "video/hevc";
                        list4 = list6;
                        str2 = str;
                        list3 = list4;
                        i2 = -1;
                        list5 = list3;
                        iA = -1;
                        list2 = list5;
                        bArr = r1.N;
                        if (bArr != null) {
                            str2 = vg1VarA.a;
                            str6 = "video/dolby-vision";
                        }
                        boolean z117 = r1.V;
                        if (r1.U) {
                            i3 = 2;
                        } else {
                            i3 = 0;
                        }
                        int i21111 = (z117 ? 1 : 0) | i3;
                        s54Var = new s54();
                        if ("audio".equals(el2.c(str6))) {
                            s54Var.x = r1.O;
                            s54Var.y = r1.Q;
                            s54Var.z = iA;
                        } else if ("video".equals(el2.c(str6))) {
                            if (r1.q == 0) {
                                i8 = r1.o;
                                i4 = -1;
                                if (i8 == -1) {
                                    i8 = r1.m;
                                }
                                r1.o = i8;
                                i9 = r1.p;
                                if (i9 == -1) {
                                    i9 = r1.n;
                                }
                                r1.p = i9;
                            } else {
                                i4 = -1;
                            }
                            i5 = r1.o;
                            if (i5 != i4) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (r1.x) {
                                if (r1.D != -1.0f) {
                                    bArr2 = null;
                                } else {
                                    bArr2 = null;
                                }
                                ke0Var = new ke0(r1.y, r1.A, r1.z, bArr2);
                            } else {
                                ke0Var = null;
                            }
                            str3 = r1.a;
                            if (str3 != null) {
                                map = f0;
                                if (map.containsKey(str3)) {
                                    iIntValue = ((Integer) map.get(r1.a)).intValue();
                                } else {
                                    iIntValue = -1;
                                }
                            } else {
                                iIntValue = -1;
                            }
                            if (r1.r == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            s54Var.p = r1.m;
                            s54Var.q = r1.n;
                            s54Var.t = f;
                            s54Var.s = i6;
                            s54Var.u = r1.v;
                            s54Var.v = r1.w;
                            s54Var.w = ke0Var;
                        } else if (!"application/x-subrip".equals(str6)) {
                            throw new z11("Unexpected MIME type.", null, true, 1);
                        }
                        str4 = r1.a;
                        if (str4 != null) {
                            s54Var.b = r1.a;
                        }
                        s54Var.a = Integer.toString(i22);
                        s54Var.k = str6;
                        s54Var.l = i2;
                        s54Var.c = r1.W;
                        s54Var.d = i21111;
                        s54Var.m = list2;
                        s54Var.h = str2;
                        s54Var.n = r1.l;
                        th4 th4Var117 = new th4(s54Var);
                        m63 m63VarE117 = ((a84) ct5Var).e(new an3(r1.c, false));
                        r1.X = m63VarE117;
                        m63VarE117.a(th4Var117);
                        this.c.put(r1.c, r1);
                        break;
                    case 27:
                        str6 = "application/x-subrip";
                        i2 = -1;
                        list = listSingletonList;
                        str2 = null;
                        list5 = list;
                        iA = -1;
                        list2 = list5;
                        bArr = r1.N;
                        if (bArr != null) {
                            str2 = vg1VarA.a;
                            str6 = "video/dolby-vision";
                        }
                        boolean z118 = r1.V;
                        if (r1.U) {
                            i3 = 2;
                        } else {
                            i3 = 0;
                        }
                        int i21112 = (z118 ? 1 : 0) | i3;
                        s54Var = new s54();
                        if ("audio".equals(el2.c(str6))) {
                            s54Var.x = r1.O;
                            s54Var.y = r1.Q;
                            s54Var.z = iA;
                        } else if ("video".equals(el2.c(str6))) {
                            if (r1.q == 0) {
                                i8 = r1.o;
                                i4 = -1;
                                if (i8 == -1) {
                                    i8 = r1.m;
                                }
                                r1.o = i8;
                                i9 = r1.p;
                                if (i9 == -1) {
                                    i9 = r1.n;
                                }
                                r1.p = i9;
                            } else {
                                i4 = -1;
                            }
                            i5 = r1.o;
                            if (i5 != i4) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (r1.x) {
                                if (r1.D != -1.0f) {
                                    bArr2 = null;
                                } else {
                                    bArr2 = null;
                                }
                                ke0Var = new ke0(r1.y, r1.A, r1.z, bArr2);
                            } else {
                                ke0Var = null;
                            }
                            str3 = r1.a;
                            if (str3 != null) {
                                map = f0;
                                if (map.containsKey(str3)) {
                                    iIntValue = ((Integer) map.get(r1.a)).intValue();
                                } else {
                                    iIntValue = -1;
                                }
                            } else {
                                iIntValue = -1;
                            }
                            if (r1.r == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            s54Var.p = r1.m;
                            s54Var.q = r1.n;
                            s54Var.t = f;
                            s54Var.s = i6;
                            s54Var.u = r1.v;
                            s54Var.v = r1.w;
                            s54Var.w = ke0Var;
                        } else if (!"application/x-subrip".equals(str6)) {
                            throw new z11("Unexpected MIME type.", null, true, 1);
                        }
                        str4 = r1.a;
                        if (str4 != null) {
                            s54Var.b = r1.a;
                        }
                        s54Var.a = Integer.toString(i22);
                        s54Var.k = str6;
                        s54Var.l = i2;
                        s54Var.c = r1.W;
                        s54Var.d = i21112;
                        s54Var.m = list2;
                        s54Var.h = str2;
                        s54Var.n = r1.l;
                        th4 th4Var118 = new th4(s54Var);
                        m63 m63VarE118 = ((a84) ct5Var).e(new an3(r1.c, false));
                        r1.X = m63VarE118;
                        m63VarE118.a(th4Var118);
                        this.c.put(r1.c, r1);
                        break;
                    case 28:
                        str6 = "video/mpeg2";
                        i2 = -1;
                        list = listSingletonList;
                        str2 = null;
                        list5 = list;
                        iA = -1;
                        list2 = list5;
                        bArr = r1.N;
                        if (bArr != null) {
                            str2 = vg1VarA.a;
                            str6 = "video/dolby-vision";
                        }
                        boolean z119 = r1.V;
                        if (r1.U) {
                            i3 = 2;
                        } else {
                            i3 = 0;
                        }
                        int i21113 = (z119 ? 1 : 0) | i3;
                        s54Var = new s54();
                        if ("audio".equals(el2.c(str6))) {
                            s54Var.x = r1.O;
                            s54Var.y = r1.Q;
                            s54Var.z = iA;
                        } else if ("video".equals(el2.c(str6))) {
                            if (r1.q == 0) {
                                i8 = r1.o;
                                i4 = -1;
                                if (i8 == -1) {
                                    i8 = r1.m;
                                }
                                r1.o = i8;
                                i9 = r1.p;
                                if (i9 == -1) {
                                    i9 = r1.n;
                                }
                                r1.p = i9;
                            } else {
                                i4 = -1;
                            }
                            i5 = r1.o;
                            if (i5 != i4) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (r1.x) {
                                if (r1.D != -1.0f) {
                                    bArr2 = null;
                                } else {
                                    bArr2 = null;
                                }
                                ke0Var = new ke0(r1.y, r1.A, r1.z, bArr2);
                            } else {
                                ke0Var = null;
                            }
                            str3 = r1.a;
                            if (str3 != null) {
                                map = f0;
                                if (map.containsKey(str3)) {
                                    iIntValue = ((Integer) map.get(r1.a)).intValue();
                                } else {
                                    iIntValue = -1;
                                }
                            } else {
                                iIntValue = -1;
                            }
                            if (r1.r == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            s54Var.p = r1.m;
                            s54Var.q = r1.n;
                            s54Var.t = f;
                            s54Var.s = i6;
                            s54Var.u = r1.v;
                            s54Var.v = r1.w;
                            s54Var.w = ke0Var;
                        } else if (!"application/x-subrip".equals(str6)) {
                            throw new z11("Unexpected MIME type.", null, true, 1);
                        }
                        str4 = r1.a;
                        if (str4 != null) {
                            s54Var.b = r1.a;
                        }
                        s54Var.a = Integer.toString(i22);
                        s54Var.k = str6;
                        s54Var.l = i2;
                        s54Var.c = r1.W;
                        s54Var.d = i21113;
                        s54Var.m = list2;
                        s54Var.h = str2;
                        s54Var.n = r1.l;
                        th4 th4Var119 = new th4(s54Var);
                        m63 m63VarE119 = ((a84) ct5Var).e(new an3(r1.c, false));
                        r1.X = m63VarE119;
                        m63VarE119.a(th4Var119);
                        this.c.put(r1.c, r1);
                        break;
                    case 29:
                        str6 = "audio/eac3";
                        i2 = -1;
                        list = listSingletonList;
                        str2 = null;
                        list5 = list;
                        iA = -1;
                        list2 = list5;
                        bArr = r1.N;
                        if (bArr != null) {
                            str2 = vg1VarA.a;
                            str6 = "video/dolby-vision";
                        }
                        boolean z1110 = r1.V;
                        if (r1.U) {
                            i3 = 2;
                        } else {
                            i3 = 0;
                        }
                        int i21114 = (z1110 ? 1 : 0) | i3;
                        s54Var = new s54();
                        if ("audio".equals(el2.c(str6))) {
                            s54Var.x = r1.O;
                            s54Var.y = r1.Q;
                            s54Var.z = iA;
                        } else if ("video".equals(el2.c(str6))) {
                            if (r1.q == 0) {
                                i8 = r1.o;
                                i4 = -1;
                                if (i8 == -1) {
                                    i8 = r1.m;
                                }
                                r1.o = i8;
                                i9 = r1.p;
                                if (i9 == -1) {
                                    i9 = r1.n;
                                }
                                r1.p = i9;
                            } else {
                                i4 = -1;
                            }
                            i5 = r1.o;
                            if (i5 != i4) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (r1.x) {
                                if (r1.D != -1.0f) {
                                    bArr2 = null;
                                } else {
                                    bArr2 = null;
                                }
                                ke0Var = new ke0(r1.y, r1.A, r1.z, bArr2);
                            } else {
                                ke0Var = null;
                            }
                            str3 = r1.a;
                            if (str3 != null) {
                                map = f0;
                                if (map.containsKey(str3)) {
                                    iIntValue = ((Integer) map.get(r1.a)).intValue();
                                } else {
                                    iIntValue = -1;
                                }
                            } else {
                                iIntValue = -1;
                            }
                            if (r1.r == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            s54Var.p = r1.m;
                            s54Var.q = r1.n;
                            s54Var.t = f;
                            s54Var.s = i6;
                            s54Var.u = r1.v;
                            s54Var.v = r1.w;
                            s54Var.w = ke0Var;
                        } else if (!"application/x-subrip".equals(str6)) {
                            throw new z11("Unexpected MIME type.", null, true, 1);
                        }
                        str4 = r1.a;
                        if (str4 != null) {
                            s54Var.b = r1.a;
                        }
                        s54Var.a = Integer.toString(i22);
                        s54Var.k = str6;
                        s54Var.l = i2;
                        s54Var.c = r1.W;
                        s54Var.d = i21114;
                        s54Var.m = list2;
                        s54Var.h = str2;
                        s54Var.n = r1.l;
                        th4 th4Var1110 = new th4(s54Var);
                        m63 m63VarE1110 = ((a84) ct5Var).e(new an3(r1.c, false));
                        r1.X = m63VarE1110;
                        m63VarE1110.a(th4Var1110);
                        this.c.put(r1.c, r1);
                        break;
                    case 30:
                        str6 = "audio/flac";
                        listSingletonList = Collections.singletonList(r1.a(str5));
                        i2 = -1;
                        list = listSingletonList;
                        str2 = null;
                        list5 = list;
                        iA = -1;
                        list2 = list5;
                        bArr = r1.N;
                        if (bArr != null) {
                            str2 = vg1VarA.a;
                            str6 = "video/dolby-vision";
                        }
                        boolean z1111 = r1.V;
                        if (r1.U) {
                            i3 = 2;
                        } else {
                            i3 = 0;
                        }
                        int i21115 = (z1111 ? 1 : 0) | i3;
                        s54Var = new s54();
                        if ("audio".equals(el2.c(str6))) {
                            s54Var.x = r1.O;
                            s54Var.y = r1.Q;
                            s54Var.z = iA;
                        } else if ("video".equals(el2.c(str6))) {
                            if (r1.q == 0) {
                                i8 = r1.o;
                                i4 = -1;
                                if (i8 == -1) {
                                    i8 = r1.m;
                                }
                                r1.o = i8;
                                i9 = r1.p;
                                if (i9 == -1) {
                                    i9 = r1.n;
                                }
                                r1.p = i9;
                            } else {
                                i4 = -1;
                            }
                            i5 = r1.o;
                            if (i5 != i4) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (r1.x) {
                                if (r1.D != -1.0f) {
                                    bArr2 = null;
                                } else {
                                    bArr2 = null;
                                }
                                ke0Var = new ke0(r1.y, r1.A, r1.z, bArr2);
                            } else {
                                ke0Var = null;
                            }
                            str3 = r1.a;
                            if (str3 != null) {
                                map = f0;
                                if (map.containsKey(str3)) {
                                    iIntValue = ((Integer) map.get(r1.a)).intValue();
                                } else {
                                    iIntValue = -1;
                                }
                            } else {
                                iIntValue = -1;
                            }
                            if (r1.r == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            s54Var.p = r1.m;
                            s54Var.q = r1.n;
                            s54Var.t = f;
                            s54Var.s = i6;
                            s54Var.u = r1.v;
                            s54Var.v = r1.w;
                            s54Var.w = ke0Var;
                        } else if (!"application/x-subrip".equals(str6)) {
                            throw new z11("Unexpected MIME type.", null, true, 1);
                        }
                        str4 = r1.a;
                        if (str4 != null) {
                            s54Var.b = r1.a;
                        }
                        s54Var.a = Integer.toString(i22);
                        s54Var.k = str6;
                        s54Var.l = i2;
                        s54Var.c = r1.W;
                        s54Var.d = i21115;
                        s54Var.m = list2;
                        s54Var.h = str2;
                        s54Var.n = r1.l;
                        th4 th4Var1111 = new th4(s54Var);
                        m63 m63VarE1111 = ((a84) ct5Var).e(new an3(r1.c, false));
                        r1.X = m63VarE1111;
                        m63VarE1111.a(th4Var1111);
                        this.c.put(r1.c, r1);
                        break;
                    case 31:
                        ArrayList arrayList3 = new ArrayList(3);
                        arrayList3.add(r1.a(r1.b));
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                        arrayList3.add(byteBufferAllocate.order(byteOrder).putLong(r1.R).array());
                        arrayList3.add(ByteBuffer.allocate(8).order(byteOrder).putLong(r1.S).array());
                        str6 = "audio/opus";
                        i2 = 5760;
                        list = arrayList3;
                        str2 = null;
                        list5 = list;
                        iA = -1;
                        list2 = list5;
                        bArr = r1.N;
                        if (bArr != null) {
                            str2 = vg1VarA.a;
                            str6 = "video/dolby-vision";
                        }
                        boolean z1112 = r1.V;
                        if (r1.U) {
                            i3 = 2;
                        } else {
                            i3 = 0;
                        }
                        int i21116 = (z1112 ? 1 : 0) | i3;
                        s54Var = new s54();
                        if ("audio".equals(el2.c(str6))) {
                            s54Var.x = r1.O;
                            s54Var.y = r1.Q;
                            s54Var.z = iA;
                        } else if ("video".equals(el2.c(str6))) {
                            if (r1.q == 0) {
                                i8 = r1.o;
                                i4 = -1;
                                if (i8 == -1) {
                                    i8 = r1.m;
                                }
                                r1.o = i8;
                                i9 = r1.p;
                                if (i9 == -1) {
                                    i9 = r1.n;
                                }
                                r1.p = i9;
                            } else {
                                i4 = -1;
                            }
                            i5 = r1.o;
                            if (i5 != i4) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (r1.x) {
                                if (r1.D != -1.0f) {
                                    bArr2 = null;
                                } else {
                                    bArr2 = null;
                                }
                                ke0Var = new ke0(r1.y, r1.A, r1.z, bArr2);
                            } else {
                                ke0Var = null;
                            }
                            str3 = r1.a;
                            if (str3 != null) {
                                map = f0;
                                if (map.containsKey(str3)) {
                                    iIntValue = ((Integer) map.get(r1.a)).intValue();
                                } else {
                                    iIntValue = -1;
                                }
                            } else {
                                iIntValue = -1;
                            }
                            if (r1.r == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            s54Var.p = r1.m;
                            s54Var.q = r1.n;
                            s54Var.t = f;
                            s54Var.s = i6;
                            s54Var.u = r1.v;
                            s54Var.v = r1.w;
                            s54Var.w = ke0Var;
                        } else if (!"application/x-subrip".equals(str6)) {
                            throw new z11("Unexpected MIME type.", null, true, 1);
                        }
                        str4 = r1.a;
                        if (str4 != null) {
                            s54Var.b = r1.a;
                        }
                        s54Var.a = Integer.toString(i22);
                        s54Var.k = str6;
                        s54Var.l = i2;
                        s54Var.c = r1.W;
                        s54Var.d = i21116;
                        s54Var.m = list2;
                        s54Var.h = str2;
                        s54Var.n = r1.l;
                        th4 th4Var1112 = new th4(s54Var);
                        m63 m63VarE1112 = ((a84) ct5Var).e(new an3(r1.c, false));
                        r1.X = m63VarE1112;
                        m63VarE1112.a(th4Var1112);
                        this.c.put(r1.c, r1);
                        break;
                    default:
                        throw new z11("Unrecognized codec identifier.", null, true, 1);
                }
                break;
        }
        this.u = null;
    }
}
