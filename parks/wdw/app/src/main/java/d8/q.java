package d8;

import androidx.security.crypto.MasterKey;
import com.google.common.collect.y0;
import h6.c0;
import j7.f0;
import j7.j0;
import j7.m0;
import j7.n0;
import j7.o0;
import j7.r0;
import j7.u0;
import j7.v0;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes13.dex */
public final class q implements j7.q {

    @Deprecated
    public static final j7.v G = new j7.v() { // from class: d8.m
        @Override // j7.v
        public final j7.q[] createExtractors() {
            return q.h();
        }
    };
    private long A;
    private j7.s B;
    private b[] C;
    private long[][] D;
    private int E;
    private s7.c F;
    private final g8.s.a a;
    private final int b;
    private final boolean c;
    private final c0 d;
    private final c0 e;
    private final c0 f;
    private final c0 g;
    private final ArrayDeque<i6.d.b> h;
    private final t i;
    private final List<e6.u.a> j;
    private y0<r0> k;
    private int l;
    private int m;
    private long n;
    private int o;
    private c0 p;
    private int q;
    private int r;
    private int s;
    private int t;
    private boolean u;
    private boolean v;
    private boolean w;
    private long x;
    private boolean y;
    private boolean z;

    private static final class a implements n0 {
        private final long a;
        private final b[] b;
        private final int c;

        public a(long j, b[] bVarArr, int i) {
            this.a = j;
            this.b = bVarArr;
            this.c = i;
        }

        public n0.a d(long j, int i) {
            long j2;
            long jW;
            long j3;
            long j4;
            int iB;
            long j5 = j;
            b[] bVarArr = this.b;
            if (bVarArr.length == 0) {
                return new n0.a(o0.c);
            }
            int i2 = i != -1 ? i : this.c;
            if (i2 != -1) {
                z zVar = bVarArr[i2].b;
                int iU = q.u(zVar, j5);
                if (iU == -1) {
                    return new n0.a(o0.c);
                }
                long j10 = zVar.f[iU];
                j2 = zVar.c[iU];
                if (j10 >= j5 || iU >= zVar.b - 1 || (iB = zVar.b(j5)) == -1 || iB == iU) {
                    j4 = -1;
                    j3 = -9223372036854775807L;
                } else {
                    j3 = zVar.f[iB];
                    j4 = zVar.c[iB];
                }
                jW = j4;
                j5 = j10;
            } else {
                j2 = Long.MAX_VALUE;
                jW = -1;
                j3 = -9223372036854775807L;
            }
            if (i == -1) {
                int i3 = 0;
                while (true) {
                    b[] bVarArr2 = this.b;
                    if (i3 >= bVarArr2.length) {
                        break;
                    }
                    if (i3 != this.c) {
                        z zVar2 = bVarArr2[i3].b;
                        long jW2 = q.w(zVar2, j5, j2);
                        if (j3 != -9223372036854775807L) {
                            jW = q.w(zVar2, j3, jW);
                        }
                        j2 = jW2;
                    }
                    i3++;
                }
            }
            o0 o0Var = new o0(j5, j2);
            return j3 == -9223372036854775807L ? new n0.a(o0Var) : new n0.a(o0Var, new o0(j3, jW));
        }

        @Override // j7.n0
        public long getDurationUs() {
            return this.a;
        }

        @Override // j7.n0
        public n0.a getSeekPoints(long j) {
            return d(j, -1);
        }

        @Override // j7.n0
        public boolean isSeekable() {
            return true;
        }
    }

    private static final class b {
        public final w a;
        public final z b;
        public final u0 c;
        public final v0 d;
        public int e;
        public androidx.media3.common.a f;

        public b(w wVar, z zVar, u0 u0Var) {
            this.a = wVar;
            this.b = zVar;
            this.c = u0Var;
            this.d = "audio/true-hd".equals(wVar.g.o) ? new v0() : null;
        }
    }

    @Deprecated
    public q() {
        this(g8.s.a.a, 16);
    }

    private void A() {
        if (this.E != 2 || (this.b & 2) == 0) {
            return;
        }
        u0 u0VarTrack = this.B.track(0, 4);
        s7.c cVar = this.F;
        u0VarTrack.d(new androidx.media3.common.a.b().r0(cVar == null ? null : new e6.u(cVar)).P());
        this.B.endTracks();
        this.B.e(new n0.b(-9223372036854775807L));
    }

    private static int B(c0 c0Var) {
        c0Var.f0(8);
        int iM = m(c0Var.z());
        if (iM != 0) {
            return iM;
        }
        c0Var.g0(4);
        while (c0Var.a() > 0) {
            int iM2 = m(c0Var.z());
            if (iM2 != 0) {
                return iM2;
            }
        }
        return 0;
    }

    private void C(i6.d.b bVar) throws e6.w {
        List<Integer> list;
        e6.u uVar;
        e6.u uVarI;
        int i;
        e6.u uVar2;
        e6.u uVar3;
        ArrayList arrayList;
        i6.d.b bVarD = bVar.d(1835365473);
        List<Integer> arrayList2 = new ArrayList<>();
        if (bVarD != null) {
            e6.u uVarU = d8.b.u(bVarD);
            if (this.y) {
                com.google.common.base.s.s(uVarU);
                x(uVarU);
                arrayList2 = s(uVarU);
            } else if (K(uVarU)) {
                this.w = true;
                return;
            }
            uVar = uVarU;
            list = arrayList2;
        } else {
            list = arrayList2;
            uVar = null;
        }
        ArrayList arrayList3 = new ArrayList();
        boolean z = this.E == 1;
        f0 f0Var = new f0();
        i6.d.c cVarE = bVar.e(1969517665);
        if (cVarE != null) {
            uVarI = d8.b.I(cVarE);
            f0Var.e(uVarI);
        } else {
            uVarI = null;
        }
        e6.u uVar4 = new e6.u(d8.b.w(((i6.d.c) com.google.common.base.s.s(bVar.e(1836476516))).b));
        e6.u uVar5 = uVarI;
        List<z> listH = d8.b.H(bVar, f0Var, -9223372036854775807L, null, (this.b & 1) != 0, z, new com.google.common.base.k() { // from class: d8.l
            public final Object apply(Object obj) {
                return q.a((w) obj);
            }
        }, this.c);
        if (this.y) {
            com.google.common.base.s.z(list.size() == listH.size(), String.format(Locale.US, "The number of auxiliary track types from metadata (%d) is not same as the number of auxiliary tracks (%d)", Integer.valueOf(list.size()), Integer.valueOf(listH.size())));
        }
        String strB = k.b(listH);
        int i2 = 0;
        int i3 = 0;
        long j = -9223372036854775807L;
        int size = -1;
        while (i2 < listH.size()) {
            z zVar = listH.get(i2);
            if (zVar.b == 0) {
                i = i3;
                uVar2 = uVar5;
                uVar3 = uVar;
                arrayList = arrayList3;
            } else {
                w wVar = zVar.a;
                ArrayList arrayList4 = arrayList3;
                i = i3 + 1;
                String str = strB;
                b bVar2 = new b(wVar, zVar, this.B.track(i3, wVar.b));
                uVar2 = uVar5;
                e6.u uVar6 = uVar;
                long j2 = wVar.e;
                if (j2 == -9223372036854775807L) {
                    j2 = zVar.i;
                }
                bVar2.c.b(j2);
                long jMax = Math.max(j, j2);
                int i4 = "audio/true-hd".equals(wVar.g.o) ? zVar.e * 16 : zVar.e + 30;
                androidx.media3.common.a.b bVarB = wVar.g.b();
                bVarB.o0(i4);
                if (wVar.b == 2) {
                    int i5 = wVar.g.f;
                    if ((this.b & 8) != 0) {
                        i5 |= size == -1 ? 1 : 2;
                    }
                    if (this.y) {
                        i5 |= 32768;
                        bVarB.R(list.get(i2).intValue());
                    }
                    bVarB.w0(i5);
                }
                long jR = r(zVar, j2);
                e6.u uVar7 = jR != -9223372036854775807L ? new e6.u(new s7.e(jR)) : null;
                j.k(wVar.b, f0Var, bVarB);
                uVar3 = uVar6;
                j.l(wVar.b, uVar3, bVarB, wVar.g.l, this.j.isEmpty() ? null : new e6.u(this.j), uVar2, uVar4, uVar7);
                strB = str;
                bVarB.W(strB);
                if (Objects.equals(wVar.g.o, "audio/mpeg")) {
                    bVar2.f = bVarB.P();
                } else {
                    bVar2.c.d(bVarB.P());
                }
                if (wVar.b == 2 && size == -1) {
                    size = arrayList4.size();
                }
                arrayList = arrayList4;
                arrayList.add(bVar2);
                j = jMax;
            }
            i2++;
            uVar = uVar3;
            arrayList3 = arrayList;
            listH = listH;
            uVar5 = uVar2;
            i3 = i;
        }
        b[] bVarArr = (b[]) arrayList3.toArray(new b[0]);
        this.C = bVarArr;
        this.D = !this.c ? n(bVarArr) : null;
        this.B.endTracks();
        this.B.e(new a(j, this.C, size));
    }

    private void D(long j) {
        if (this.m == 1836086884) {
            int i = this.o;
            this.F = new s7.c(0L, j, -9223372036854775807L, j + ((long) i), this.n - ((long) i));
        }
    }

    private boolean E(j7.r rVar) throws IOException {
        i6.d.b bVarPeek;
        if (this.o == 0) {
            if (!rVar.readFully(this.g.f(), 0, 8, true)) {
                A();
                return false;
            }
            this.o = 8;
            this.g.f0(0);
            this.n = this.g.S();
            this.m = this.g.z();
        }
        long j = this.n;
        if (j == 1) {
            rVar.readFully(this.g.f(), 8, 8);
            this.o += 8;
            this.n = this.g.X();
        } else if (j == 0) {
            long length = rVar.getLength();
            if (length == -1 && (bVarPeek = this.h.peek()) != null) {
                length = bVarPeek.b;
            }
            if (length != -1) {
                this.n = (length - rVar.getPosition()) + ((long) this.o);
            }
        }
        long j2 = this.n;
        int i = this.o;
        if (j2 < i) {
            if (this.m != 1718773093 || i != 8) {
                throw e6.w.e("Atom size less than header length (unsupported).");
            }
            this.n = i;
        }
        if (I(this.m)) {
            long position = rVar.getPosition();
            long j3 = this.n;
            int i2 = this.o;
            long j4 = (position + j3) - ((long) i2);
            if (j3 != i2 && this.m == 1835365473) {
                y(rVar);
            }
            this.h.push(new i6.d.b(this.m, j4));
            if (this.n == this.o) {
                z(j4);
            } else {
                q();
            }
        } else if (J(this.m)) {
            com.google.common.base.s.y(this.o == 8);
            com.google.common.base.s.y(this.n <= 2147483647L);
            c0 c0Var = new c0((int) this.n);
            System.arraycopy(this.g.f(), 0, c0Var.f(), 0, 8);
            this.p = c0Var;
            this.l = 1;
        } else {
            D(rVar.getPosition() - ((long) this.o));
            this.p = null;
            this.l = 1;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006f  */
    private boolean F(j7.r rVar, m0 m0Var) throws IOException {
        boolean z;
        long j = this.n - ((long) this.o);
        long position = rVar.getPosition() + j;
        c0 c0Var = this.p;
        if (c0Var == null) {
            if (!this.v && this.m == 1835295092) {
                this.E = 1;
            }
            if (j < 262144) {
                rVar.skipFully((int) j);
            } else {
                m0Var.a = rVar.getPosition() + j;
                z = true;
            }
            z(position);
            if (this.w) {
                this.y = true;
                m0Var.a = this.x;
                this.w = false;
                z = true;
            }
            return (z || this.l == 2) ? false : true;
        }
        rVar.readFully(c0Var.f(), this.o, (int) j);
        if (this.m == 1718909296) {
            this.v = true;
            this.E = B(c0Var);
        } else if (!this.h.isEmpty()) {
            this.h.peek().c(new i6.d.c(this.m, c0Var));
        }
        z = false;
        z(position);
        if (this.w) {
            this.y = true;
            m0Var.a = this.x;
            this.w = false;
            z = true;
        }
        if (z) {
        }
    }

    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v40 */
    private int G(j7.r rVar, m0 m0Var) throws IOException {
        u0.a aVar;
        ?? r2;
        boolean z;
        int iP;
        long position = rVar.getPosition();
        if (this.q == -1) {
            int iV = v(position);
            this.q = iV;
            if (iV == -1) {
                return -1;
            }
        }
        b bVar = this.C[this.q];
        u0 u0Var = bVar.c;
        int i = bVar.e;
        z zVar = bVar.b;
        long j = zVar.c[i] + this.A;
        int i2 = zVar.d[i];
        v0 v0Var = bVar.d;
        long j2 = (j - position) + ((long) this.r);
        if (j2 < 0 || j2 >= 262144) {
            m0Var.a = j;
            return 1;
        }
        if (bVar.a.h == 1) {
            j2 += 8;
            i2 -= 8;
        }
        rVar.skipFully((int) j2);
        if (!o(bVar.a.g)) {
            this.u = true;
        }
        w wVar = bVar.a;
        if (wVar.k == 0) {
            if ("audio/ac4".equals(wVar.g.o)) {
                if (this.s == 0) {
                    j7.c.b(i2, this.f);
                    u0Var.e(this.f, 7);
                    this.s += 7;
                }
                i2 += 7;
                aVar = null;
            } else if (bVar.f == null || !Objects.equals(bVar.a.g.o, "audio/mpeg")) {
                aVar = null;
                if (v0Var != null) {
                    v0Var.d(rVar);
                }
            } else {
                androidx.media3.common.a aVarP = bVar.f;
                this.f.b0(4);
                rVar.peekFully(this.f.f(), 0, 4);
                rVar.resetPeekPosition();
                j0.a aVar2 = new j0.a();
                u0 u0Var2 = bVar.c;
                if (aVar2.a(this.f.z()) && !Objects.equals(aVarP.o, aVar2.b)) {
                    aVarP = aVarP.b().y0((String) com.google.common.base.s.s(aVar2.b)).P();
                }
                u0Var2.d(aVarP);
                aVar = null;
                bVar.f = null;
            }
            while (true) {
                int i3 = this.s;
                if (i3 >= i2) {
                    break;
                }
                int iG = u0Var.g(rVar, i2 - i3, false);
                this.r += iG;
                this.s += iG;
                this.t -= iG;
            }
        } else {
            byte[] bArrF = this.e.f();
            bArrF[0] = 0;
            bArrF[1] = 0;
            bArrF[2] = 0;
            int i4 = 4 - bVar.a.k;
            i2 += i4;
            while (this.s < i2) {
                int i5 = this.t;
                if (i5 == 0) {
                    w wVar2 = bVar.a;
                    int i10 = wVar2.k;
                    if (this.u || i6.g.p(wVar2.g) + i10 > bVar.b.d[i] - this.r) {
                        iP = 0;
                    } else {
                        iP = i6.g.p(bVar.a.g);
                        i10 = bVar.a.k + iP;
                    }
                    rVar.readFully(bArrF, i4, i10);
                    this.r += i10;
                    this.e.f0(0);
                    int iZ = this.e.z();
                    if (iZ < 0) {
                        throw e6.w.a("Invalid NAL length", null);
                    }
                    this.t = iZ - iP;
                    this.d.f0(0);
                    u0Var.e(this.d, 4);
                    this.s += 4;
                    if (iP > 0) {
                        u0Var.e(this.e, iP);
                        this.s += iP;
                        if (i6.g.l(bArrF, 4, iP, bVar.a.g)) {
                            this.u = true;
                        }
                    }
                } else {
                    int iG2 = u0Var.g(rVar, i5, false);
                    this.r += iG2;
                    this.s += iG2;
                    this.t -= iG2;
                }
            }
            aVar = null;
        }
        z zVar2 = bVar.b;
        long j3 = zVar2.f[i];
        int i11 = zVar2.g[i];
        if (!this.u) {
            i11 |= 67108864;
        }
        if (v0Var != null) {
            int i12 = i11;
            u0.a aVar3 = aVar;
            z = false;
            v0Var.c(u0Var, j3, i12, i2, 0, null);
            if (i + 1 == bVar.b.b) {
                r2 = z;
                v0Var.a(u0Var, aVar3);
                r2 = z;
            }
        } else {
            r2 = 0;
            u0Var.c(j3, i11, i2, 0, null);
        }
        r2 = z;
        bVar.e++;
        this.q = -1;
        this.r = r2;
        this.s = r2;
        this.t = r2;
        this.u = r2;
        return r2;
    }

    private int H(j7.r rVar, m0 m0Var) throws IOException {
        int iC = this.i.c(rVar, m0Var, this.j);
        if (iC == 1 && m0Var.a == 0) {
            q();
        }
        return iC;
    }

    private static boolean I(int i) {
        return i == 1836019574 || i == 1953653099 || i == 1835297121 || i == 1835626086 || i == 1937007212 || i == 1701082227 || i == 1835365473 || i == 1635284069;
    }

    private static boolean J(int i) {
        return i == 1835296868 || i == 1836476516 || i == 1751411826 || i == 1937011556 || i == 1937011827 || i == 1937011571 || i == 1668576371 || i == 1701606260 || i == 1937011555 || i == 1937011578 || i == 1937013298 || i == 1937007471 || i == 1668232756 || i == 1953196132 || i == 1718909296 || i == 1969517665 || i == 1801812339 || i == 1768715124;
    }

    private boolean K(e6.u uVar) {
        i6.b bVar;
        if (uVar == null || (this.b & 64) == 0 || (bVar = (i6.b) uVar.h(i6.b.class, new com.google.common.base.t() { // from class: d8.o
            public final boolean apply(Object obj) {
                return ((i6.b) obj).a.equals("auxiliary.tracks.offset");
            }
        })) == null) {
            return false;
        }
        long jX = new c0(bVar.b).X();
        if (jX <= 0) {
            return false;
        }
        this.x = jX;
        return true;
    }

    private void L(b bVar, long j) {
        z zVar = bVar.b;
        int iA = zVar.a(j);
        if (iA == -1) {
            iA = zVar.b(j);
        }
        bVar.e = iA;
    }

    public static /* synthetic */ w a(w wVar) {
        return wVar;
    }

    public static /* synthetic */ j7.q[] h() {
        return new j7.q[]{new q(g8.s.a.a, 16)};
    }

    private static int m(int i) {
        if (i != 1751476579) {
            return i != 1903435808 ? 0 : 1;
        }
        return 2;
    }

    private static long[][] n(b[] bVarArr) {
        long[][] jArr = new long[bVarArr.length][];
        int[] iArr = new int[bVarArr.length];
        long[] jArr2 = new long[bVarArr.length];
        boolean[] zArr = new boolean[bVarArr.length];
        for (int i = 0; i < bVarArr.length; i++) {
            jArr[i] = new long[bVarArr[i].b.b];
            jArr2[i] = bVarArr[i].b.f[0];
        }
        long j = 0;
        int i2 = 0;
        while (i2 < bVarArr.length) {
            long j2 = Long.MAX_VALUE;
            int i3 = -1;
            for (int i4 = 0; i4 < bVarArr.length; i4++) {
                if (!zArr[i4]) {
                    long j3 = jArr2[i4];
                    if (j3 <= j2) {
                        i3 = i4;
                        j2 = j3;
                    }
                }
            }
            int i5 = iArr[i3];
            long[] jArr3 = jArr[i3];
            jArr3[i5] = j;
            z zVar = bVarArr[i3].b;
            j += (long) zVar.d[i5];
            int i10 = i5 + 1;
            iArr[i3] = i10;
            if (i10 < jArr3.length) {
                jArr2[i3] = zVar.f[i10];
            } else {
                zArr[i3] = true;
                i2++;
            }
        }
        return jArr;
    }

    private boolean o(androidx.media3.common.a aVar) {
        if (Objects.equals(aVar.o, "video/avc")) {
            return (this.b & 32) != 0;
        }
        return Objects.equals(aVar.o, "video/hevc") && (this.b & 128) != 0;
    }

    public static int p(int i) {
        int i2 = (i & 1) != 0 ? 32 : 0;
        return (i & 2) != 0 ? i2 | 128 : i2;
    }

    private void q() {
        this.l = 0;
        this.o = 0;
    }

    private static long r(z zVar, long j) {
        int i;
        if (!e6.v.t(zVar.a.g.o)) {
            return -9223372036854775807L;
        }
        int iMin = Math.min(zVar.j ? zVar.b : zVar.h.length, 20);
        com.google.common.base.s.y(j != -9223372036854775807L);
        long jMin = Math.min(j, 10000000L);
        int i2 = -1;
        int i3 = 0;
        for (int i4 = 0; i4 < iMin; i4++) {
            int i5 = zVar.j ? i4 : zVar.h[i4];
            long j2 = zVar.f[i5];
            if (j2 > jMin) {
                break;
            }
            if (j2 >= 0 && (i = zVar.d[i5]) > i3) {
                i2 = i5;
                i3 = i;
            }
        }
        if (i2 == -1) {
            return -9223372036854775807L;
        }
        return zVar.f[i2];
    }

    private List<Integer> s(e6.u uVar) {
        List<Integer> listB = ((i6.b) com.google.common.base.s.s((i6.b) uVar.h(i6.b.class, new com.google.common.base.t() { // from class: d8.p
            public final boolean apply(Object obj) {
                return ((i6.b) obj).a.equals("auxiliary.tracks.map");
            }
        }))).b();
        ArrayList arrayList = new ArrayList(listB.size());
        for (int i = 0; i < listB.size(); i++) {
            int iIntValue = listB.get(i).intValue();
            int i2 = 1;
            if (iIntValue != 0) {
                if (iIntValue != 1) {
                    i2 = 3;
                    if (iIntValue != 2) {
                        i2 = iIntValue != 3 ? 0 : 4;
                    }
                } else {
                    i2 = 2;
                }
            }
            arrayList.add(Integer.valueOf(i2));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int u(z zVar, long j) {
        int iA = zVar.a(j);
        return iA == -1 ? zVar.b(j) : iA;
    }

    private int v(long j) {
        int i = -1;
        int i2 = -1;
        int i3 = 0;
        long j2 = Long.MAX_VALUE;
        boolean z = true;
        long j3 = Long.MAX_VALUE;
        boolean z2 = true;
        long j4 = Long.MAX_VALUE;
        while (true) {
            b[] bVarArr = this.C;
            if (i3 >= bVarArr.length) {
                break;
            }
            b bVar = bVarArr[i3];
            int i4 = bVar.e;
            z zVar = bVar.b;
            if (i4 != zVar.b) {
                long j5 = zVar.c[i4];
                long j10 = ((long[][]) com.google.common.base.s.s(this.D))[i3][i4];
                long j11 = j5 - j;
                boolean z3 = j11 < 0 || j11 >= 262144;
                if ((!z3 && z2) || (z3 == z2 && j11 < j4)) {
                    j3 = j10;
                    z2 = z3;
                    i2 = i3;
                    j4 = j11;
                }
                if (j10 < j2) {
                    j2 = j10;
                    z = z3;
                    i = i3;
                }
            }
            i3++;
        }
        return (j2 == Long.MAX_VALUE || !z || j3 < j2 + 10485760) ? i2 : i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long w(z zVar, long j, long j2) {
        int iU = u(zVar, j);
        return iU == -1 ? j2 : Math.min(zVar.c[iU], j2);
    }

    private void x(e6.u uVar) {
        i6.b bVar = (i6.b) uVar.h(i6.b.class, new com.google.common.base.t() { // from class: d8.n
            public final boolean apply(Object obj) {
                return ((i6.b) obj).a.equals("auxiliary.tracks.interleaved");
            }
        });
        if (bVar == null || bVar.b[0] != 0) {
            return;
        }
        this.A = this.x + 16;
    }

    private void y(j7.r rVar) throws IOException {
        this.f.b0(8);
        rVar.peekFully(this.f.f(), 0, 8);
        d8.b.g(this.f);
        rVar.skipFully(this.f.g());
        rVar.resetPeekPosition();
    }

    private void z(long j) throws e6.w {
        while (!this.h.isEmpty() && this.h.peek().b == j) {
            i6.d.b bVarPop = this.h.pop();
            if (bVarPop.a == 1836019574) {
                C(bVarPop);
                this.h.clear();
                this.z = true;
                if (!this.w && !this.c) {
                    this.l = 2;
                }
            } else if (!this.h.isEmpty()) {
                this.h.peek().b(bVarPop);
            }
        }
        if (this.l != 2) {
            q();
        }
    }

    @Override // j7.q
    public void b(j7.s sVar) {
        if ((this.b & 16) == 0) {
            sVar = new g8.t(sVar, this.a);
        }
        this.B = sVar;
    }

    @Override // j7.q
    public int e(j7.r rVar, m0 m0Var) throws IOException {
        if (this.c && this.z) {
            return -1;
        }
        while (true) {
            int i = this.l;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        return G(rVar, m0Var);
                    }
                    if (i == 3) {
                        return H(rVar, m0Var);
                    }
                    throw new IllegalStateException();
                }
                if (F(rVar, m0Var)) {
                    return 1;
                }
            } else if (!E(rVar)) {
                return -1;
            }
        }
    }

    @Override // j7.q
    public boolean f(j7.r rVar) throws IOException {
        r0 r0VarD = v.d(rVar, (this.b & 2) != 0);
        this.k = r0VarD != null ? y0.y(r0VarD) : y0.x();
        return r0VarD == null;
    }

    @Override // j7.q
    public void release() {
    }

    @Override // j7.q
    public void seek(long j, long j2) {
        this.h.clear();
        this.o = 0;
        this.q = -1;
        this.r = 0;
        this.s = 0;
        this.t = 0;
        this.u = false;
        this.z = false;
        if (j == 0) {
            if (this.l != 3) {
                q();
                return;
            } else {
                this.i.g();
                this.j.clear();
                return;
            }
        }
        for (b bVar : this.C) {
            L(bVar, j2);
            v0 v0Var = bVar.d;
            if (v0Var != null) {
                v0Var.b();
            }
        }
    }

    @Override // j7.q
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public y0<r0> d() {
        return this.k;
    }

    public q(g8.s.a aVar, int i) {
        this.a = aVar;
        this.b = i;
        this.c = (i & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0;
        this.k = y0.x();
        this.l = (i & 4) != 0 ? 3 : 0;
        this.i = new t();
        this.j = new ArrayList();
        this.g = new c0(16);
        this.h = new ArrayDeque<>();
        this.d = new c0(i6.g.a);
        this.e = new c0(6);
        this.f = new c0();
        this.q = -1;
        this.B = j7.s.d0;
        this.C = new b[0];
    }
}
