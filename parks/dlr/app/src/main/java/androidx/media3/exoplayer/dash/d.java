package androidx.media3.exoplayer.dash;

import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.exoplayer.k1;
import c7.g;
import c7.m;
import c7.o;
import c7.p;
import com.google.common.collect.x0;
import e6.v;
import e7.r;
import f7.k;
import f7.n;
import g8.s;
import h6.n0;
import h6.q0;
import j6.x;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import l6.d0;
import m6.k2;
import o6.h;
import p6.i;
import p6.j;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class d implements androidx.media3.exoplayer.dash.a {
    private final n a;
    private final o6.b b;
    private final int[] c;
    private final int d;
    private final j6.f e;
    private final long f;
    private final int g;
    private final f.c h;
    protected final b[] i;
    private r j;
    private p6.c k;
    private int l;
    private IOException m;
    private boolean n;
    private long o = -9223372036854775807L;

    public static final class a implements androidx.media3.exoplayer.dash.a.InterfaceC0031a {
        private final j6.f.a a;
        private final int b;
        private final g.a c;

        public a(j6.f.a aVar) {
            this(aVar, 1);
        }

        @Override // androidx.media3.exoplayer.dash.a.InterfaceC0031a
        public androidx.media3.common.a d(androidx.media3.common.a aVar) {
            return this.c.d(aVar);
        }

        @Override // androidx.media3.exoplayer.dash.a.InterfaceC0031a
        public androidx.media3.exoplayer.dash.a e(n nVar, p6.c cVar, o6.b bVar, int i, int[] iArr, r rVar, int i2, long j, boolean z, List<androidx.media3.common.a> list, f.c cVar2, x xVar, k2 k2Var, f7.e eVar) {
            j6.f fVarCreateDataSource = this.a.createDataSource();
            if (xVar != null) {
                fVarCreateDataSource.a(xVar);
            }
            return new d(this.c, nVar, cVar, bVar, i, iArr, rVar, i2, fVarCreateDataSource, j, this.b, z, list, cVar2, k2Var, eVar);
        }

        @Override // androidx.media3.exoplayer.dash.a.InterfaceC0031a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public a b(boolean z) {
            this.c.b(z);
            return this;
        }

        @Override // androidx.media3.exoplayer.dash.a.InterfaceC0031a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public a c(int i) {
            this.c.c(i);
            return this;
        }

        @Override // androidx.media3.exoplayer.dash.a.InterfaceC0031a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public a a(s.a aVar) {
            this.c.a(aVar);
            return this;
        }

        public a(j6.f.a aVar, int i) {
            this(new c7.d.c(), aVar, i);
        }

        public a(g.a aVar, j6.f.a aVar2, int i) {
            this.c = aVar;
            this.a = aVar2;
            this.b = i;
        }
    }

    protected static final class b {
        final g a;
        public final j b;
        public final p6.b c;
        public final o6.f d;
        private final long e;
        private final long f;

        b(long j, j jVar, p6.b bVar, g gVar, long j2, o6.f fVar) {
            this.e = j;
            this.b = jVar;
            this.c = bVar;
            this.f = j2;
            this.a = gVar;
            this.d = fVar;
        }

        b b(long j, j jVar) throws b7.b {
            long jE;
            long jE2;
            o6.f fVarK = this.b.k();
            o6.f fVarK2 = jVar.k();
            if (fVarK == null) {
                return new b(j, jVar, this.c, this.a, this.f, fVarK);
            }
            if (!fVarK.a()) {
                return new b(j, jVar, this.c, this.a, this.f, fVarK2);
            }
            long jF = fVarK.f(j);
            if (jF == 0) {
                return new b(j, jVar, this.c, this.a, this.f, fVarK2);
            }
            com.google.common.base.s.s(fVarK2);
            long jG = fVarK.g();
            long timeUs = fVarK.getTimeUs(jG);
            long j2 = jF + jG;
            long j3 = j2 - 1;
            long timeUs2 = fVarK.getTimeUs(j3) + fVarK.b(j3, j);
            long jG2 = fVarK2.g();
            long timeUs3 = fVarK2.getTimeUs(jG2);
            long j4 = this.f;
            if (timeUs2 != timeUs3) {
                if (timeUs2 < timeUs3) {
                    throw new b7.b();
                }
                if (timeUs3 < timeUs) {
                    jE2 = j4 - (fVarK2.e(timeUs, j) - jG);
                } else {
                    jE = fVarK.e(timeUs3, j) - jG2;
                }
                return new b(j, jVar, this.c, this.a, jE2, fVarK2);
            }
            jE = j2 - jG2;
            jE2 = j4 + jE;
            return new b(j, jVar, this.c, this.a, jE2, fVarK2);
        }

        b c(o6.f fVar) {
            return new b(this.e, this.b, this.c, this.a, this.f, fVar);
        }

        b d(p6.b bVar) {
            return new b(this.e, this.b, bVar, this.a, this.f, this.d);
        }

        public long e(long j) {
            return ((o6.f) com.google.common.base.s.s(this.d)).c(this.e, j) + this.f;
        }

        public long f() {
            return ((o6.f) com.google.common.base.s.s(this.d)).g() + this.f;
        }

        public long g(long j) {
            return (e(j) + ((o6.f) com.google.common.base.s.s(this.d)).i(this.e, j)) - 1;
        }

        public long h() {
            return ((o6.f) com.google.common.base.s.s(this.d)).f(this.e);
        }

        public long i(long j) {
            return k(j) + ((o6.f) com.google.common.base.s.s(this.d)).b(j - this.f, this.e);
        }

        public long j(long j) {
            return ((o6.f) com.google.common.base.s.s(this.d)).e(j, this.e) + this.f;
        }

        public long k(long j) {
            return ((o6.f) com.google.common.base.s.s(this.d)).getTimeUs(j - this.f);
        }

        public i l(long j) {
            return ((o6.f) com.google.common.base.s.s(this.d)).h(j - this.f);
        }

        public boolean m(long j, long j2) {
            return ((o6.f) com.google.common.base.s.s(this.d)).a() || j2 == -9223372036854775807L || i(j) <= j2;
        }
    }

    protected static final class c extends c7.b {
        private final b e;
        private final long f;

        public c(b bVar, long j, long j2, long j3) {
            super(j, j2);
            this.e = bVar;
            this.f = j3;
        }

        @Override // c7.o
        public long getChunkEndTimeUs() {
            a();
            return this.e.i(b());
        }

        @Override // c7.o
        public long getChunkStartTimeUs() {
            a();
            return this.e.k(b());
        }
    }

    public d(g.a aVar, n nVar, p6.c cVar, o6.b bVar, int i, int[] iArr, r rVar, int i2, j6.f fVar, long j, int i3, boolean z, List<androidx.media3.common.a> list, f.c cVar2, k2 k2Var, f7.e eVar) {
        this.a = nVar;
        this.k = cVar;
        this.b = bVar;
        this.c = iArr;
        this.j = rVar;
        int i4 = i2;
        this.d = i4;
        this.e = fVar;
        this.l = i;
        this.f = j;
        this.g = i3;
        f.c cVar3 = cVar2;
        this.h = cVar3;
        long jF = cVar.f(i);
        ArrayList<j> arrayListM = m();
        this.i = new b[rVar.length()];
        int i5 = 0;
        while (i5 < this.i.length) {
            j jVar = arrayListM.get(rVar.getIndexInTrackGroup(i5));
            p6.b bVarJ = bVar.j(jVar.c);
            b[] bVarArr = this.i;
            p6.b bVar2 = bVarJ == null ? (p6.b) jVar.c.get(0) : bVarJ;
            g gVarE = aVar.e(i4, jVar.b, z, list, cVar3, k2Var);
            long j2 = jF;
            int i10 = i5;
            bVarArr[i10] = new b(j2, jVar, bVar2, gVarE, 0L, jVar.k());
            i5 = i10 + 1;
            i4 = i2;
            jF = j2;
            cVar3 = cVar2;
        }
    }

    private k.a i(r rVar, List<p6.b> list) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int length = rVar.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (rVar.a(i2, jElapsedRealtime)) {
                i++;
            }
        }
        int iF = o6.b.f(list);
        return new k.a(iF, iF - this.b.g(list), length, i);
    }

    private long j(long j, long j2) {
        if (!this.k.d || this.i[0].h() == 0) {
            return -9223372036854775807L;
        }
        return Math.max(0L, Math.min(l(j), this.i[0].i(this.i[0].g(j))) - j2);
    }

    private Pair<String, String> k(long j, i iVar, b bVar) {
        long j2 = j + 1;
        if (j2 >= bVar.h()) {
            return null;
        }
        i iVarL = bVar.l(j2);
        String strA = n0.a(iVar.b(bVar.c.a), iVarL.b(bVar.c.a));
        String str = iVarL.a + "-";
        if (iVarL.b != -1) {
            str = str + (iVarL.a + iVarL.b);
        }
        return new Pair<>(strA, str);
    }

    private long l(long j) {
        p6.c cVar = this.k;
        long j2 = cVar.a;
        if (j2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return j - q0.U0(j2 + cVar.c(this.l).b);
    }

    private ArrayList<j> m() {
        List<p6.a> list = this.k.c(this.l).c;
        ArrayList<j> arrayList = new ArrayList<>();
        for (int i : this.c) {
            arrayList.addAll(list.get(i).c);
        }
        return arrayList;
    }

    private long n(b bVar, c7.n nVar, long j, long j2, long j3) {
        return nVar != null ? nVar.e() : q0.p(bVar.j(j), j2, j3);
    }

    private b q(int i) {
        b bVar = this.i[i];
        p6.b bVarJ = this.b.j(bVar.b.c);
        if (bVarJ == null || bVarJ.equals(bVar.c)) {
            return bVar;
        }
        b bVarD = bVar.d(bVarJ);
        this.i[i] = bVarD;
        return bVarD;
    }

    @Override // c7.j
    public long a(long j, d0 d0Var) {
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
                    return d0Var.a(j, jK, (jK >= j || (jH != -1 && j2 >= (bVar.f() + jH) - 1)) ? jK : bVar.k(j2 + 1));
                }
            }
            i++;
            d0Var = d0Var;
            j = j;
        }
        return j;
    }

    @Override // androidx.media3.exoplayer.dash.a
    public void b(r rVar) {
        this.j = rVar;
    }

    @Override // androidx.media3.exoplayer.dash.a
    public void c(p6.c cVar, int i) {
        try {
            this.k = cVar;
            this.l = i;
            long jF = cVar.f(i);
            ArrayList<j> arrayListM = m();
            for (int i2 = 0; i2 < this.i.length; i2++) {
                j jVar = arrayListM.get(this.j.getIndexInTrackGroup(i2));
                b[] bVarArr = this.i;
                bVarArr[i2] = bVarArr[i2].b(jF, jVar);
            }
        } catch (b7.b e) {
            this.m = e;
        }
    }

    @Override // c7.j
    public boolean e(long j, c7.f fVar, List<? extends c7.n> list) {
        if (this.m != null) {
            return false;
        }
        return this.j.c(j, fVar, list);
    }

    @Override // c7.j
    public void f(c7.f fVar) {
        j7.g chunkIndex;
        if (fVar instanceof m) {
            int iE = this.j.e(((m) fVar).d);
            b bVar = this.i[iE];
            if (bVar.d == null && (chunkIndex = ((g) com.google.common.base.s.s(bVar.a)).getChunkIndex()) != null) {
                this.i[iE] = bVar.c(new h(chunkIndex, bVar.b.d));
            }
        }
        f.c cVar = this.h;
        if (cVar != null) {
            cVar.j(fVar);
        }
    }

    @Override // c7.j
    public void g(k1 k1Var, long j, List<? extends c7.n> list, c7.h hVar) {
        boolean z;
        o[] oVarArr;
        long j2;
        int i;
        int i2;
        d dVar;
        c7.n nVar;
        d dVar2 = this;
        if (dVar2.m != null) {
            return;
        }
        long j3 = k1Var.a;
        long j4 = j - j3;
        long jU0 = q0.U0(dVar2.k.a) + q0.U0(dVar2.k.c(dVar2.l).b) + j;
        f.c cVar = dVar2.h;
        if (cVar == null || !cVar.i(jU0)) {
            long jU1 = q0.U0(q0.j0(dVar2.f));
            long jL = dVar2.l(jU1);
            boolean z2 = true;
            c7.n nVar2 = list.isEmpty() ? null : list.get(list.size() - 1);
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
                    c7.n nVar3 = nVar2;
                    long jG = bVar.g(jU1);
                    j2 = j4;
                    i = i3;
                    i2 = length;
                    long jN = dVar2.n(bVar, nVar3, j, jE, jG);
                    dVar = dVar2;
                    nVar = nVar3;
                    if (jN < jE) {
                        oVarArr[i] = o.a;
                    } else {
                        oVarArr[i] = new c(dVar.q(i), jN, jG, jL);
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
            c7.n nVar4 = nVar2;
            boolean z3 = z2;
            dVar3.j.d(j3, j4, dVar3.j(jU1, j3), list, oVarArr2);
            int selectedIndex = dVar3.j.getSelectedIndex();
            dVar3.o = SystemClock.elapsedRealtime();
            b bVarQ = dVar3.q(selectedIndex);
            g gVar = bVarQ.a;
            if (gVar != null) {
                j jVar = bVarQ.b;
                i iVarM = gVar.getSampleFormats() == null ? jVar.m() : null;
                i iVarL = bVarQ.d == null ? jVar.l() : null;
                if (iVarM != null || iVarL != null) {
                    hVar.a = dVar3.o(bVarQ, dVar3.e, dVar3.j.getSelectedFormat(), dVar3.j.getSelectionReason(), dVar3.j.getSelectionData(), iVarM, iVarL, null);
                    return;
                }
            }
            long j5 = bVarQ.e;
            p6.c cVar2 = dVar3.k;
            boolean z4 = (cVar2.d && dVar3.l == cVar2.d() + (-1)) ? z3 : false;
            boolean z10 = (z4 && j5 == -9223372036854775807L) ? false : z3;
            if (bVarQ.h() == 0) {
                hVar.b = z10;
                return;
            }
            long jE2 = bVarQ.e(jU1);
            long jG2 = bVarQ.g(jU1);
            if (z4) {
                long jI = bVarQ.i(jG2);
                z10 &= jI + (jI - bVarQ.k(jG2)) >= j5 ? z3 : false;
            }
            boolean z11 = z10;
            long jN2 = dVar3.n(bVarQ, nVar4, j, jE2, jG2);
            if (jN2 < jE2) {
                dVar3.m = new b7.b();
                return;
            }
            if (jN2 > jG2 || (dVar3.n && jN2 >= jG2)) {
                hVar.b = z11;
                return;
            }
            if (z11 && bVarQ.k(jN2) >= j5) {
                hVar.b = z3;
                return;
            }
            int iMin = (int) Math.min(dVar3.g, (jG2 - jN2) + 1);
            if (j5 != -9223372036854775807L) {
                while (iMin > 1 && bVarQ.k((((long) iMin) + jN2) - 1) >= j5) {
                    iMin--;
                }
            }
            hVar.a = dVar3.p(bVarQ, dVar3.e, dVar3.d, dVar3.j.getSelectedFormat(), dVar3.j.getSelectionReason(), dVar3.j.getSelectionData(), jN2, iMin, list.isEmpty() ? j : -9223372036854775807L, jL, null);
        }
    }

    @Override // c7.j
    public int getPreferredQueueSize(long j, List<? extends c7.n> list) {
        return (this.m != null || this.j.length() < 2) ? list.size() : this.j.evaluateQueueSize(j, list);
    }

    @Override // c7.j
    public boolean h(c7.f fVar, boolean z, k.c cVar, k kVar) {
        k.b bVarA;
        if (!z) {
            return false;
        }
        f.c cVar2 = this.h;
        if (cVar2 != null && cVar2.k(fVar)) {
            return true;
        }
        if (!this.k.d && (fVar instanceof c7.n)) {
            IOException iOException = cVar.c;
            if ((iOException instanceof j6.s) && ((j6.s) iOException).d == 404) {
                b bVar = this.i[this.j.e(fVar.d)];
                long jH = bVar.h();
                if (jH != -1 && jH != 0) {
                    if (((c7.n) fVar).e() > (bVar.f() + jH) - 1) {
                        this.n = true;
                        return true;
                    }
                }
            }
        }
        b bVar2 = this.i[this.j.e(fVar.d)];
        p6.b bVarJ = this.b.j(bVar2.b.c);
        if (bVarJ != null && !bVar2.c.equals(bVarJ)) {
            return true;
        }
        k.a aVarI = i(this.j, bVar2.b.c);
        if ((aVarI.a(2) || aVarI.a(1)) && (bVarA = kVar.a(aVarI, cVar)) != null && aVarI.a(bVarA.a)) {
            int i = bVarA.a;
            if (i == 2) {
                r rVar = this.j;
                return rVar.b(rVar.e(fVar.d), bVarA.b);
            }
            if (i == 1) {
                this.b.e(bVar2.c, bVarA.b);
                return true;
            }
        }
        return false;
    }

    @Override // c7.j
    public void maybeThrowError() throws IOException {
        IOException iOException = this.m;
        if (iOException != null) {
            throw iOException;
        }
        this.a.maybeThrowError();
    }

    protected c7.f o(b bVar, j6.f fVar, androidx.media3.common.a aVar, int i, Object obj, i iVar, i iVar2, f7.f.a aVar2) {
        i iVar3 = iVar;
        j jVar = bVar.b;
        if (iVar3 != null) {
            i iVarA = iVar3.a(iVar2, bVar.c.a);
            if (iVarA != null) {
                iVar3 = iVarA;
            }
        } else {
            iVar3 = (i) com.google.common.base.s.s(iVar2);
        }
        return new m(fVar, o6.g.a(jVar, bVar.c.a, iVar3, 0, x0.p()), aVar, i, obj, bVar.a);
    }

    protected c7.f p(b bVar, j6.f fVar, int i, androidx.media3.common.a aVar, int i2, Object obj, long j, int i3, long j2, long j3, f7.f.a aVar2) {
        j jVar = bVar.b;
        long jK = bVar.k(j);
        i iVarL = bVar.l(j);
        if (bVar.a == null) {
            int i4 = 8;
            long jI = bVar.i(j);
            if (bVar.m(j, j3)) {
                i4 = 0;
            }
            return new p(fVar, o6.g.a(jVar, bVar.c.a, iVarL, i4, x0.p()), aVar, i2, obj, jK, jI, j, i, aVar);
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
        j6.j jVarA = o6.g.a(jVar, bVar.c.a, iVarL, i5, x0.p());
        long j10 = -jVar.d;
        if (v.q(aVar.o)) {
            j10 += jK;
        }
        return new c7.k(fVar, jVarA, aVar, i2, obj, jK, jI2, j2, j5, j, i12, j10, bVar.a);
    }

    @Override // c7.j
    public void release() {
        for (b bVar : this.i) {
            g gVar = bVar.a;
            if (gVar != null) {
                gVar.release();
            }
        }
    }
}
