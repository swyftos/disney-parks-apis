package y7;

import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import com.google.common.collect.j0;
import e7.f0;
import e7.m0;
import e7.n0;
import e7.o0;
import e7.r0;
import e7.u0;
import e7.v0;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import z5.e0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class q implements e7.q {

    @Deprecated
    public static final e7.v G = new e7.v() { // from class: y7.m
        @Override // e7.v
        public final e7.q[] e() {
            return q.i();
        }
    };
    private long A;
    private e7.s B;
    private b[] C;
    private long[][] D;
    private int E;
    private n7.c F;
    private final b8.s.a a;
    private final int b;
    private final boolean c;
    private final e0 d;
    private final e0 e;
    private final e0 f;
    private final e0 g;
    private final ArrayDeque<a6.d.b> h;
    private final t i;
    private final List<x5.u.a> j;
    private j0<r0> k;
    private int l;
    private int m;
    private long n;
    private int o;
    private e0 p;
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

        public n0.a b(long j, int i) {
            long j2;
            long jX;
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
                int iV = q.v(zVar, j5);
                if (iV == -1) {
                    return new n0.a(o0.c);
                }
                long j10 = zVar.f[iV];
                j2 = zVar.c[iV];
                if (j10 >= j5 || iV >= zVar.b - 1 || (iB = zVar.b(j5)) == -1 || iB == iV) {
                    j4 = -1;
                    j3 = -9223372036854775807L;
                } else {
                    j3 = zVar.f[iB];
                    j4 = zVar.c[iB];
                }
                jX = j4;
                j5 = j10;
            } else {
                j2 = Long.MAX_VALUE;
                jX = -1;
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
                        long jX2 = q.x(zVar2, j5, j2);
                        if (j3 != -9223372036854775807L) {
                            jX = q.x(zVar2, j3, jX);
                        }
                        j2 = jX2;
                    }
                    i3++;
                }
            }
            o0 o0Var = new o0(j5, j2);
            return j3 == -9223372036854775807L ? new n0.a(o0Var) : new n0.a(o0Var, new o0(j3, jX));
        }

        @Override // e7.n0
        public n0.a c(long j) {
            return b(j, -1);
        }

        @Override // e7.n0
        public boolean d() {
            return true;
        }

        @Override // e7.n0
        public long i() {
            return this.a;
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
        this(b8.s.a.a, 16);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private void A(long j) throws x5.w {
        while (!this.h.isEmpty() && this.h.peek().b == j) {
            a6.d.b bVarPop = this.h.pop();
            if (((a6.d) bVarPop).a == 1836019574) {
                D(bVarPop);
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
            r();
        }
    }

    private void B() {
        if (this.E != 2 || (this.b & 2) == 0) {
            return;
        }
        u0 u0VarD = this.B.d(0, 4);
        n7.c cVar = this.F;
        u0VarD.g(new androidx.media3.common.a.b().r0(cVar == null ? null : new x5.u(new x5.u.a[]{cVar})).P());
        this.B.p();
        this.B.k(new n0.b(-9223372036854775807L));
    }

    private static int C(e0 e0Var) {
        e0Var.f0(8);
        int iN = n(e0Var.z());
        if (iN != 0) {
            return iN;
        }
        e0Var.g0(4);
        while (e0Var.a() > 0) {
            int iN2 = n(e0Var.z());
            if (iN2 != 0) {
                return iN2;
            }
        }
        return 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private void D(a6.d.b bVar) throws x5.w {
        List<Integer> list;
        x5.u uVar;
        x5.u uVarI;
        int i;
        x5.u uVar2;
        x5.u uVar3;
        ArrayList arrayList;
        a6.d.b bVarD = bVar.d(1835365473);
        List<Integer> arrayList2 = new ArrayList<>();
        if (bVarD != null) {
            x5.u uVarU = y7.b.u(bVarD);
            if (this.y) {
                com.google.common.base.p.s(uVarU);
                y(uVarU);
                arrayList2 = t(uVarU);
            } else if (L(uVarU)) {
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
        a6.d.c cVarE = bVar.e(1969517665);
        if (cVarE != null) {
            uVarI = y7.b.I(cVarE);
            f0Var.e(uVarI);
        } else {
            uVarI = null;
        }
        x5.u uVar4 = new x5.u(new x5.u.a[]{y7.b.w(((a6.d.c) com.google.common.base.p.s(bVar.e(1836476516))).b)});
        x5.u uVar5 = uVarI;
        List<z> listH = y7.b.H(bVar, f0Var, -9223372036854775807L, null, (this.b & 1) != 0, z, new com.google.common.base.h() { // from class: y7.l
            public final Object apply(Object obj) {
                return q.g((w) obj);
            }
        }, this.c);
        if (this.y) {
            com.google.common.base.p.z(list.size() == listH.size(), String.format(Locale.US, "The number of auxiliary track types from metadata (%d) is not same as the number of auxiliary tracks (%d)", Integer.valueOf(list.size()), Integer.valueOf(listH.size())));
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
                b bVar2 = new b(wVar, zVar, this.B.d(i3, wVar.b));
                uVar2 = uVar5;
                x5.u uVar6 = uVar;
                long j2 = wVar.e;
                if (j2 == -9223372036854775807L) {
                    j2 = zVar.i;
                }
                bVar2.c.e(j2);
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
                long jS = s(zVar, j2);
                x5.u uVar7 = jS != -9223372036854775807L ? new x5.u(new x5.u.a[]{new n7.e(jS)}) : null;
                j.k(wVar.b, f0Var, bVarB);
                uVar3 = uVar6;
                j.l(wVar.b, uVar3, bVarB, wVar.g.l, this.j.isEmpty() ? null : new x5.u(this.j), uVar2, uVar4, uVar7);
                strB = str;
                bVarB.W(strB);
                if (Objects.equals(wVar.g.o, "audio/mpeg")) {
                    bVar2.f = bVarB.P();
                } else {
                    bVar2.c.g(bVarB.P());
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
        this.D = !this.c ? o(bVarArr) : null;
        this.B.p();
        this.B.k(new a(j, this.C, size));
    }

    private void E(long j) {
        if (this.m == 1836086884) {
            int i = this.o;
            this.F = new n7.c(0L, j, -9223372036854775807L, j + ((long) i), this.n - ((long) i));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private boolean F(e7.r rVar) throws x5.w, IOException {
        a6.d.b bVarPeek;
        if (this.o == 0) {
            if (!rVar.d(this.g.f(), 0, 8, true)) {
                B();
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
                throw x5.w.e("Atom size less than header length (unsupported).");
            }
            this.n = i;
        }
        if (J(this.m)) {
            long position = rVar.getPosition();
            long j3 = this.n;
            int i2 = this.o;
            long j4 = (position + j3) - ((long) i2);
            if (j3 != i2 && this.m == 1835365473) {
                z(rVar);
            }
            this.h.push(new a6.d.b(this.m, j4));
            if (this.n == this.o) {
                A(j4);
            } else {
                r();
            }
        } else if (K(this.m)) {
            com.google.common.base.p.y(this.o == 8);
            com.google.common.base.p.y(this.n <= 2147483647L);
            e0 e0Var = new e0((int) this.n);
            System.arraycopy(this.g.f(), 0, e0Var.f(), 0, 8);
            this.p = e0Var;
            this.l = 1;
        } else {
            E(rVar.getPosition() - ((long) this.o));
            this.p = null;
            this.l = 1;
        }
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    /* JADX WARN: Code duplicated, block: B:22:0x006f  */
    private boolean G(e7.r rVar, m0 m0Var) throws x5.w, IOException {
        boolean z;
        long j = this.n - ((long) this.o);
        long position = rVar.getPosition() + j;
        e0 e0Var = this.p;
        if (e0Var == null) {
            if (!this.v && this.m == 1835295092) {
                this.E = 1;
            }
            if (j < 262144) {
                rVar.o((int) j);
            } else {
                m0Var.a = rVar.getPosition() + j;
                z = true;
            }
            A(position);
            if (this.w) {
                this.y = true;
                m0Var.a = this.x;
                this.w = false;
                z = true;
            }
            return (z || this.l == 2) ? false : true;
        }
        rVar.readFully(e0Var.f(), this.o, (int) j);
        if (this.m == 1718909296) {
            this.v = true;
            this.E = C(e0Var);
        } else if (!this.h.isEmpty()) {
            this.h.peek().c(new a6.d.c(this.m, e0Var));
        }
        z = false;
        A(position);
        if (this.w) {
            this.y = true;
            m0Var.a = this.x;
            this.w = false;
            z = true;
        }
        if (z) {
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v40 */
    private int H(e7.r rVar, m0 m0Var) throws x5.w, IOException {
        u0.a aVar;
        ?? r2;
        boolean z;
        int iP;
        long position = rVar.getPosition();
        if (this.q == -1) {
            int iW = w(position);
            this.q = iW;
            if (iW == -1) {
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
        rVar.o((int) j2);
        if (!p(bVar.a.g)) {
            this.u = true;
        }
        w wVar = bVar.a;
        if (wVar.k == 0) {
            if ("audio/ac4".equals(wVar.g.o)) {
                if (this.s == 0) {
                    e7.c.b(i2, this.f);
                    u0Var.a(this.f, 7);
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
                rVar.f(this.f.f(), 0, 4);
                rVar.i();
                e7.j0.a aVar2 = new e7.j0.a();
                u0 u0Var2 = bVar.c;
                if (aVar2.a(this.f.z()) && !Objects.equals(aVarP.o, aVar2.b)) {
                    aVarP = aVarP.b().y0((String) com.google.common.base.p.s(aVar2.b)).P();
                }
                u0Var2.g(aVarP);
                aVar = null;
                bVar.f = null;
            }
            while (true) {
                int i3 = this.s;
                if (i3 >= i2) {
                    break;
                }
                int iD = u0Var.d(rVar, i2 - i3, false);
                this.r += iD;
                this.s += iD;
                this.t -= iD;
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
                    if (this.u || a6.g.p(wVar2.g) + i10 > bVar.b.d[i] - this.r) {
                        iP = 0;
                    } else {
                        iP = a6.g.p(bVar.a.g);
                        i10 = bVar.a.k + iP;
                    }
                    rVar.readFully(bArrF, i4, i10);
                    this.r += i10;
                    this.e.f0(0);
                    int iZ = this.e.z();
                    if (iZ < 0) {
                        throw x5.w.a("Invalid NAL length", (Throwable) null);
                    }
                    this.t = iZ - iP;
                    this.d.f0(0);
                    u0Var.a(this.d, 4);
                    this.s += 4;
                    if (iP > 0) {
                        u0Var.a(this.e, iP);
                        this.s += iP;
                        if (a6.g.l(bArrF, 4, iP, bVar.a.g)) {
                            this.u = true;
                        }
                    }
                } else {
                    int iD2 = u0Var.d(rVar, i5, false);
                    this.r += iD2;
                    this.s += iD2;
                    this.t -= iD2;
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
            u0Var.b(j3, i11, i2, 0, null);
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private int I(e7.r rVar, m0 m0Var) throws x5.w, IOException {
        int iC = this.i.c(rVar, m0Var, this.j);
        if (iC == 1 && m0Var.a == 0) {
            r();
        }
        return iC;
    }

    private static boolean J(int i) {
        return i == 1836019574 || i == 1953653099 || i == 1835297121 || i == 1835626086 || i == 1937007212 || i == 1701082227 || i == 1835365473 || i == 1635284069;
    }

    private static boolean K(int i) {
        return i == 1835296868 || i == 1836476516 || i == 1751411826 || i == 1937011556 || i == 1937011827 || i == 1937011571 || i == 1668576371 || i == 1701606260 || i == 1937011555 || i == 1937011578 || i == 1937013298 || i == 1937007471 || i == 1668232756 || i == 1953196132 || i == 1718909296 || i == 1969517665 || i == 1801812339 || i == 1768715124;
    }

    private boolean L(x5.u uVar) {
        a6.b bVarH;
        if (uVar == null || (this.b & 64) == 0 || (bVarH = uVar.h(a6.b.class, new com.google.common.base.q() { // from class: y7.o
            public final boolean apply(Object obj) {
                return ((a6.b) obj).a.equals("auxiliary.tracks.offset");
            }
        })) == null) {
            return false;
        }
        long jX = new e0(bVarH.b).X();
        if (jX <= 0) {
            return false;
        }
        this.x = jX;
        return true;
    }

    private void M(b bVar, long j) {
        z zVar = bVar.b;
        int iA = zVar.a(j);
        if (iA == -1) {
            iA = zVar.b(j);
        }
        bVar.e = iA;
    }

    public static /* synthetic */ w g(w wVar) {
        return wVar;
    }

    public static /* synthetic */ e7.q[] i() {
        return new e7.q[]{new q(b8.s.a.a, 16)};
    }

    private static int n(int i) {
        if (i != 1751476579) {
            return i != 1903435808 ? 0 : 1;
        }
        return 2;
    }

    private static long[][] o(b[] bVarArr) {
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

    private boolean p(androidx.media3.common.a aVar) {
        if (Objects.equals(aVar.o, "video/avc")) {
            return (this.b & 32) != 0;
        }
        return Objects.equals(aVar.o, "video/hevc") && (this.b & BmTrackAnimation.TRACK_MOVE_FORWARD) != 0;
    }

    public static int q(int i) {
        int i2 = (i & 1) != 0 ? 32 : 0;
        return (i & 2) != 0 ? i2 | BmTrackAnimation.TRACK_MOVE_FORWARD : i2;
    }

    private void r() {
        this.l = 0;
        this.o = 0;
    }

    private static long s(z zVar, long j) {
        int i;
        if (!x5.v.t(zVar.a.g.o)) {
            return -9223372036854775807L;
        }
        int iMin = Math.min(zVar.j ? zVar.b : zVar.h.length, 20);
        com.google.common.base.p.y(j != -9223372036854775807L);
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

    private List<Integer> t(x5.u uVar) {
        List listD = ((a6.b) com.google.common.base.p.s(uVar.h(a6.b.class, new com.google.common.base.q() { // from class: y7.p
            public final boolean apply(Object obj) {
                return ((a6.b) obj).a.equals("auxiliary.tracks.map");
            }
        }))).d();
        ArrayList arrayList = new ArrayList(listD.size());
        for (int i = 0; i < listD.size(); i++) {
            int iIntValue = ((Integer) listD.get(i)).intValue();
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
    public static int v(z zVar, long j) {
        int iA = zVar.a(j);
        return iA == -1 ? zVar.b(j) : iA;
    }

    private int w(long j) {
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
                long j10 = ((long[][]) com.google.common.base.p.s(this.D))[i3][i4];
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
    public static long x(z zVar, long j, long j2) {
        int iV = v(zVar, j);
        return iV == -1 ? j2 : Math.min(zVar.c[iV], j2);
    }

    private void y(x5.u uVar) {
        a6.b bVarH = uVar.h(a6.b.class, new com.google.common.base.q() { // from class: y7.n
            public final boolean apply(Object obj) {
                return ((a6.b) obj).a.equals("auxiliary.tracks.interleaved");
            }
        });
        if (bVarH == null || bVarH.b[0] != 0) {
            return;
        }
        this.A = this.x + 16;
    }

    private void z(e7.r rVar) throws IOException {
        this.f.b0(8);
        rVar.f(this.f.f(), 0, 8);
        y7.b.g(this.f);
        rVar.o(this.f.g());
        rVar.i();
    }

    @Override // e7.q
    public void a(long j, long j2) {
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
                r();
                return;
            } else {
                this.i.g();
                this.j.clear();
                return;
            }
        }
        for (b bVar : this.C) {
            M(bVar, j2);
            v0 v0Var = bVar.d;
            if (v0Var != null) {
                v0Var.b();
            }
        }
    }

    @Override // e7.q
    public void b(e7.s sVar) {
        if ((this.b & 16) == 0) {
            sVar = new b8.t(sVar, this.a);
        }
        this.B = sVar;
    }

    @Override // e7.q
    public int c(e7.r rVar, m0 m0Var) throws IOException {
        if (this.c && this.z) {
            return -1;
        }
        while (true) {
            int i = this.l;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        return H(rVar, m0Var);
                    }
                    if (i == 3) {
                        return I(rVar, m0Var);
                    }
                    throw new IllegalStateException();
                }
                if (G(rVar, m0Var)) {
                    return 1;
                }
            } else if (!F(rVar)) {
                return -1;
            }
        }
    }

    @Override // e7.q
    public boolean f(e7.r rVar) throws IOException {
        r0 r0VarD = v.d(rVar, (this.b & 2) != 0);
        this.k = r0VarD != null ? j0.x(r0VarD) : j0.w();
        return r0VarD == null;
    }

    @Override // e7.q
    public void release() {
    }

    @Override // e7.q
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public j0<r0> e() {
        return this.k;
    }

    public q(b8.s.a aVar, int i) {
        this.a = aVar;
        this.b = i;
        this.c = (i & 256) != 0;
        this.k = j0.w();
        this.l = (i & 4) != 0 ? 3 : 0;
        this.i = new t();
        this.j = new ArrayList();
        this.g = new e0(16);
        this.h = new ArrayDeque<>();
        this.d = new e0(a6.g.a);
        this.e = new e0(6);
        this.f = new e0();
        this.q = -1;
        this.B = e7.s.r0;
        this.C = new b[0];
    }
}
