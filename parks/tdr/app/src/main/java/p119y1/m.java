package p119y1;

import B1.r;
import K0.x;
import N0.C0574a;
import N0.G;
import N0.v;
import O0.d;
import androidx.media3.common.ParserException;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import p023e1.B;
import p023e1.C1148c;
import p023e1.I;
import p023e1.InterfaceC1161p;
import p023e1.InterfaceC1162q;
import p023e1.J;
import p023e1.K;
import p023e1.N;
import p023e1.O;
import p023e1.P;
import p023e1.u;
import u5.g;
import v5.t;

/* JADX INFO: compiled from: Mp4Extractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class m implements InterfaceC1161p, J {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    @Deprecated
    public static final u f21586B = new u() { // from class: y1.l
        @Override // p023e1.u
        public final InterfaceC1161p[] e() {
            return m.o();
        }
    };

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private p096t1.a f21587A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r.a f21588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f21589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v f21590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final v f21591d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final v f21592e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final v f21593f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ArrayDeque<p119y1.a.C0232a> f21594g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p f21595h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List<x.b> f21596i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private t<N> f21597j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f21598k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f21599l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f21600m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f21601n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private v f21602o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f21603p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f21604q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f21605r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f21606s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f21607t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private p023e1.r f21608u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private a[] f21609v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long[][] f21610w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f21611x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f21612y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f21613z;

    /* JADX INFO: compiled from: Mp4Extractor.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final s f21614a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final v f21615b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final O f21616c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final P f21617d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f21618e;

        public a(s sVar, v vVar, O o5) {
            this.f21614a = sVar;
            this.f21615b = vVar;
            this.f21616c = o5;
            this.f21617d = "audio/true-hd".equals(sVar.f21638f.f1908n) ? new P() : null;
        }
    }

    @Deprecated
    public m() {
        this(r.a.f187a, 16);
    }

    private static int A(v vVar) {
        vVar.U(8);
        int iP = p(vVar.q());
        if (iP != 0) {
            return iP;
        }
        vVar.V(4);
        while (vVar.a() > 0) {
            int iP2 = p(vVar.q());
            if (iP2 != 0) {
                return iP2;
            }
        }
        return 0;
    }

    private void B(p119y1.a.C0232a c0232a) throws ParserException {
        x xVar;
        int i5;
        ArrayList arrayList = new ArrayList();
        boolean z4 = this.f21613z == 1;
        B b5 = new B();
        y1.a.b bVarG = c0232a.g(1969517665);
        if (bVarG != null) {
            x xVarC = b.C(bVarG);
            b5.c(xVarC);
            xVar = xVarC;
        } else {
            xVar = null;
        }
        p119y1.a.C0232a c0232aF = c0232a.f(1835365473);
        x xVarP = c0232aF != null ? b.p(c0232aF) : null;
        x xVar2 = new x(b.r(((y1.a.b) C0574a.e(c0232a.g(1836476516))).f21485b));
        int i6 = 0;
        int i7 = 0;
        long j5 = -9223372036854775807L;
        int size = -1;
        for (List<v> listB = b.B(c0232a, b5, -9223372036854775807L, null, (this.f21589b & 1) != 0, z4, new g() { // from class: y1.k
            public final Object apply(Object obj) {
                return m.n((s) obj);
            }
        }); i6 < listB.size(); listB = listB) {
            v vVar = listB.get(i6);
            if (vVar.f21668b != 0) {
                s sVar = vVar.f21667a;
                long j6 = j5;
                long j7 = sVar.f21637e;
                if (j7 == -9223372036854775807L) {
                    j7 = vVar.f21674h;
                }
                long jMax = Math.max(j6, j7);
                int i8 = i7 + 1;
                a aVar = new a(sVar, vVar, this.f21608u.s(i7, sVar.f21634b));
                int i9 = "audio/true-hd".equals(sVar.f21638f.f1908n) ? vVar.f21671e * 16 : vVar.f21671e + 30;
                K0.r.b bVarA = sVar.f21638f.a();
                bVarA.f0(i9);
                if (sVar.f21634b == 2) {
                    if ((this.f21589b & 8) != 0) {
                        bVarA.m0(sVar.f21638f.f1900f | (size == -1 ? 1 : 2));
                    }
                    if (j7 > 0 && (i5 = vVar.f21668b) > 0) {
                        bVarA.X(i5 / (j7 / 1000000.0f));
                    }
                }
                j.k(sVar.f21634b, b5, bVarA);
                j.l(sVar.f21634b, xVarP, bVarA, this.f21596i.isEmpty() ? null : new x(this.f21596i), xVar, xVar2);
                aVar.f21616c.a(bVarA.K());
                if (sVar.f21634b == 2 && size == -1) {
                    size = arrayList.size();
                }
                arrayList.add(aVar);
                i7 = i8;
                j5 = jMax;
            }
            i6++;
        }
        this.f21611x = size;
        this.f21612y = j5;
        a[] aVarArr = (a[]) arrayList.toArray(new a[0]);
        this.f21609v = aVarArr;
        this.f21610w = q(aVarArr);
        this.f21608u.n();
        this.f21608u.q(this);
    }

    private void C(long j5) {
        if (this.f21599l == 1836086884) {
            int i5 = this.f21601n;
            this.f21587A = new p096t1.a(0L, j5, -9223372036854775807L, j5 + ((long) i5), this.f21600m - ((long) i5));
        }
    }

    private boolean D(InterfaceC1162q interfaceC1162q) throws IOException {
        p119y1.a.C0232a c0232aPeek;
        if (this.f21601n == 0) {
            if (!interfaceC1162q.i(this.f21593f.e(), 0, 8, true)) {
                z();
                return false;
            }
            this.f21601n = 8;
            this.f21593f.U(0);
            this.f21600m = this.f21593f.J();
            this.f21599l = this.f21593f.q();
        }
        long j5 = this.f21600m;
        if (j5 == 1) {
            interfaceC1162q.readFully(this.f21593f.e(), 8, 8);
            this.f21601n += 8;
            this.f21600m = this.f21593f.M();
        } else if (j5 == 0) {
            long jB = interfaceC1162q.b();
            if (jB == -1 && (c0232aPeek = this.f21594g.peek()) != null) {
                jB = c0232aPeek.f21482b;
            }
            if (jB != -1) {
                this.f21600m = (jB - interfaceC1162q.getPosition()) + ((long) this.f21601n);
            }
        }
        if (this.f21600m < this.f21601n) {
            throw ParserException.c("Atom size less than header length (unsupported).");
        }
        if (H(this.f21599l)) {
            long position = interfaceC1162q.getPosition();
            long j6 = this.f21600m;
            int i5 = this.f21601n;
            long j7 = (position + j6) - ((long) i5);
            if (j6 != i5 && this.f21599l == 1835365473) {
                x(interfaceC1162q);
            }
            this.f21594g.push(new p119y1.a.C0232a(this.f21599l, j7));
            if (this.f21600m == this.f21601n) {
                y(j7);
            } else {
                r();
            }
        } else if (I(this.f21599l)) {
            C0574a.g(this.f21601n == 8);
            C0574a.g(this.f21600m <= 2147483647L);
            v vVar = new v((int) this.f21600m);
            System.arraycopy(this.f21593f.e(), 0, vVar.e(), 0, 8);
            this.f21602o = vVar;
            this.f21598k = 1;
        } else {
            C(interfaceC1162q.getPosition() - ((long) this.f21601n));
            this.f21602o = null;
            this.f21598k = 1;
        }
        return true;
    }

    private boolean E(InterfaceC1162q interfaceC1162q, I i5) throws IOException {
        boolean z4;
        long j5 = this.f21600m - ((long) this.f21601n);
        long position = interfaceC1162q.getPosition() + j5;
        v vVar = this.f21602o;
        if (vVar == null) {
            if (!this.f21607t && this.f21599l == 1835295092) {
                this.f21613z = 1;
            }
            if (j5 < 262144) {
                interfaceC1162q.m((int) j5);
            } else {
                i5.f16994a = interfaceC1162q.getPosition() + j5;
                z4 = true;
            }
            y(position);
            return (z4 || this.f21598k == 2) ? false : true;
        }
        interfaceC1162q.readFully(vVar.e(), this.f21601n, (int) j5);
        if (this.f21599l == 1718909296) {
            this.f21607t = true;
            this.f21613z = A(vVar);
        } else if (!this.f21594g.isEmpty()) {
            this.f21594g.peek().e(new y1.a.b(this.f21599l, vVar));
        }
        z4 = false;
        y(position);
        if (z4) {
        }
    }

    private int F(InterfaceC1162q interfaceC1162q, I i5) throws IOException {
        int i6;
        long position = interfaceC1162q.getPosition();
        if (this.f21603p == -1) {
            int iV = v(position);
            this.f21603p = iV;
            if (iV == -1) {
                return -1;
            }
        }
        a aVar = this.f21609v[this.f21603p];
        O o5 = aVar.f21616c;
        int i7 = aVar.f21618e;
        v vVar = aVar.f21615b;
        long j5 = vVar.f21669c[i7];
        int i8 = vVar.f21670d[i7];
        P p5 = aVar.f21617d;
        long j6 = (j5 - position) + ((long) this.f21604q);
        if (j6 < 0 || j6 >= 262144) {
            i5.f16994a = j5;
            return 1;
        }
        if (aVar.f21614a.f21639g == 1) {
            j6 += 8;
            i8 -= 8;
        }
        interfaceC1162q.m((int) j6);
        s sVar = aVar.f21614a;
        if (sVar.f21642j == 0) {
            if ("audio/ac4".equals(sVar.f21638f.f1908n)) {
                if (this.f21605r == 0) {
                    C1148c.a(i8, this.f21592e);
                    o5.e(this.f21592e, 7);
                    this.f21605r += 7;
                }
                i8 += 7;
            } else if (p5 != null) {
                p5.d(interfaceC1162q);
            }
            while (true) {
                int i9 = this.f21605r;
                if (i9 >= i8) {
                    break;
                }
                int iF = o5.f(interfaceC1162q, i8 - i9, false);
                this.f21604q += iF;
                this.f21605r += iF;
                this.f21606s -= iF;
            }
        } else {
            byte[] bArrE = this.f21591d.e();
            bArrE[0] = 0;
            bArrE[1] = 0;
            bArrE[2] = 0;
            int i10 = aVar.f21614a.f21642j;
            int i11 = 4 - i10;
            while (this.f21605r < i8) {
                int i12 = this.f21606s;
                if (i12 == 0) {
                    interfaceC1162q.readFully(bArrE, i11, i10);
                    this.f21604q += i10;
                    this.f21591d.U(0);
                    int iQ = this.f21591d.q();
                    if (iQ < 0) {
                        throw ParserException.a("Invalid NAL length", null);
                    }
                    this.f21606s = iQ;
                    this.f21590c.U(0);
                    o5.e(this.f21590c, 4);
                    this.f21605r += 4;
                    i8 += i11;
                } else {
                    int iF2 = o5.f(interfaceC1162q, i12, false);
                    this.f21604q += iF2;
                    this.f21605r += iF2;
                    this.f21606s -= iF2;
                }
            }
        }
        int i13 = i8;
        v vVar2 = aVar.f21615b;
        long j7 = vVar2.f21672f[i7];
        int i14 = vVar2.f21673g[i7];
        if (p5 != null) {
            i6 = 0;
            p5.c(o5, j7, i14, i13, 0, null);
            if (i7 + 1 == aVar.f21615b.f21668b) {
                p5.a(o5, null);
            }
        } else {
            i6 = 0;
            o5.b(j7, i14, i13, 0, null);
        }
        aVar.f21618e++;
        this.f21603p = -1;
        this.f21604q = i6;
        this.f21605r = i6;
        this.f21606s = i6;
        return i6;
    }

    private int G(InterfaceC1162q interfaceC1162q, I i5) throws IOException {
        int iC = this.f21595h.c(interfaceC1162q, i5, this.f21596i);
        if (iC == 1 && i5.f16994a == 0) {
            r();
        }
        return iC;
    }

    private static boolean H(int i5) {
        return i5 == 1836019574 || i5 == 1953653099 || i5 == 1835297121 || i5 == 1835626086 || i5 == 1937007212 || i5 == 1701082227 || i5 == 1835365473;
    }

    private static boolean I(int i5) {
        return i5 == 1835296868 || i5 == 1836476516 || i5 == 1751411826 || i5 == 1937011556 || i5 == 1937011827 || i5 == 1937011571 || i5 == 1668576371 || i5 == 1701606260 || i5 == 1937011555 || i5 == 1937011578 || i5 == 1937013298 || i5 == 1937007471 || i5 == 1668232756 || i5 == 1953196132 || i5 == 1718909296 || i5 == 1969517665 || i5 == 1801812339 || i5 == 1768715124;
    }

    private void J(a aVar, long j5) {
        v vVar = aVar.f21615b;
        int iA = vVar.a(j5);
        if (iA == -1) {
            iA = vVar.b(j5);
        }
        aVar.f21618e = iA;
    }

    public static /* synthetic */ InterfaceC1161p[] o() {
        return new InterfaceC1161p[]{new m(r.a.f187a, 16)};
    }

    private static int p(int i5) {
        if (i5 != 1751476579) {
            return i5 != 1903435808 ? 0 : 1;
        }
        return 2;
    }

    private static long[][] q(a[] aVarArr) {
        long[][] jArr = new long[aVarArr.length][];
        int[] iArr = new int[aVarArr.length];
        long[] jArr2 = new long[aVarArr.length];
        boolean[] zArr = new boolean[aVarArr.length];
        for (int i5 = 0; i5 < aVarArr.length; i5++) {
            jArr[i5] = new long[aVarArr[i5].f21615b.f21668b];
            jArr2[i5] = aVarArr[i5].f21615b.f21672f[0];
        }
        long j5 = 0;
        int i6 = 0;
        while (i6 < aVarArr.length) {
            long j6 = Long.MAX_VALUE;
            int i7 = -1;
            for (int i8 = 0; i8 < aVarArr.length; i8++) {
                if (!zArr[i8]) {
                    long j7 = jArr2[i8];
                    if (j7 <= j6) {
                        i7 = i8;
                        j6 = j7;
                    }
                }
            }
            int i9 = iArr[i7];
            long[] jArr3 = jArr[i7];
            jArr3[i9] = j5;
            v vVar = aVarArr[i7].f21615b;
            j5 += (long) vVar.f21670d[i9];
            int i10 = i9 + 1;
            iArr[i7] = i10;
            if (i10 < jArr3.length) {
                jArr2[i7] = vVar.f21672f[i10];
            } else {
                zArr[i7] = true;
                i6++;
            }
        }
        return jArr;
    }

    private void r() {
        this.f21598k = 0;
        this.f21601n = 0;
    }

    private static int u(v vVar, long j5) {
        int iA = vVar.a(j5);
        return iA == -1 ? vVar.b(j5) : iA;
    }

    private int v(long j5) {
        int i5 = -1;
        int i6 = -1;
        int i7 = 0;
        long j6 = Long.MAX_VALUE;
        boolean z4 = true;
        long j7 = Long.MAX_VALUE;
        boolean z5 = true;
        long j8 = Long.MAX_VALUE;
        while (true) {
            a[] aVarArr = this.f21609v;
            if (i7 >= aVarArr.length) {
                break;
            }
            a aVar = aVarArr[i7];
            int i8 = aVar.f21618e;
            v vVar = aVar.f21615b;
            if (i8 != vVar.f21668b) {
                long j9 = vVar.f21669c[i8];
                long j10 = ((long[][]) G.h(this.f21610w))[i7][i8];
                long j11 = j9 - j5;
                boolean z6 = j11 < 0 || j11 >= 262144;
                if ((!z6 && z5) || (z6 == z5 && j11 < j8)) {
                    j7 = j10;
                    z5 = z6;
                    i6 = i7;
                    j8 = j11;
                }
                if (j10 < j6) {
                    j6 = j10;
                    z4 = z6;
                    i5 = i7;
                }
            }
            i7++;
        }
        return (j6 == Long.MAX_VALUE || !z4 || j7 < j6 + 10485760) ? i6 : i5;
    }

    private static long w(v vVar, long j5, long j6) {
        int iU = u(vVar, j5);
        return iU == -1 ? j6 : Math.min(vVar.f21669c[iU], j6);
    }

    private void x(InterfaceC1162q interfaceC1162q) throws IOException {
        this.f21592e.Q(8);
        interfaceC1162q.o(this.f21592e.e(), 0, 8);
        b.f(this.f21592e);
        interfaceC1162q.m(this.f21592e.f());
        interfaceC1162q.g();
    }

    private void y(long j5) throws ParserException {
        while (!this.f21594g.isEmpty() && this.f21594g.peek().f21482b == j5) {
            p119y1.a.C0232a c0232aPop = this.f21594g.pop();
            if (c0232aPop.f21481a == 1836019574) {
                B(c0232aPop);
                this.f21594g.clear();
                this.f21598k = 2;
            } else if (!this.f21594g.isEmpty()) {
                this.f21594g.peek().d(c0232aPop);
            }
        }
        if (this.f21598k != 2) {
            r();
        }
    }

    private void z() {
        if (this.f21613z != 2 || (this.f21589b & 2) == 0) {
            return;
        }
        this.f21608u.s(0, 4).a(new K0.r.b().h0(this.f21587A == null ? null : new x(this.f21587A)).K());
        this.f21608u.n();
        this.f21608u.q(new J.b(-9223372036854775807L));
    }

    @Override // p023e1.InterfaceC1161p
    public void b(long j5, long j6) {
        this.f21594g.clear();
        this.f21601n = 0;
        this.f21603p = -1;
        this.f21604q = 0;
        this.f21605r = 0;
        this.f21606s = 0;
        if (j5 == 0) {
            if (this.f21598k != 3) {
                r();
                return;
            } else {
                this.f21595h.g();
                this.f21596i.clear();
                return;
            }
        }
        for (a aVar : this.f21609v) {
            J(aVar, j6);
            P p5 = aVar.f21617d;
            if (p5 != null) {
                p5.b();
            }
        }
    }

    @Override // p023e1.InterfaceC1161p
    public boolean c(InterfaceC1162q interfaceC1162q) throws IOException {
        N nD = r.d(interfaceC1162q, (this.f21589b & 2) != 0);
        this.f21597j = nD != null ? t.C(nD) : t.z();
        return nD == null;
    }

    @Override // p023e1.J
    public J.a d(long j5) {
        return s(j5, -1);
    }

    @Override // p023e1.InterfaceC1161p
    public int e(InterfaceC1162q interfaceC1162q, I i5) throws IOException {
        while (true) {
            int i6 = this.f21598k;
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 == 2) {
                        return F(interfaceC1162q, i5);
                    }
                    if (i6 == 3) {
                        return G(interfaceC1162q, i5);
                    }
                    throw new IllegalStateException();
                }
                if (E(interfaceC1162q, i5)) {
                    return 1;
                }
            } else if (!D(interfaceC1162q)) {
                return -1;
            }
        }
    }

    @Override // p023e1.InterfaceC1161p
    public void h(p023e1.r rVar) {
        if ((this.f21589b & 16) == 0) {
            rVar = new B1.t(rVar, this.f21588a);
        }
        this.f21608u = rVar;
    }

    @Override // p023e1.J
    public boolean i() {
        return true;
    }

    @Override // p023e1.J
    public long m() {
        return this.f21612y;
    }

    public J.a s(long j5, int i5) {
        long j6;
        long jW;
        long j7;
        long j8;
        int iB;
        long j9 = j5;
        a[] aVarArr = this.f21609v;
        if (aVarArr.length == 0) {
            return new J.a(K.f16999c);
        }
        int i6 = i5 != -1 ? i5 : this.f21611x;
        if (i6 != -1) {
            v vVar = aVarArr[i6].f21615b;
            int iU = u(vVar, j9);
            if (iU == -1) {
                return new J.a(K.f16999c);
            }
            long j10 = vVar.f21672f[iU];
            j6 = vVar.f21669c[iU];
            if (j10 >= j9 || iU >= vVar.f21668b - 1 || (iB = vVar.b(j9)) == -1 || iB == iU) {
                j8 = -1;
                j7 = -9223372036854775807L;
            } else {
                j7 = vVar.f21672f[iB];
                j8 = vVar.f21669c[iB];
            }
            jW = j8;
            j9 = j10;
        } else {
            j6 = Long.MAX_VALUE;
            jW = -1;
            j7 = -9223372036854775807L;
        }
        if (i5 == -1) {
            int i7 = 0;
            while (true) {
                a[] aVarArr2 = this.f21609v;
                if (i7 >= aVarArr2.length) {
                    break;
                }
                if (i7 != this.f21611x) {
                    v vVar2 = aVarArr2[i7].f21615b;
                    long jW2 = w(vVar2, j9, j6);
                    if (j7 != -9223372036854775807L) {
                        jW = w(vVar2, j7, jW);
                    }
                    j6 = jW2;
                }
                i7++;
            }
        }
        K k5 = new K(j9, j6);
        return j7 == -9223372036854775807L ? new J.a(k5) : new J.a(k5, new K(j7, jW));
    }

    @Override // p023e1.InterfaceC1161p
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public t<N> k() {
        return this.f21597j;
    }

    public m(r.a aVar, int i5) {
        this.f21588a = aVar;
        this.f21589b = i5;
        this.f21597j = t.z();
        this.f21598k = (i5 & 4) != 0 ? 3 : 0;
        this.f21595h = new p();
        this.f21596i = new ArrayList();
        this.f21593f = new v(16);
        this.f21594g = new ArrayDeque<>();
        this.f21590c = new v(d.f3286a);
        this.f21591d = new v(4);
        this.f21592e = new v();
        this.f21603p = -1;
        this.f21608u = p023e1.r.f17163a0;
        this.f21609v = new a[0];
    }

    @Override // p023e1.InterfaceC1161p
    public void a() {
    }

    public static /* synthetic */ s n(s sVar) {
        return sVar;
    }
}
