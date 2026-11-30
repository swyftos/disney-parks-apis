package androidx.media3.exoplayer.dash;

import a7.h;
import a7.m;
import a7.o;
import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.exoplayer.k1;
import androidx.media3.exoplayer.trackselection.r;
import androidx.media3.exoplayer.upstream.k;
import androidx.media3.exoplayer.upstream.n;
import b8.s;
import c6.d0;
import c6.g;
import c6.u;
import com.google.common.base.p;
import f6.l0;
import g6.k2;
import j6.i;
import j6.j;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import x5.v;
import z5.q0;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class d implements androidx.media3.exoplayer.dash.a {
    private final n a;
    private final i6.b b;
    private final int[] c;
    private final int d;
    private final g e;
    private final long f;
    private final int g;
    private final f.c h;
    protected final b[] i;
    private r j;
    private j6.c k;
    private int l;
    private IOException m;
    private boolean n;
    private long o = -9223372036854775807L;

    public static final class a implements androidx.media3.exoplayer.dash.a.InterfaceC0016a {
        private final g.a a;
        private final int b;
        private final a7.g.a c;

        public a(g.a aVar) {
            this(aVar, 1);
        }

        @Override // androidx.media3.exoplayer.dash.a.InterfaceC0016a
        public androidx.media3.common.a d(androidx.media3.common.a aVar) {
            return this.c.d(aVar);
        }

        @Override // androidx.media3.exoplayer.dash.a.InterfaceC0016a
        public androidx.media3.exoplayer.dash.a e(n nVar, j6.c cVar, i6.b bVar, int i, int[] iArr, r rVar, int i2, long j, boolean z, List<androidx.media3.common.a> list, f.c cVar2, d0 d0Var, k2 k2Var, androidx.media3.exoplayer.upstream.e eVar) {
            g gVarCreateDataSource = this.a.createDataSource();
            if (d0Var != null) {
                gVarCreateDataSource.addTransferListener(d0Var);
            }
            return new d(this.c, nVar, cVar, bVar, i, iArr, rVar, i2, gVarCreateDataSource, j, this.b, z, list, cVar2, k2Var, eVar);
        }

        @Override // androidx.media3.exoplayer.dash.a.InterfaceC0016a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public a b(boolean z) {
            this.c.b(z);
            return this;
        }

        @Override // androidx.media3.exoplayer.dash.a.InterfaceC0016a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public a c(int i) {
            this.c.c(i);
            return this;
        }

        @Override // androidx.media3.exoplayer.dash.a.InterfaceC0016a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public a a(s.a aVar) {
            this.c.a(aVar);
            return this;
        }

        public a(g.a aVar, int i) {
            this(new a7.d.c(), aVar, i);
        }

        public a(a7.g.a aVar, g.a aVar2, int i) {
            this.c = aVar;
            this.a = aVar2;
            this.b = i;
        }
    }

    protected static final class b {
        final a7.g a;
        public final j b;
        public final j6.b c;
        public final i6.f d;
        private final long e;
        private final long f;

        b(long j, j jVar, j6.b bVar, a7.g gVar, long j2, i6.f fVar) {
            this.e = j;
            this.b = jVar;
            this.c = bVar;
            this.f = j2;
            this.a = gVar;
            this.d = fVar;
        }

        b b(long j, j jVar) throws z6.b {
            long jF;
            long jF2;
            i6.f fVarL = this.b.l();
            i6.f fVarL2 = jVar.l();
            if (fVarL == null) {
                return new b(j, jVar, this.c, this.a, this.f, fVarL);
            }
            if (!fVarL.b()) {
                return new b(j, jVar, this.c, this.a, this.f, fVarL2);
            }
            long jG = fVarL.g(j);
            if (jG == 0) {
                return new b(j, jVar, this.c, this.a, this.f, fVarL2);
            }
            p.s(fVarL2);
            long jH = fVarL.h();
            long jA = fVarL.a(jH);
            long j2 = jG + jH;
            long j3 = j2 - 1;
            long jA2 = fVarL.a(j3) + fVarL.c(j3, j);
            long jH2 = fVarL2.h();
            long jA3 = fVarL2.a(jH2);
            long j4 = this.f;
            if (jA2 != jA3) {
                if (jA2 < jA3) {
                    throw new z6.b();
                }
                if (jA3 < jA) {
                    jF2 = j4 - (fVarL2.f(jA, j) - jH);
                } else {
                    jF = fVarL.f(jA3, j) - jH2;
                }
                return new b(j, jVar, this.c, this.a, jF2, fVarL2);
            }
            jF = j2 - jH2;
            jF2 = j4 + jF;
            return new b(j, jVar, this.c, this.a, jF2, fVarL2);
        }

        b c(i6.f fVar) {
            return new b(this.e, this.b, this.c, this.a, this.f, fVar);
        }

        b d(j6.b bVar) {
            return new b(this.e, this.b, bVar, this.a, this.f, this.d);
        }

        public long e(long j) {
            return ((i6.f) p.s(this.d)).d(this.e, j) + this.f;
        }

        public long f() {
            return ((i6.f) p.s(this.d)).h() + this.f;
        }

        public long g(long j) {
            return (e(j) + ((i6.f) p.s(this.d)).j(this.e, j)) - 1;
        }

        public long h() {
            return ((i6.f) p.s(this.d)).g(this.e);
        }

        public long i(long j) {
            return k(j) + ((i6.f) p.s(this.d)).c(j - this.f, this.e);
        }

        public long j(long j) {
            return ((i6.f) p.s(this.d)).f(j, this.e) + this.f;
        }

        public long k(long j) {
            return ((i6.f) p.s(this.d)).a(j - this.f);
        }

        public i l(long j) {
            return ((i6.f) p.s(this.d)).i(j - this.f);
        }

        public boolean m(long j, long j2) {
            return ((i6.f) p.s(this.d)).b() || j2 == -9223372036854775807L || i(j) <= j2;
        }
    }

    protected static final class c extends a7.b {
        private final b e;
        private final long f;

        public c(b bVar, long j, long j2, long j3) {
            super(j, j2);
            this.e = bVar;
            this.f = j3;
        }

        @Override // a7.o
        public long a() {
            c();
            return this.e.i(d());
        }

        @Override // a7.o
        public long b() {
            c();
            return this.e.k(d());
        }
    }

    public d(a7.g.a aVar, n nVar, j6.c cVar, i6.b bVar, int i, int[] iArr, r rVar, int i2, g gVar, long j, int i3, boolean z, List<androidx.media3.common.a> list, f.c cVar2, k2 k2Var, androidx.media3.exoplayer.upstream.e eVar) {
        this.a = nVar;
        this.k = cVar;
        this.b = bVar;
        this.c = iArr;
        this.j = rVar;
        int i4 = i2;
        this.d = i4;
        this.e = gVar;
        this.l = i;
        this.f = j;
        this.g = i3;
        f.c cVar3 = cVar2;
        this.h = cVar3;
        long jG = cVar.g(i);
        ArrayList<j> arrayListO = o();
        this.i = new b[rVar.length()];
        int i5 = 0;
        while (i5 < this.i.length) {
            j jVar = arrayListO.get(rVar.getIndexInTrackGroup(i5));
            j6.b bVarJ = bVar.j(jVar.c);
            b[] bVarArr = this.i;
            j6.b bVar2 = bVarJ == null ? (j6.b) jVar.c.get(0) : bVarJ;
            a7.g gVarE = aVar.e(i4, jVar.b, z, list, cVar3, k2Var);
            long j2 = jG;
            int i10 = i5;
            bVarArr[i10] = new b(j2, jVar, bVar2, gVarE, 0L, jVar.l());
            i5 = i10 + 1;
            i4 = i2;
            jG = j2;
            cVar3 = cVar2;
        }
    }

    private k.a k(r rVar, List<j6.b> list) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int length = rVar.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (rVar.isTrackExcluded(i2, jElapsedRealtime)) {
                i++;
            }
        }
        int iF = i6.b.f(list);
        return new k.a(iF, iF - this.b.g(list), length, i);
    }

    private long l(long j, long j2) {
        if (!this.k.d || this.i[0].h() == 0) {
            return -9223372036854775807L;
        }
        return Math.max(0L, Math.min(n(j), this.i[0].i(this.i[0].g(j))) - j2);
    }

    private Pair<String, String> m(long j, i iVar, b bVar) {
        long j2 = j + 1;
        if (j2 >= bVar.h()) {
            return null;
        }
        i iVarL = bVar.l(j2);
        String strA = q0.a(iVar.b(bVar.c.a), iVarL.b(bVar.c.a));
        String str = iVarL.a + "-";
        if (iVarL.b != -1) {
            str = str + (iVarL.a + iVarL.b);
        }
        return new Pair<>(strA, str);
    }

    private long n(long j) {
        j6.c cVar = this.k;
        long j2 = cVar.a;
        if (j2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return j - t0.U0(j2 + cVar.d(this.l).b);
    }

    private ArrayList<j> o() {
        List<j6.a> list = this.k.d(this.l).c;
        ArrayList<j> arrayList = new ArrayList<>();
        for (int i : this.c) {
            arrayList.addAll(list.get(i).c);
        }
        return arrayList;
    }

    private long p(b bVar, a7.n nVar, long j, long j2, long j3) {
        return nVar != null ? nVar.g() : t0.p(bVar.j(j), j2, j3);
    }

    private b s(int i) {
        b bVar = this.i[i];
        j6.b bVarJ = this.b.j(bVar.b.c);
        if (bVarJ == null || bVarJ.equals(bVar.c)) {
            return bVar;
        }
        b bVarD = bVar.d(bVarJ);
        this.i[i] = bVarD;
        return bVarD;
    }

    @Override // a7.j
    public void a() throws IOException {
        IOException iOException = this.m;
        if (iOException != null) {
            throw iOException;
        }
        this.a.a();
    }

    @Override // androidx.media3.exoplayer.dash.a
    public void b(r rVar) {
        this.j = rVar;
    }

    @Override // a7.j
    public long c(long j, l0 l0Var) {
        b[] bVarArr = this.i;
        int length = bVarArr.length;
        int i = 0;
        while (i < length) {
            b bVar = bVarArr[i];
            if (bVar.d != null) {
                long jH = bVar.h();
                if (jH != 0) {
                    long j2 = bVar.j(j);
                    long jK = bVar.k(j2);
                    return l0Var.a(j, jK, (jK >= j || (jH != -1 && j2 >= (bVar.f() + jH) - 1)) ? jK : bVar.k(j2 + 1));
                }
            }
            i++;
            l0Var = l0Var;
            j = j;
        }
        return j;
    }

    @Override // a7.j
    public void e(k1 k1Var, long j, List<? extends a7.n> list, h hVar) {
        boolean z;
        o[] oVarArr;
        long j2;
        int i;
        int i2;
        d dVar;
        a7.n nVar;
        d dVar2 = this;
        if (dVar2.m != null) {
            return;
        }
        long j3 = k1Var.a;
        long j4 = j - j3;
        long jU0 = t0.U0(dVar2.k.a) + t0.U0(dVar2.k.d(dVar2.l).b) + j;
        f.c cVar = dVar2.h;
        if (cVar == null || !cVar.i(jU0)) {
            long jU1 = t0.U0(t0.j0(dVar2.f));
            long jN = dVar2.n(jU1);
            boolean z2 = true;
            a7.n nVar2 = list.isEmpty() ? null : list.get(list.size() - 1);
            int length = dVar2.j.length();
            o[] oVarArr2 = new o[length];
            int i3 = 0;
            while (i3 < length) {
                b bVar = dVar2.i[i3];
                if (bVar.d == null) {
                    oVarArr2[i3] = o.a;
                    dVar = dVar2;
                    nVar = nVar2;
                    z = z2;
                    oVarArr = oVarArr2;
                    j2 = j4;
                    i2 = length;
                    i = i3;
                } else {
                    o[] oVarArr3 = oVarArr2;
                    long jE = bVar.e(jU1);
                    z = z2;
                    oVarArr = oVarArr3;
                    a7.n nVar3 = nVar2;
                    long jG = bVar.g(jU1);
                    j2 = j4;
                    i = i3;
                    i2 = length;
                    long jP = dVar2.p(bVar, nVar3, j, jE, jG);
                    dVar = dVar2;
                    nVar = nVar3;
                    if (jP < jE) {
                        oVarArr[i] = o.a;
                    } else {
                        oVarArr[i] = new c(dVar.s(i), jP, jG, jN);
                    }
                }
                i3 = i + 1;
                dVar2 = dVar;
                length = i2;
                nVar2 = nVar;
                oVarArr2 = oVarArr;
                z2 = z;
                j4 = j2;
            }
            d dVar3 = dVar2;
            a7.n nVar4 = nVar2;
            boolean z3 = z2;
            dVar3.j.updateSelectedTrack(j3, j4, dVar3.l(jU1, j3), list, oVarArr2);
            int selectedIndex = dVar3.j.getSelectedIndex();
            dVar3.o = SystemClock.elapsedRealtime();
            b bVarS = dVar3.s(selectedIndex);
            a7.g gVar = bVarS.a;
            if (gVar != null) {
                j jVar = bVarS.b;
                i iVarN = gVar.e() == null ? jVar.n() : null;
                i iVarM = bVarS.d == null ? jVar.m() : null;
                if (iVarN != null || iVarM != null) {
                    hVar.a = dVar3.q(bVarS, dVar3.e, dVar3.j.getSelectedFormat(), dVar3.j.getSelectionReason(), dVar3.j.getSelectionData(), iVarN, iVarM, null);
                    return;
                }
            }
            long j5 = bVarS.e;
            j6.c cVar2 = dVar3.k;
            boolean z4 = (cVar2.d && dVar3.l == cVar2.e() + (-1)) ? z3 : false;
            boolean z5 = (z4 && j5 == -9223372036854775807L) ? false : z3;
            if (bVarS.h() == 0) {
                hVar.b = z5;
                return;
            }
            long jE2 = bVarS.e(jU1);
            long jG2 = bVarS.g(jU1);
            if (z4) {
                long jI = bVarS.i(jG2);
                z5 &= jI + (jI - bVarS.k(jG2)) >= j5 ? z3 : false;
            }
            boolean z10 = z5;
            long jP2 = dVar3.p(bVarS, nVar4, j, jE2, jG2);
            if (jP2 < jE2) {
                dVar3.m = new z6.b();
                return;
            }
            if (jP2 > jG2 || (dVar3.n && jP2 >= jG2)) {
                hVar.b = z10;
                return;
            }
            if (z10 && bVarS.k(jP2) >= j5) {
                hVar.b = z3;
                return;
            }
            int iMin = (int) Math.min(dVar3.g, (jG2 - jP2) + 1);
            if (j5 != -9223372036854775807L) {
                while (iMin > 1 && bVarS.k((((long) iMin) + jP2) - 1) >= j5) {
                    iMin--;
                }
            }
            hVar.a = dVar3.r(bVarS, dVar3.e, dVar3.d, dVar3.j.getSelectedFormat(), dVar3.j.getSelectionReason(), dVar3.j.getSelectionData(), jP2, iMin, list.isEmpty() ? j : -9223372036854775807L, jN, null);
        }
    }

    @Override // androidx.media3.exoplayer.dash.a
    public void f(j6.c cVar, int i) {
        try {
            this.k = cVar;
            this.l = i;
            long jG = cVar.g(i);
            ArrayList<j> arrayListO = o();
            for (int i2 = 0; i2 < this.i.length; i2++) {
                j jVar = arrayListO.get(this.j.getIndexInTrackGroup(i2));
                b[] bVarArr = this.i;
                bVarArr[i2] = bVarArr[i2].b(jG, jVar);
            }
        } catch (z6.b e) {
            this.m = e;
        }
    }

    @Override // a7.j
    public void g(a7.f fVar) {
        e7.g gVarB;
        if (fVar instanceof m) {
            int iIndexOf = this.j.indexOf(((m) fVar).d);
            b bVar = this.i[iIndexOf];
            if (bVar.d == null && (gVarB = ((a7.g) p.s(bVar.a)).b()) != null) {
                this.i[iIndexOf] = bVar.c(new i6.h(gVarB, bVar.b.d));
            }
        }
        f.c cVar = this.h;
        if (cVar != null) {
            cVar.j(fVar);
        }
    }

    @Override // a7.j
    public int h(long j, List<? extends a7.n> list) {
        return (this.m != null || this.j.length() < 2) ? list.size() : this.j.evaluateQueueSize(j, list);
    }

    @Override // a7.j
    public boolean i(long j, a7.f fVar, List<? extends a7.n> list) {
        if (this.m != null) {
            return false;
        }
        return this.j.shouldCancelChunkLoad(j, fVar, list);
    }

    @Override // a7.j
    public boolean j(a7.f fVar, boolean z, k.c cVar, k kVar) {
        k.b fallbackSelectionFor;
        if (!z) {
            return false;
        }
        f.c cVar2 = this.h;
        if (cVar2 != null && cVar2.k(fVar)) {
            return true;
        }
        if (!this.k.d && (fVar instanceof a7.n)) {
            u uVar = cVar.c;
            if ((uVar instanceof u) && uVar.d == 404) {
                b bVar = this.i[this.j.indexOf(fVar.d)];
                long jH = bVar.h();
                if (jH != -1 && jH != 0) {
                    if (((a7.n) fVar).g() > (bVar.f() + jH) - 1) {
                        this.n = true;
                        return true;
                    }
                }
            }
        }
        b bVar2 = this.i[this.j.indexOf(fVar.d)];
        j6.b bVarJ = this.b.j(bVar2.b.c);
        if (bVarJ != null && !bVar2.c.equals(bVarJ)) {
            return true;
        }
        k.a aVarK = k(this.j, bVar2.b.c);
        if ((aVarK.a(2) || aVarK.a(1)) && (fallbackSelectionFor = kVar.getFallbackSelectionFor(aVarK, cVar)) != null && aVarK.a(fallbackSelectionFor.a)) {
            int i = fallbackSelectionFor.a;
            if (i == 2) {
                r rVar = this.j;
                return rVar.excludeTrack(rVar.indexOf(fVar.d), fallbackSelectionFor.b);
            }
            if (i == 1) {
                this.b.e(bVar2.c, fallbackSelectionFor.b);
                return true;
            }
        }
        return false;
    }

    protected a7.f q(b bVar, g gVar, androidx.media3.common.a aVar, int i, Object obj, i iVar, i iVar2, androidx.media3.exoplayer.upstream.f.a aVar2) {
        i iVar3 = iVar;
        j jVar = bVar.b;
        if (iVar3 != null) {
            i iVarA = iVar3.a(iVar2, bVar.c.a);
            if (iVarA != null) {
                iVar3 = iVarA;
            }
        } else {
            iVar3 = (i) p.s(iVar2);
        }
        return new m(gVar, i6.g.a(jVar, bVar.c.a, iVar3, 0, com.google.common.collect.l0.n()), aVar, i, obj, bVar.a);
    }

    protected a7.f r(b bVar, g gVar, int i, androidx.media3.common.a aVar, int i2, Object obj, long j, int i3, long j2, long j3, androidx.media3.exoplayer.upstream.f.a aVar2) {
        j jVar = bVar.b;
        long jK = bVar.k(j);
        i iVarL = bVar.l(j);
        if (bVar.a == null) {
            int i4 = 8;
            long jI = bVar.i(j);
            if (bVar.m(j, j3)) {
                i4 = 0;
            }
            return new a7.p(gVar, i6.g.a(jVar, bVar.c.a, iVarL, i4, com.google.common.collect.l0.n()), aVar, i2, obj, jK, jI, j, i, aVar);
        }
        int i5 = 8;
        int i10 = 1;
        int i11 = 1;
        while (i10 < i3) {
            i iVarA = iVarL.a(bVar.l(j + ((long) i10)), bVar.c.a);
            if (iVarA == null) {
                break;
            }
            i11++;
            i10++;
            iVarL = iVarA;
        }
        long j4 = (j + ((long) i11)) - 1;
        int i12 = i11;
        long jI2 = bVar.i(j4);
        long j5 = bVar.e;
        if (j5 == -9223372036854775807L || j5 > jI2) {
            j5 = -9223372036854775807L;
        }
        if (bVar.m(j4, j3)) {
            i5 = 0;
        }
        c6.k kVarA = i6.g.a(jVar, bVar.c.a, iVarL, i5, com.google.common.collect.l0.n());
        long j10 = -jVar.d;
        if (v.q(aVar.o)) {
            j10 += jK;
        }
        return new a7.k(gVar, kVarA, aVar, i2, obj, jK, jI2, j2, j5, j, i12, j10, bVar.a);
    }

    @Override // a7.j
    public void release() {
        for (b bVar : this.i) {
            a7.g gVar = bVar.a;
            if (gVar != null) {
                gVar.release();
            }
        }
    }
}
