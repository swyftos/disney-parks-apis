package p119y1;

import K0.m;
import K0.r;
import N0.B;
import N0.C0574a;
import N0.G;
import N0.v;
import O0.d;
import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.common.ParserException;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import p023e1.C1148c;
import p023e1.C1151f;
import p023e1.C1152g;
import p023e1.I;
import p023e1.InterfaceC1161p;
import p023e1.InterfaceC1162q;
import p023e1.J;
import p023e1.N;
import p023e1.O;
import p023e1.u;
import p076p1.c;
import u5.g;
import v5.t;

/* JADX INFO: compiled from: FragmentedMp4Extractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class h implements InterfaceC1161p {

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    @Deprecated
    public static final u f21529K = new u() { // from class: y1.f
        @Override // p023e1.u
        public final InterfaceC1161p[] e() {
            return h.d();
        }
    };

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private static final byte[] f21530L = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final r f21531M = new r.b().o0("application/x-emsg").K();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f21532A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private b f21533B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f21534C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f21535D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f21536E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f21537F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private p023e1.r f21538G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private O[] f21539H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private O[] f21540I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f21541J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B1.r.a f21542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f21543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s f21544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<r> f21545d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final SparseArray<b> f21546e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final v f21547f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final v f21548g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final v f21549h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final byte[] f21550i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final v f21551j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final B f21552k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final c f21553l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final v f21554m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final ArrayDeque<p119y1.a.C0232a> f21555n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ArrayDeque<a> f21556o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final O f21557p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private t<N> f21558q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f21559r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f21560s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f21561t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f21562u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private v f21563v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f21564w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f21565x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f21566y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f21567z;

    /* JADX INFO: compiled from: FragmentedMp4Extractor.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f21568a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f21569b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f21570c;

        public a(long j5, boolean z4, int i5) {
            this.f21568a = j5;
            this.f21569b = z4;
            this.f21570c = i5;
        }
    }

    /* JADX INFO: compiled from: FragmentedMp4Extractor.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final O f21571a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public v f21574d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public d f21575e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f21576f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f21577g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f21578h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f21579i;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f21582l;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final u f21572b = new u();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final v f21573c = new v();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final v f21580j = new v(1);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final v f21581k = new v();

        public b(O o5, v vVar, d dVar) {
            this.f21571a = o5;
            this.f21574d = vVar;
            this.f21575e = dVar;
            j(vVar, dVar);
        }

        public int c() {
            int i5;
            if (this.f21582l) {
                i5 = this.f21572b.f21659k[this.f21576f] ? 1 : 0;
            } else {
                i5 = this.f21574d.f21673g[this.f21576f];
            }
            return g() != null ? 1073741824 | i5 : i5;
        }

        public long d() {
            return !this.f21582l ? this.f21574d.f21669c[this.f21576f] : this.f21572b.f21655g[this.f21578h];
        }

        public long e() {
            return !this.f21582l ? this.f21574d.f21672f[this.f21576f] : this.f21572b.c(this.f21576f);
        }

        public int f() {
            return !this.f21582l ? this.f21574d.f21670d[this.f21576f] : this.f21572b.f21657i[this.f21576f];
        }

        public t g() {
            if (!this.f21582l) {
                return null;
            }
            int i5 = ((d) G.h(this.f21572b.f21649a)).f21518a;
            t tVarA = this.f21572b.f21662n;
            if (tVarA == null) {
                tVarA = this.f21574d.f21667a.a(i5);
            }
            if (tVarA == null || !tVarA.f21644a) {
                return null;
            }
            return tVarA;
        }

        public boolean h() {
            this.f21576f++;
            if (!this.f21582l) {
                return false;
            }
            int i5 = this.f21577g + 1;
            this.f21577g = i5;
            int[] iArr = this.f21572b.f21656h;
            int i6 = this.f21578h;
            if (i5 != iArr[i6]) {
                return true;
            }
            this.f21578h = i6 + 1;
            this.f21577g = 0;
            return false;
        }

        public int i(int i5, int i6) {
            v vVar;
            t tVarG = g();
            if (tVarG == null) {
                return 0;
            }
            int length = tVarG.f21647d;
            if (length != 0) {
                vVar = this.f21572b.f21663o;
            } else {
                byte[] bArr = (byte[]) G.h(tVarG.f21648e);
                this.f21581k.S(bArr, bArr.length);
                v vVar2 = this.f21581k;
                length = bArr.length;
                vVar = vVar2;
            }
            boolean zG = this.f21572b.g(this.f21576f);
            boolean z4 = zG || i6 != 0;
            this.f21580j.e()[0] = (byte) ((z4 ? 128 : 0) | length);
            this.f21580j.U(0);
            this.f21571a.c(this.f21580j, 1, 1);
            this.f21571a.c(vVar, length, 1);
            if (!z4) {
                return length + 1;
            }
            if (!zG) {
                this.f21573c.Q(8);
                byte[] bArrE = this.f21573c.e();
                bArrE[0] = 0;
                bArrE[1] = 1;
                bArrE[2] = (byte) ((i6 >> 8) & 255);
                bArrE[3] = (byte) (i6 & 255);
                bArrE[4] = (byte) ((i5 >> 24) & 255);
                bArrE[5] = (byte) ((i5 >> 16) & 255);
                bArrE[6] = (byte) ((i5 >> 8) & 255);
                bArrE[7] = (byte) (i5 & 255);
                this.f21571a.c(this.f21573c, 8, 1);
                return length + 9;
            }
            v vVar3 = this.f21572b.f21663o;
            int iN = vVar3.N();
            vVar3.V(-2);
            int i7 = (iN * 6) + 2;
            if (i6 != 0) {
                this.f21573c.Q(i7);
                byte[] bArrE2 = this.f21573c.e();
                vVar3.l(bArrE2, 0, i7);
                int i8 = (((bArrE2[2] & 255) << 8) | (bArrE2[3] & 255)) + i6;
                bArrE2[2] = (byte) ((i8 >> 8) & 255);
                bArrE2[3] = (byte) (i8 & 255);
                vVar3 = this.f21573c;
            }
            this.f21571a.c(vVar3, i7, 1);
            return length + 1 + i7;
        }

        public void j(v vVar, d dVar) {
            this.f21574d = vVar;
            this.f21575e = dVar;
            this.f21571a.a(vVar.f21667a.f21638f);
            k();
        }

        public void k() {
            this.f21572b.f();
            this.f21576f = 0;
            this.f21578h = 0;
            this.f21577g = 0;
            this.f21579i = 0;
            this.f21582l = false;
        }

        public void l(long j5) {
            int i5 = this.f21576f;
            while (true) {
                u uVar = this.f21572b;
                if (i5 >= uVar.f21654f || uVar.c(i5) > j5) {
                    return;
                }
                if (this.f21572b.f21659k[i5]) {
                    this.f21579i = i5;
                }
                i5++;
            }
        }

        public void m() {
            t tVarG = g();
            if (tVarG == null) {
                return;
            }
            v vVar = this.f21572b.f21663o;
            int i5 = tVarG.f21647d;
            if (i5 != 0) {
                vVar.V(i5);
            }
            if (this.f21572b.g(this.f21576f)) {
                vVar.V(vVar.N() * 6);
            }
        }

        public void n(m mVar) {
            t tVarA = this.f21574d.f21667a.a(((d) G.h(this.f21572b.f21649a)).f21518a);
            this.f21571a.a(this.f21574d.f21667a.f21638f.a().U(mVar.b(tVarA != null ? tVarA.f21645b : null)).K());
        }
    }

    public h(B1.r.a aVar, int i5) {
        this(aVar, i5, null, null, t.z(), null);
    }

    private static void A(t tVar, v vVar, u uVar) throws ParserException {
        int i5;
        int i6 = tVar.f21647d;
        vVar.U(8);
        if ((p119y1.a.b(vVar.q()) & 1) == 1) {
            vVar.V(8);
        }
        int iH = vVar.H();
        int iL = vVar.L();
        if (iL > uVar.f21654f) {
            throw ParserException.a("Saiz sample count " + iL + " is greater than fragment sample count" + uVar.f21654f, null);
        }
        if (iH == 0) {
            boolean[] zArr = uVar.f21661m;
            i5 = 0;
            for (int i7 = 0; i7 < iL; i7++) {
                int iH2 = vVar.H();
                i5 += iH2;
                zArr[i7] = iH2 > i6;
            }
        } else {
            i5 = iH * iL;
            Arrays.fill(uVar.f21661m, 0, iL, iH > i6);
        }
        Arrays.fill(uVar.f21661m, iL, uVar.f21654f, false);
        if (i5 > 0) {
            uVar.d(i5);
        }
    }

    private static void B(p119y1.a.C0232a c0232a, String str, u uVar) throws ParserException {
        byte[] bArr = null;
        v vVar = null;
        v vVar2 = null;
        for (int i5 = 0; i5 < c0232a.f21483c.size(); i5++) {
            y1.a.b bVar = c0232a.f21483c.get(i5);
            v vVar3 = bVar.f21485b;
            int i6 = bVar.f21481a;
            if (i6 == 1935828848) {
                vVar3.U(12);
                if (vVar3.q() == 1936025959) {
                    vVar = vVar3;
                }
            } else if (i6 == 1936158820) {
                vVar3.U(12);
                if (vVar3.q() == 1936025959) {
                    vVar2 = vVar3;
                }
            }
        }
        if (vVar == null || vVar2 == null) {
            return;
        }
        vVar.U(8);
        int iC = p119y1.a.c(vVar.q());
        vVar.V(4);
        if (iC == 1) {
            vVar.V(4);
        }
        if (vVar.q() != 1) {
            throw ParserException.c("Entry count in sbgp != 1 (unsupported).");
        }
        vVar2.U(8);
        int iC2 = p119y1.a.c(vVar2.q());
        vVar2.V(4);
        if (iC2 == 1) {
            if (vVar2.J() == 0) {
                throw ParserException.c("Variable length description in sgpd found (unsupported)");
            }
        } else if (iC2 >= 2) {
            vVar2.V(4);
        }
        if (vVar2.J() != 1) {
            throw ParserException.c("Entry count in sgpd != 1 (unsupported).");
        }
        vVar2.V(1);
        int iH = vVar2.H();
        int i7 = (iH & 240) >> 4;
        int i8 = iH & 15;
        boolean z4 = vVar2.H() == 1;
        if (z4) {
            int iH2 = vVar2.H();
            byte[] bArr2 = new byte[16];
            vVar2.l(bArr2, 0, 16);
            if (iH2 == 0) {
                int iH3 = vVar2.H();
                bArr = new byte[iH3];
                vVar2.l(bArr, 0, iH3);
            }
            uVar.f21660l = true;
            uVar.f21662n = new t(z4, str, iH2, bArr2, i7, i8, bArr);
        }
    }

    private static void C(v vVar, int i5, u uVar) throws ParserException {
        vVar.U(i5 + 8);
        int iB = p119y1.a.b(vVar.q());
        if ((iB & 1) != 0) {
            throw ParserException.c("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z4 = (iB & 2) != 0;
        int iL = vVar.L();
        if (iL == 0) {
            Arrays.fill(uVar.f21661m, 0, uVar.f21654f, false);
            return;
        }
        if (iL == uVar.f21654f) {
            Arrays.fill(uVar.f21661m, 0, iL, z4);
            uVar.d(vVar.a());
            uVar.a(vVar);
        } else {
            throw ParserException.a("Senc sample count " + iL + " is different from fragment sample count" + uVar.f21654f, null);
        }
    }

    private static void D(v vVar, u uVar) throws ParserException {
        C(vVar, 0, uVar);
    }

    private static Pair<Long, C1152g> E(v vVar, long j5) throws ParserException {
        long jM;
        long jM2;
        vVar.U(8);
        int iC = p119y1.a.c(vVar.q());
        vVar.V(4);
        long J4 = vVar.J();
        if (iC == 0) {
            jM = vVar.J();
            jM2 = vVar.J();
        } else {
            jM = vVar.M();
            jM2 = vVar.M();
        }
        long j6 = j5 + jM2;
        long jU0 = G.U0(jM, 1000000L, J4);
        vVar.V(2);
        int iN = vVar.N();
        int[] iArr = new int[iN];
        long[] jArr = new long[iN];
        long[] jArr2 = new long[iN];
        long[] jArr3 = new long[iN];
        long j7 = j6;
        long jU1 = jU0;
        int i5 = 0;
        while (i5 < iN) {
            int iQ = vVar.q();
            if ((Integer.MIN_VALUE & iQ) != 0) {
                throw ParserException.a("Unhandled indirect reference", null);
            }
            long J5 = vVar.J();
            iArr[i5] = iQ & Integer.MAX_VALUE;
            jArr[i5] = j7;
            jArr3[i5] = jU1;
            jM += J5;
            long[] jArr4 = jArr3;
            jU1 = G.U0(jM, 1000000L, J4);
            jArr2[i5] = jU1 - jArr4[i5];
            vVar.V(4);
            j7 += (long) iArr[i5];
            i5++;
            jArr3 = jArr4;
        }
        return Pair.create(Long.valueOf(jU0), new C1152g(iArr, jArr, jArr2, jArr3));
    }

    private static long F(v vVar) {
        vVar.U(8);
        return p119y1.a.c(vVar.q()) == 1 ? vVar.M() : vVar.J();
    }

    private static b G(v vVar, SparseArray<b> sparseArray, boolean z4) {
        vVar.U(8);
        int iB = p119y1.a.b(vVar.q());
        b bVarValueAt = z4 ? sparseArray.valueAt(0) : sparseArray.get(vVar.q());
        if (bVarValueAt == null) {
            return null;
        }
        if ((iB & 1) != 0) {
            long jM = vVar.M();
            u uVar = bVarValueAt.f21572b;
            uVar.f21651c = jM;
            uVar.f21652d = jM;
        }
        d dVar = bVarValueAt.f21575e;
        bVarValueAt.f21572b.f21649a = new d((iB & 2) != 0 ? vVar.q() - 1 : dVar.f21518a, (iB & 8) != 0 ? vVar.q() : dVar.f21519b, (iB & 16) != 0 ? vVar.q() : dVar.f21520c, (iB & 32) != 0 ? vVar.q() : dVar.f21521d);
        return bVarValueAt;
    }

    private static void H(p119y1.a.C0232a c0232a, SparseArray<b> sparseArray, boolean z4, int i5, byte[] bArr) throws ParserException {
        b bVarG = G(((y1.a.b) C0574a.e(c0232a.g(1952868452))).f21485b, sparseArray, z4);
        if (bVarG == null) {
            return;
        }
        u uVar = bVarG.f21572b;
        long j5 = uVar.f21665q;
        boolean z5 = uVar.f21666r;
        bVarG.k();
        bVarG.f21582l = true;
        y1.a.b bVarG2 = c0232a.g(1952867444);
        if (bVarG2 == null || (i5 & 2) != 0) {
            uVar.f21665q = j5;
            uVar.f21666r = z5;
        } else {
            uVar.f21665q = F(bVarG2.f21485b);
            uVar.f21666r = true;
        }
        K(c0232a, bVarG, i5);
        t tVarA = bVarG.f21574d.f21667a.a(((d) C0574a.e(uVar.f21649a)).f21518a);
        y1.a.b bVarG3 = c0232a.g(1935763834);
        if (bVarG3 != null) {
            A((t) C0574a.e(tVarA), bVarG3.f21485b, uVar);
        }
        y1.a.b bVarG4 = c0232a.g(1935763823);
        if (bVarG4 != null) {
            z(bVarG4.f21485b, uVar);
        }
        y1.a.b bVarG5 = c0232a.g(1936027235);
        if (bVarG5 != null) {
            D(bVarG5.f21485b, uVar);
        }
        B(c0232a, tVarA != null ? tVarA.f21645b : null, uVar);
        int size = c0232a.f21483c.size();
        for (int i6 = 0; i6 < size; i6++) {
            y1.a.b bVar = c0232a.f21483c.get(i6);
            if (bVar.f21481a == 1970628964) {
                L(bVar.f21485b, uVar, bArr);
            }
        }
    }

    private static Pair<Integer, d> I(v vVar) {
        vVar.U(12);
        return Pair.create(Integer.valueOf(vVar.q()), new d(vVar.q() - 1, vVar.q(), vVar.q(), vVar.q()));
    }

    private static int J(b bVar, int i5, int i6, v vVar, int i7) throws ParserException {
        int iQ;
        vVar.U(8);
        int iB = p119y1.a.b(vVar.q());
        s sVar = bVar.f21574d.f21667a;
        u uVar = bVar.f21572b;
        d dVar = (d) G.h(uVar.f21649a);
        uVar.f21656h[i5] = vVar.L();
        long[] jArr = uVar.f21655g;
        long j5 = uVar.f21651c;
        jArr[i5] = j5;
        if ((iB & 1) != 0) {
            jArr[i5] = j5 + ((long) vVar.q());
        }
        boolean z4 = (iB & 4) != 0;
        int iQ2 = dVar.f21521d;
        if (z4) {
            iQ2 = vVar.q();
        }
        boolean z5 = (iB & 256) != 0;
        boolean z6 = (iB & 512) != 0;
        boolean z7 = (iB & 1024) != 0;
        boolean z8 = (iB & 2048) != 0;
        long j6 = p(sVar) ? ((long[]) G.h(sVar.f21641i))[0] : 0L;
        int[] iArr = uVar.f21657i;
        long[] jArr2 = uVar.f21658j;
        boolean[] zArr = uVar.f21659k;
        boolean z9 = z8;
        boolean z10 = sVar.f21634b == 2 && (i6 & 1) != 0;
        int i8 = i7 + uVar.f21656h[i5];
        boolean z11 = z4;
        long j7 = sVar.f21635c;
        long j8 = uVar.f21665q;
        int i9 = i7;
        while (i9 < i8) {
            int iG = g(z5 ? vVar.q() : dVar.f21519b);
            int iG2 = g(z6 ? vVar.q() : dVar.f21520c);
            if (z7) {
                iQ = vVar.q();
            } else {
                iQ = (i9 == 0 && z11) ? iQ2 : dVar.f21521d;
            }
            int i10 = i9;
            long jU0 = G.U0((((long) (z9 ? vVar.q() : 0)) + j8) - j6, 1000000L, j7);
            jArr2[i10] = jU0;
            if (!uVar.f21666r) {
                jArr2[i10] = jU0 + bVar.f21574d.f21674h;
            }
            iArr[i10] = iG2;
            zArr[i10] = ((iQ >> 16) & 1) == 0 && (!z10 || i10 == 0);
            j8 += (long) iG;
            i9 = i10 + 1;
            i8 = i8;
            z10 = z10;
        }
        int i11 = i8;
        uVar.f21665q = j8;
        return i11;
    }

    private static void K(p119y1.a.C0232a c0232a, b bVar, int i5) throws ParserException {
        List<y1.a.b> list = c0232a.f21483c;
        int size = list.size();
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < size; i8++) {
            y1.a.b bVar2 = list.get(i8);
            if (bVar2.f21481a == 1953658222) {
                v vVar = bVar2.f21485b;
                vVar.U(12);
                int iL = vVar.L();
                if (iL > 0) {
                    i7 += iL;
                    i6++;
                }
            }
        }
        bVar.f21578h = 0;
        bVar.f21577g = 0;
        bVar.f21576f = 0;
        bVar.f21572b.e(i6, i7);
        int i9 = 0;
        int iJ = 0;
        for (int i10 = 0; i10 < size; i10++) {
            y1.a.b bVar3 = list.get(i10);
            if (bVar3.f21481a == 1953658222) {
                iJ = J(bVar, i9, i5, bVar3.f21485b, iJ);
                i9++;
            }
        }
    }

    private static void L(v vVar, u uVar, byte[] bArr) throws ParserException {
        vVar.U(8);
        vVar.l(bArr, 0, 16);
        if (Arrays.equals(bArr, f21530L)) {
            C(vVar, 16, uVar);
        }
    }

    private void M(long j5) throws ParserException {
        while (!this.f21555n.isEmpty() && this.f21555n.peek().f21482b == j5) {
            r(this.f21555n.pop());
        }
        i();
    }

    private boolean N(InterfaceC1162q interfaceC1162q) throws IOException {
        if (this.f21562u == 0) {
            if (!interfaceC1162q.i(this.f21554m.e(), 0, 8, true)) {
                return false;
            }
            this.f21562u = 8;
            this.f21554m.U(0);
            this.f21561t = this.f21554m.J();
            this.f21560s = this.f21554m.q();
        }
        long j5 = this.f21561t;
        if (j5 == 1) {
            interfaceC1162q.readFully(this.f21554m.e(), 8, 8);
            this.f21562u += 8;
            this.f21561t = this.f21554m.M();
        } else if (j5 == 0) {
            long jB = interfaceC1162q.b();
            if (jB == -1 && !this.f21555n.isEmpty()) {
                jB = this.f21555n.peek().f21482b;
            }
            if (jB != -1) {
                this.f21561t = (jB - interfaceC1162q.getPosition()) + ((long) this.f21562u);
            }
        }
        if (this.f21561t < this.f21562u) {
            throw ParserException.c("Atom size less than header length (unsupported).");
        }
        long position = interfaceC1162q.getPosition() - ((long) this.f21562u);
        int i5 = this.f21560s;
        if ((i5 == 1836019558 || i5 == 1835295092) && !this.f21541J) {
            this.f21538G.q(new J.b(this.f21567z, position));
            this.f21541J = true;
        }
        if (this.f21560s == 1836019558) {
            int size = this.f21546e.size();
            for (int i6 = 0; i6 < size; i6++) {
                u uVar = this.f21546e.valueAt(i6).f21572b;
                uVar.f21650b = position;
                uVar.f21652d = position;
                uVar.f21651c = position;
            }
        }
        int i7 = this.f21560s;
        if (i7 == 1835295092) {
            this.f21533B = null;
            this.f21564w = position + this.f21561t;
            this.f21559r = 2;
            return true;
        }
        if (R(i7)) {
            long position2 = (interfaceC1162q.getPosition() + this.f21561t) - 8;
            this.f21555n.push(new p119y1.a.C0232a(this.f21560s, position2));
            if (this.f21561t == this.f21562u) {
                M(position2);
            } else {
                i();
            }
        } else if (S(this.f21560s)) {
            if (this.f21562u != 8) {
                throw ParserException.c("Leaf atom defines extended atom size (unsupported).");
            }
            if (this.f21561t > 2147483647L) {
                throw ParserException.c("Leaf atom with length > 2147483647 (unsupported).");
            }
            v vVar = new v((int) this.f21561t);
            System.arraycopy(this.f21554m.e(), 0, vVar.e(), 0, 8);
            this.f21563v = vVar;
            this.f21559r = 1;
        } else {
            if (this.f21561t > 2147483647L) {
                throw ParserException.c("Skipping atom with length > 2147483647 (unsupported).");
            }
            this.f21563v = null;
            this.f21559r = 1;
        }
        return true;
    }

    private void O(InterfaceC1162q interfaceC1162q) throws IOException {
        int i5 = ((int) this.f21561t) - this.f21562u;
        v vVar = this.f21563v;
        if (vVar != null) {
            interfaceC1162q.readFully(vVar.e(), 8, i5);
            t(new y1.a.b(this.f21560s, vVar), interfaceC1162q.getPosition());
        } else {
            interfaceC1162q.m(i5);
        }
        M(interfaceC1162q.getPosition());
    }

    private void P(InterfaceC1162q interfaceC1162q) throws IOException {
        int size = this.f21546e.size();
        long j5 = Long.MAX_VALUE;
        b bVarValueAt = null;
        for (int i5 = 0; i5 < size; i5++) {
            u uVar = this.f21546e.valueAt(i5).f21572b;
            if (uVar.f21664p) {
                long j6 = uVar.f21652d;
                if (j6 < j5) {
                    bVarValueAt = this.f21546e.valueAt(i5);
                    j5 = j6;
                }
            }
        }
        if (bVarValueAt == null) {
            this.f21559r = 3;
            return;
        }
        int position = (int) (j5 - interfaceC1162q.getPosition());
        if (position < 0) {
            throw ParserException.a("Offset to encryption data was negative.", null);
        }
        interfaceC1162q.m(position);
        bVarValueAt.f21572b.b(interfaceC1162q);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private boolean Q(InterfaceC1162q interfaceC1162q) throws IOException {
        boolean z4;
        int iF;
        b bVarM = this.f21533B;
        Throwable th = null;
        if (bVarM == null) {
            bVarM = m(this.f21546e);
            if (bVarM == null) {
                int position = (int) (this.f21564w - interfaceC1162q.getPosition());
                if (position < 0) {
                    throw ParserException.a("Offset to end of mdat was negative.", null);
                }
                interfaceC1162q.m(position);
                i();
                return false;
            }
            int iD = (int) (bVarM.d() - interfaceC1162q.getPosition());
            if (iD < 0) {
                N0.m.h("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                iD = 0;
            }
            interfaceC1162q.m(iD);
            this.f21533B = bVarM;
        }
        int i5 = 4;
        int i6 = 1;
        if (this.f21559r == 3) {
            int iF2 = bVarM.f();
            this.f21534C = iF2;
            if (bVarM.f21576f < bVarM.f21579i) {
                interfaceC1162q.m(iF2);
                bVarM.m();
                if (!bVarM.h()) {
                    this.f21533B = null;
                }
                this.f21559r = 3;
                return true;
            }
            if (bVarM.f21574d.f21667a.f21639g == 1) {
                this.f21534C = iF2 - 8;
                interfaceC1162q.m(8);
            }
            if ("audio/ac4".equals(bVarM.f21574d.f21667a.f21638f.f1908n)) {
                this.f21535D = bVarM.i(this.f21534C, 7);
                C1148c.a(this.f21534C, this.f21551j);
                bVarM.f21571a.e(this.f21551j, 7);
                this.f21535D += 7;
            } else {
                this.f21535D = bVarM.i(this.f21534C, 0);
            }
            this.f21534C += this.f21535D;
            this.f21559r = 4;
            this.f21536E = 0;
        }
        s sVar = bVarM.f21574d.f21667a;
        O o5 = bVarM.f21571a;
        long jE = bVarM.e();
        B b5 = this.f21552k;
        if (b5 != null) {
            jE = b5.a(jE);
        }
        if (sVar.f21642j == 0) {
            z4 = 1;
            while (true) {
                int i7 = this.f21535D;
                int i8 = this.f21534C;
                if (i7 >= i8) {
                    break;
                }
                this.f21535D += o5.f(interfaceC1162q, i8 - i7, false);
            }
        } else {
            byte[] bArrE = this.f21548g.e();
            bArrE[0] = 0;
            bArrE[1] = 0;
            bArrE[2] = 0;
            int i9 = sVar.f21642j;
            int i10 = i9 + 1;
            int i11 = 4 - i9;
            while (this.f21535D < this.f21534C) {
                int i12 = this.f21536E;
                if (i12 == 0) {
                    interfaceC1162q.readFully(bArrE, i11, i10);
                    this.f21548g.U(0);
                    int iQ = this.f21548g.q();
                    if (iQ < i6) {
                        throw ParserException.a("Invalid NAL length", th);
                    }
                    this.f21536E = iQ - 1;
                    this.f21547f.U(0);
                    o5.e(this.f21547f, i5);
                    o5.e(this.f21548g, i6);
                    this.f21537F = (this.f21540I.length <= 0 || !d.g(sVar.f21638f.f1908n, bArrE[i5])) ? 0 : i6;
                    this.f21535D += 5;
                    this.f21534C += i11;
                } else {
                    if (this.f21537F) {
                        this.f21549h.Q(i12);
                        interfaceC1162q.readFully(this.f21549h.e(), 0, this.f21536E);
                        o5.e(this.f21549h, this.f21536E);
                        iF = this.f21536E;
                        int iR = d.r(this.f21549h.e(), this.f21549h.g());
                        this.f21549h.U("video/hevc".equals(sVar.f21638f.f1908n) ? 1 : 0);
                        this.f21549h.T(iR);
                        C1151f.a(jE, this.f21549h, this.f21540I);
                    } else {
                        iF = o5.f(interfaceC1162q, i12, false);
                    }
                    this.f21535D += iF;
                    this.f21536E -= iF;
                    i6 = i6;
                    th = null;
                    i5 = 4;
                }
            }
            z4 = i6;
        }
        int iC = bVarM.c();
        t tVarG = bVarM.g();
        o5.b(jE, iC, this.f21534C, 0, tVarG != null ? tVarG.f21646c : null);
        w(jE);
        if (!bVarM.h()) {
            this.f21533B = null;
        }
        this.f21559r = 3;
        return z4;
    }

    private static boolean R(int i5) {
        return i5 == 1836019574 || i5 == 1953653099 || i5 == 1835297121 || i5 == 1835626086 || i5 == 1937007212 || i5 == 1836019558 || i5 == 1953653094 || i5 == 1836475768 || i5 == 1701082227;
    }

    private static boolean S(int i5) {
        return i5 == 1751411826 || i5 == 1835296868 || i5 == 1836476516 || i5 == 1936286840 || i5 == 1937011556 || i5 == 1937011827 || i5 == 1668576371 || i5 == 1937011555 || i5 == 1937011578 || i5 == 1937013298 || i5 == 1937007471 || i5 == 1668232756 || i5 == 1937011571 || i5 == 1952867444 || i5 == 1952868452 || i5 == 1953196132 || i5 == 1953654136 || i5 == 1953658222 || i5 == 1886614376 || i5 == 1935763834 || i5 == 1935763823 || i5 == 1936027235 || i5 == 1970628964 || i5 == 1935828848 || i5 == 1936158820 || i5 == 1701606260 || i5 == 1835362404 || i5 == 1701671783;
    }

    public static /* synthetic */ InterfaceC1161p[] d() {
        return new InterfaceC1161p[]{new h(B1.r.a.f187a, 32)};
    }

    private static int g(int i5) throws ParserException {
        if (i5 >= 0) {
            return i5;
        }
        throw ParserException.a("Unexpected negative value: " + i5, null);
    }

    private void i() {
        this.f21559r = 0;
        this.f21562u = 0;
    }

    private d j(SparseArray<d> sparseArray, int i5) {
        return sparseArray.size() == 1 ? sparseArray.valueAt(0) : (d) C0574a.e(sparseArray.get(i5));
    }

    private static m l(List<y1.a.b> list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i5 = 0; i5 < size; i5++) {
            y1.a.b bVar = list.get(i5);
            if (bVar.f21481a == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArrE = bVar.f21485b.e();
                UUID uuidF = o.f(bArrE);
                if (uuidF == null) {
                    N0.m.h("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new m.b(uuidF, "video/mp4", bArrE));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new m(arrayList);
    }

    private static b m(SparseArray<b> sparseArray) {
        int size = sparseArray.size();
        b bVar = null;
        long j5 = Long.MAX_VALUE;
        for (int i5 = 0; i5 < size; i5++) {
            b bVarValueAt = sparseArray.valueAt(i5);
            if ((bVarValueAt.f21582l || bVarValueAt.f21576f != bVarValueAt.f21574d.f21668b) && (!bVarValueAt.f21582l || bVarValueAt.f21578h != bVarValueAt.f21572b.f21653e)) {
                long jD = bVarValueAt.d();
                if (jD < j5) {
                    bVar = bVarValueAt;
                    j5 = jD;
                }
            }
        }
        return bVar;
    }

    private void o() {
        int i5;
        O[] oArr = new O[2];
        this.f21539H = oArr;
        O o5 = this.f21557p;
        int i6 = 0;
        if (o5 != null) {
            oArr[0] = o5;
            i5 = 1;
        } else {
            i5 = 0;
        }
        int i7 = 100;
        if ((this.f21543b & 4) != 0) {
            oArr[i5] = this.f21538G.s(100, 5);
            i7 = 101;
            i5++;
        }
        O[] oArr2 = (O[]) G.P0(this.f21539H, i5);
        this.f21539H = oArr2;
        for (O o6 : oArr2) {
            o6.a(f21531M);
        }
        this.f21540I = new O[this.f21545d.size()];
        while (i6 < this.f21540I.length) {
            O oS = this.f21538G.s(i7, 3);
            oS.a(this.f21545d.get(i6));
            this.f21540I[i6] = oS;
            i6++;
            i7++;
        }
    }

    private static boolean p(s sVar) {
        long[] jArr;
        long[] jArr2 = sVar.f21640h;
        if (jArr2 != null && jArr2.length == 1 && (jArr = sVar.f21641i) != null) {
            long j5 = jArr2[0];
            if (j5 == 0 || G.U0(j5 + jArr[0], 1000000L, sVar.f21636d) >= sVar.f21637e) {
                return true;
            }
        }
        return false;
    }

    private void r(p119y1.a.C0232a c0232a) throws ParserException {
        int i5 = c0232a.f21481a;
        if (i5 == 1836019574) {
            v(c0232a);
        } else if (i5 == 1836019558) {
            u(c0232a);
        } else {
            if (this.f21555n.isEmpty()) {
                return;
            }
            this.f21555n.peek().d(c0232a);
        }
    }

    private void s(v vVar) {
        String str;
        String str2;
        long jU0;
        long jU1;
        long J4;
        long jA;
        if (this.f21539H.length == 0) {
            return;
        }
        vVar.U(8);
        int iC = p119y1.a.c(vVar.q());
        if (iC == 0) {
            str = (String) C0574a.e(vVar.B());
            str2 = (String) C0574a.e(vVar.B());
            long J5 = vVar.J();
            jU0 = G.U0(vVar.J(), 1000000L, J5);
            long j5 = this.f21532A;
            long j6 = j5 != -9223372036854775807L ? j5 + jU0 : -9223372036854775807L;
            jU1 = G.U0(vVar.J(), 1000L, J5);
            J4 = vVar.J();
            jA = j6;
        } else {
            if (iC != 1) {
                N0.m.h("FragmentedMp4Extractor", "Skipping unsupported emsg version: " + iC);
                return;
            }
            long J6 = vVar.J();
            jA = G.U0(vVar.M(), 1000000L, J6);
            long jU2 = G.U0(vVar.J(), 1000L, J6);
            long J7 = vVar.J();
            str = (String) C0574a.e(vVar.B());
            str2 = (String) C0574a.e(vVar.B());
            jU1 = jU2;
            J4 = J7;
            jU0 = -9223372036854775807L;
        }
        String str3 = str;
        String str4 = str2;
        byte[] bArr = new byte[vVar.a()];
        vVar.l(bArr, 0, vVar.a());
        v vVar2 = new v(this.f21553l.a(new p076p1.a(str3, str4, jU1, J4, bArr)));
        int iA = vVar2.a();
        for (O o5 : this.f21539H) {
            vVar2.U(0);
            o5.e(vVar2, iA);
        }
        if (jA == -9223372036854775807L) {
            this.f21556o.addLast(new a(jU0, true, iA));
            this.f21565x += iA;
            return;
        }
        if (!this.f21556o.isEmpty()) {
            this.f21556o.addLast(new a(jA, false, iA));
            this.f21565x += iA;
            return;
        }
        B b5 = this.f21552k;
        if (b5 != null && !b5.g()) {
            this.f21556o.addLast(new a(jA, false, iA));
            this.f21565x += iA;
            return;
        }
        B b6 = this.f21552k;
        if (b6 != null) {
            jA = b6.a(jA);
        }
        long j7 = jA;
        for (O o6 : this.f21539H) {
            o6.b(j7, 1, iA, 0, null);
        }
    }

    private void t(y1.a.b bVar, long j5) throws ParserException {
        if (!this.f21555n.isEmpty()) {
            this.f21555n.peek().e(bVar);
            return;
        }
        int i5 = bVar.f21481a;
        if (i5 != 1936286840) {
            if (i5 == 1701671783) {
                s(bVar.f21485b);
            }
        } else {
            Pair<Long, C1152g> pairE = E(bVar.f21485b, j5);
            this.f21532A = ((Long) pairE.first).longValue();
            this.f21538G.q((J) pairE.second);
            this.f21541J = true;
        }
    }

    private void u(p119y1.a.C0232a c0232a) throws ParserException {
        y(c0232a, this.f21546e, this.f21544c != null, this.f21543b, this.f21550i);
        m mVarL = l(c0232a.f21483c);
        if (mVarL != null) {
            int size = this.f21546e.size();
            for (int i5 = 0; i5 < size; i5++) {
                this.f21546e.valueAt(i5).n(mVarL);
            }
        }
        if (this.f21566y != -9223372036854775807L) {
            int size2 = this.f21546e.size();
            for (int i6 = 0; i6 < size2; i6++) {
                this.f21546e.valueAt(i6).l(this.f21566y);
            }
            this.f21566y = -9223372036854775807L;
        }
    }

    private void v(p119y1.a.C0232a c0232a) throws ParserException {
        int i5 = 0;
        C0574a.h(this.f21544c == null, "Unexpected moov box.");
        m mVarL = l(c0232a.f21483c);
        p119y1.a.C0232a c0232a2 = (p119y1.a.C0232a) C0574a.e(c0232a.f(1836475768));
        SparseArray<d> sparseArray = new SparseArray<>();
        int size = c0232a2.f21483c.size();
        long jX = -9223372036854775807L;
        for (int i6 = 0; i6 < size; i6++) {
            y1.a.b bVar = c0232a2.f21483c.get(i6);
            int i7 = bVar.f21481a;
            if (i7 == 1953654136) {
                Pair<Integer, d> pairI = I(bVar.f21485b);
                sparseArray.put(((Integer) pairI.first).intValue(), (d) pairI.second);
            } else if (i7 == 1835362404) {
                jX = x(bVar.f21485b);
            }
        }
        List<v> listB = p119y1.b.B(c0232a, new p023e1.B(), jX, mVarL, (this.f21543b & 16) != 0, false, new g() { // from class: y1.g
            public final Object apply(Object obj) {
                return this.f21528a.q((s) obj);
            }
        });
        int size2 = listB.size();
        if (this.f21546e.size() != 0) {
            C0574a.g(this.f21546e.size() == size2);
            while (i5 < size2) {
                v vVar = listB.get(i5);
                s sVar = vVar.f21667a;
                this.f21546e.get(sVar.f21633a).j(vVar, j(sparseArray, sVar.f21633a));
                i5++;
            }
            return;
        }
        while (i5 < size2) {
            v vVar2 = listB.get(i5);
            s sVar2 = vVar2.f21667a;
            this.f21546e.put(sVar2.f21633a, new b(this.f21538G.s(i5, sVar2.f21634b), vVar2, j(sparseArray, sVar2.f21633a)));
            this.f21567z = Math.max(this.f21567z, sVar2.f21637e);
            i5++;
        }
        this.f21538G.n();
    }

    private void w(long j5) {
        while (!this.f21556o.isEmpty()) {
            a aVarRemoveFirst = this.f21556o.removeFirst();
            this.f21565x -= aVarRemoveFirst.f21570c;
            long jA = aVarRemoveFirst.f21568a;
            if (aVarRemoveFirst.f21569b) {
                jA += j5;
            }
            B b5 = this.f21552k;
            if (b5 != null) {
                jA = b5.a(jA);
            }
            long j6 = jA;
            for (O o5 : this.f21539H) {
                o5.b(j6, 1, aVarRemoveFirst.f21570c, this.f21565x, null);
            }
        }
    }

    private static long x(v vVar) {
        vVar.U(8);
        return p119y1.a.c(vVar.q()) == 0 ? vVar.J() : vVar.M();
    }

    private static void y(p119y1.a.C0232a c0232a, SparseArray<b> sparseArray, boolean z4, int i5, byte[] bArr) throws ParserException {
        int size = c0232a.f21484d.size();
        for (int i6 = 0; i6 < size; i6++) {
            p119y1.a.C0232a c0232a2 = c0232a.f21484d.get(i6);
            if (c0232a2.f21481a == 1953653094) {
                H(c0232a2, sparseArray, z4, i5, bArr);
            }
        }
    }

    private static void z(v vVar, u uVar) throws ParserException {
        vVar.U(8);
        int iQ = vVar.q();
        if ((p119y1.a.b(iQ) & 1) == 1) {
            vVar.V(8);
        }
        int iL = vVar.L();
        if (iL == 1) {
            uVar.f21652d += p119y1.a.c(iQ) == 0 ? vVar.J() : vVar.M();
        } else {
            throw ParserException.a("Unexpected saio entry count: " + iL, null);
        }
    }

    @Override // p023e1.InterfaceC1161p
    public void b(long j5, long j6) {
        int size = this.f21546e.size();
        for (int i5 = 0; i5 < size; i5++) {
            this.f21546e.valueAt(i5).k();
        }
        this.f21556o.clear();
        this.f21565x = 0;
        this.f21566y = j6;
        this.f21555n.clear();
        i();
    }

    @Override // p023e1.InterfaceC1161p
    public boolean c(InterfaceC1162q interfaceC1162q) throws IOException {
        N nB = r.b(interfaceC1162q);
        this.f21558q = nB != null ? t.C(nB) : t.z();
        return nB == null;
    }

    @Override // p023e1.InterfaceC1161p
    public int e(InterfaceC1162q interfaceC1162q, I i5) throws IOException {
        while (true) {
            int i6 = this.f21559r;
            if (i6 != 0) {
                if (i6 == 1) {
                    O(interfaceC1162q);
                } else if (i6 == 2) {
                    P(interfaceC1162q);
                } else if (Q(interfaceC1162q)) {
                    return 0;
                }
            } else if (!N(interfaceC1162q)) {
                return -1;
            }
        }
    }

    @Override // p023e1.InterfaceC1161p
    public void h(p023e1.r rVar) {
        this.f21538G = (this.f21543b & 32) == 0 ? new B1.t(rVar, this.f21542a) : rVar;
        i();
        o();
        s sVar = this.f21544c;
        if (sVar != null) {
            this.f21546e.put(0, new b(rVar.s(0, sVar.f21634b), new v(this.f21544c, new long[0], new int[0], 0, new long[0], new int[0], 0L), new d(0, 0, 0, 0)));
            this.f21538G.n();
        }
    }

    @Override // p023e1.InterfaceC1161p
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public t<N> k() {
        return this.f21558q;
    }

    public h(B1.r.a aVar, int i5, B b5, s sVar, List<r> list, O o5) {
        this.f21542a = aVar;
        this.f21543b = i5;
        this.f21552k = b5;
        this.f21544c = sVar;
        this.f21545d = Collections.unmodifiableList(list);
        this.f21557p = o5;
        this.f21553l = new c();
        this.f21554m = new v(16);
        this.f21547f = new v(d.f3286a);
        this.f21548g = new v(5);
        this.f21549h = new v();
        byte[] bArr = new byte[16];
        this.f21550i = bArr;
        this.f21551j = new v(bArr);
        this.f21555n = new ArrayDeque<>();
        this.f21556o = new ArrayDeque<>();
        this.f21546e = new SparseArray<>();
        this.f21558q = t.z();
        this.f21567z = -9223372036854775807L;
        this.f21566y = -9223372036854775807L;
        this.f21532A = -9223372036854775807L;
        this.f21538G = p023e1.r.f17163a0;
        this.f21539H = new O[0];
        this.f21540I = new O[0];
    }

    @Override // p023e1.InterfaceC1161p
    public void a() {
    }

    protected s q(s sVar) {
        return sVar;
    }
}
