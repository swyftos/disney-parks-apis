package androidx.media3.exoplayer.hls;

import android.net.Uri;
import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.exoplayer.k1;
import c7.n;
import c7.o;
import com.google.common.base.s;
import com.google.common.collect.y0;
import e6.e0;
import e7.r;
import h6.n0;
import h6.q0;
import j6.x;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import l6.f0;
import m6.k2;

/* JADX INFO: loaded from: classes13.dex */
class c {
    private final r6.f a;
    private final j6.f b;
    private final j6.f c;
    private final r6.k d;
    private final Uri[] e;
    private final androidx.media3.common.a[] f;
    private final s6.l g;
    private final e0 h;
    private final List<androidx.media3.common.a> i;
    private final k2 k;
    private final long l;
    private boolean m;
    private IOException o;
    private Uri p;
    private Uri q;
    private boolean r;
    private r s;
    private long u = -9223372036854775807L;
    private final androidx.media3.exoplayer.hls.b j = new androidx.media3.exoplayer.hls.b(4);
    private byte[] n = q0.f;
    private long t = -9223372036854775807L;

    private static final class a extends c7.l {
        private byte[] l;

        public a(j6.f fVar, j6.j jVar, androidx.media3.common.a aVar, int i, Object obj, byte[] bArr) {
            super(fVar, jVar, 3, aVar, i, obj, bArr);
        }

        @Override // c7.l
        protected void e(byte[] bArr, int i) {
            this.l = Arrays.copyOf(bArr, i);
        }

        public byte[] h() {
            return this.l;
        }
    }

    public static final class b {
        public c7.f a;
        public boolean b;
        public Uri c;

        public b() {
            a();
        }

        public void a() {
            this.a = null;
            this.b = false;
            this.c = null;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.hls.c$c, reason: collision with other inner class name */
    static final class C0032c extends c7.b {
        private final List<s6.f.g> e;
        private final long f;
        private final String g;

        public C0032c(String str, long j, List<s6.f.g> list) {
            super(0L, list.size() - 1);
            this.g = str;
            this.f = j;
            this.e = list;
        }

        @Override // c7.o
        public long getChunkEndTimeUs() {
            a();
            s6.f.g gVar = this.e.get((int) b());
            return this.f + gVar.e + gVar.c;
        }

        @Override // c7.o
        public long getChunkStartTimeUs() {
            a();
            return this.f + this.e.get((int) b()).e;
        }
    }

    private static final class d extends e7.c {
        private int i;

        public d(e0 e0Var, int[] iArr) {
            super(e0Var, iArr);
            this.i = e(e0Var.a(iArr[0]));
        }

        @Override // e7.r
        public void d(long j, long j2, long j3, List<? extends n> list, o[] oVarArr) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (a(this.i, jElapsedRealtime)) {
                for (int i = this.b - 1; i >= 0; i--) {
                    if (!a(i, jElapsedRealtime)) {
                        this.i = i;
                        return;
                    }
                }
                throw new IllegalStateException();
            }
        }

        @Override // e7.r
        public int getSelectedIndex() {
            return this.i;
        }

        @Override // e7.r
        public Object getSelectionData() {
            return null;
        }

        @Override // e7.r
        public int getSelectionReason() {
            return 0;
        }
    }

    static final class e {
        public final s6.f.g a;
        public final long b;
        public final int c;
        public final boolean d;

        public e(s6.f.g gVar, long j, int i) {
            this.a = gVar;
            this.b = j;
            this.c = i;
            this.d = (gVar instanceof s6.f.d) && ((s6.f.d) gVar).m;
        }
    }

    public c(r6.f fVar, s6.l lVar, Uri[] uriArr, androidx.media3.common.a[] aVarArr, r6.e eVar, x xVar, r6.k kVar, long j, List<androidx.media3.common.a> list, k2 k2Var, f7.e eVar2) {
        this.a = fVar;
        this.g = lVar;
        this.e = uriArr;
        this.f = aVarArr;
        this.d = kVar;
        this.l = j;
        this.i = list;
        this.k = k2Var;
        j6.f fVarA = eVar.a(1);
        this.b = fVarA;
        if (xVar != null) {
            fVarA.a(xVar);
        }
        this.c = eVar.a(3);
        this.h = new e0(aVarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < uriArr.length; i++) {
            if ((aVarArr[i].f & 16384) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        this.s = new d(this.h, com.google.common.primitives.g.p(arrayList));
    }

    private static boolean A(boolean z, s6.f fVar, long j, int i, f fVar2, long j2, long j3) {
        if (!z || fVar2 == null) {
            return false;
        }
        if (j < fVar.k) {
            return true;
        }
        e eVarH = h(fVar, j, i);
        return eVarH != null && j2 + eVarH.a.e < j3;
    }

    private void B(s6.f fVar) {
        this.t = fVar.o ? -9223372036854775807L : fVar.d() - this.g.a();
    }

    private void b() {
        this.g.g(this.e[this.s.getSelectedIndexInTrackGroup()]);
    }

    private static Uri e(s6.f fVar, s6.f.g gVar) {
        String str;
        if (gVar == null || (str = gVar.g) == null) {
            return null;
        }
        return n0.g(fVar.a, str);
    }

    private Pair<Long, Integer> g(f fVar, boolean z, s6.f fVar2, long j, long j2) {
        List<s6.f.d> list;
        int i = -1;
        if (fVar != null && !z) {
            if (!fVar.f()) {
                return new Pair<>(Long.valueOf(fVar.j), Integer.valueOf(fVar.o));
            }
            Long lValueOf = Long.valueOf(fVar.o == -1 ? fVar.e() : fVar.j);
            int i2 = fVar.o;
            return new Pair<>(lValueOf, Integer.valueOf(i2 != -1 ? i2 + 1 : -1));
        }
        long j3 = fVar2.u + j;
        if (fVar != null && !this.r) {
            j2 = fVar.g;
        }
        if (!fVar2.o && j2 >= j3) {
            return new Pair<>(Long.valueOf(fVar2.k + ((long) fVar2.r.size())), -1);
        }
        long j4 = j2 - j;
        int iF = q0.f(fVar2.r, Long.valueOf(j4), true, !this.g.m() || fVar == null);
        long j5 = ((long) iF) + fVar2.k;
        if (!this.g.m()) {
            return new Pair<>(Long.valueOf(j5), -1);
        }
        if (iF >= 0) {
            if (fVar2.r.isEmpty()) {
                list = fVar2.s;
            } else {
                s6.f.C0303f c0303f = fVar2.r.get(iF);
                list = j4 < c0303f.e + c0303f.c ? c0303f.m : fVar2.s;
            }
            for (int i3 = 0; i3 < list.size(); i3++) {
                s6.f.d dVar = list.get(i3);
                if (j4 < dVar.e + dVar.c) {
                    if (!dVar.l) {
                        break;
                    }
                    j5 += (list != fVar2.s || fVar2.r.isEmpty()) ? 0L : 1L;
                    i = i3;
                    break;
                }
            }
        }
        return new Pair<>(Long.valueOf(j5), Integer.valueOf(i));
    }

    private static e h(s6.f fVar, long j, int i) {
        int i2 = (int) (j - fVar.k);
        if (i2 == fVar.r.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < fVar.s.size()) {
                return new e(fVar.s.get(i), j, i);
            }
            return null;
        }
        s6.f.C0303f c0303f = fVar.r.get(i2);
        if (i == -1) {
            return new e(c0303f, j, -1);
        }
        if (i < c0303f.m.size()) {
            return new e(c0303f.m.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < fVar.r.size()) {
            return new e(fVar.r.get(i3), j + 1, -1);
        }
        if (fVar.s.isEmpty()) {
            return null;
        }
        return new e(fVar.s.get(0), j + 1, 0);
    }

    static List<s6.f.g> k(s6.f fVar, long j, int i) {
        int i2 = (int) (j - fVar.k);
        if (i2 < 0 || fVar.r.size() < i2) {
            return y0.x();
        }
        ArrayList arrayList = new ArrayList();
        if (i2 < fVar.r.size()) {
            if (i != -1) {
                s6.f.C0303f c0303f = fVar.r.get(i2);
                if (i == 0) {
                    arrayList.add(c0303f);
                } else if (i < c0303f.m.size()) {
                    List<s6.f.d> list = c0303f.m;
                    arrayList.addAll(list.subList(i, list.size()));
                }
                i2++;
            }
            List<s6.f.C0303f> list2 = fVar.r;
            arrayList.addAll(list2.subList(i2, list2.size()));
            i = 0;
        }
        if (fVar.n != -9223372036854775807L) {
            int i3 = i != -1 ? i : 0;
            if (i3 < fVar.s.size()) {
                List<s6.f.d> list3 = fVar.s;
                arrayList.addAll(list3.subList(i3, list3.size()));
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    private static boolean o(e eVar, s6.f fVar) {
        s6.f.g gVar = eVar.a;
        if (!(gVar instanceof s6.f.d)) {
            return fVar.c;
        }
        if (((s6.f.d) gVar).l) {
            return true;
        }
        return eVar.c == 0 && fVar.c;
    }

    private c7.f p(Uri uri, int i, boolean z, f7.f.a aVar) {
        if (uri == null) {
            return null;
        }
        byte[] bArrC = this.j.c(uri);
        if (bArrC != null) {
            this.j.b(uri, bArrC);
            return null;
        }
        return new a(this.c, new j6.j.b().i(uri).b(1).a(), this.f[i], this.s.getSelectionReason(), this.s.getSelectionData(), this.n);
    }

    private long w(long j) {
        long j2 = this.t;
        if (j2 != -9223372036854775807L) {
            return j2 - j;
        }
        return -9223372036854775807L;
    }

    public o[] a(f fVar, long j) {
        int iB = fVar == null ? -1 : this.h.b(fVar.d);
        int length = this.s.length();
        o[] oVarArr = new o[length];
        for (int i = 0; i < length; i++) {
            int indexInTrackGroup = this.s.getIndexInTrackGroup(i);
            Uri uri = this.e[indexInTrackGroup];
            if (this.g.k(uri)) {
                s6.f fVarQ = this.g.q(uri, false);
                s.s(fVarQ);
                long jA = fVarQ.h - this.g.a();
                Pair<Long, Integer> pairG = g(fVar, indexInTrackGroup != iB, fVarQ, jA, j);
                oVarArr[i] = new C0032c(fVarQ.a, jA, k(fVarQ, ((Long) pairG.first).longValue(), ((Integer) pairG.second).intValue()));
            } else {
                oVarArr[i] = o.a;
            }
        }
        return oVarArr;
    }

    public long c(long j, f0 f0Var) {
        int selectedIndex = this.s.getSelectedIndex();
        Uri[] uriArr = this.e;
        s6.f fVarQ = (selectedIndex >= uriArr.length || selectedIndex == -1) ? null : this.g.q(uriArr[this.s.getSelectedIndexInTrackGroup()], true);
        if (fVarQ == null || fVarQ.r.isEmpty()) {
            return j;
        }
        long jA = fVarQ.h - this.g.a();
        long j2 = j - jA;
        int iF = q0.f(fVarQ.r, Long.valueOf(j2), true, true);
        long j3 = fVarQ.r.get(iF).e;
        return f0Var.a(j2, j3, (!fVarQ.c || iF == fVarQ.r.size() - 1) ? j3 : fVarQ.r.get(iF + 1).e) + jA;
    }

    public int d(f fVar) {
        if (fVar.o == -1) {
            return 1;
        }
        s6.f fVar2 = (s6.f) s.s(this.g.q(this.e[this.h.b(fVar.d)], false));
        int i = (int) (fVar.j - fVar2.k);
        if (i < 0) {
            return 1;
        }
        List<s6.f.d> list = i < fVar2.r.size() ? fVar2.r.get(i).m : fVar2.s;
        if (fVar.o >= list.size()) {
            return 2;
        }
        s6.f.d dVar = list.get(fVar.o);
        if (dVar.m) {
            return 0;
        }
        return Objects.equals(Uri.parse(n0.f(fVar2.a, dVar.a)), fVar.b.a) ? 1 : 2;
    }

    public void f(k1 k1Var, long j, long j2, List<f> list, boolean z, b bVar) {
        int i;
        Uri uri;
        long j3;
        boolean z2;
        e eVar;
        f fVar = list.isEmpty() ? null : (f) com.google.common.collect.k1.i(list);
        int iB = fVar == null ? -1 : this.h.b(fVar.d);
        long j4 = k1Var.a;
        long jMax = j - j4;
        long jW = w(j4);
        if (fVar != null && !this.r) {
            long jB = fVar.b();
            jMax = Math.max(0L, jMax - jB);
            if (jW != -9223372036854775807L) {
                jW = Math.max(0L, jW - jB);
            }
        }
        this.s.d(j4, jMax, jW, list, a(fVar, j));
        int selectedIndexInTrackGroup = this.s.getSelectedIndexInTrackGroup();
        boolean z3 = iB != selectedIndexInTrackGroup;
        Uri uri2 = this.e[selectedIndexInTrackGroup];
        if (!this.g.k(uri2)) {
            bVar.c = uri2;
            this.q = uri2;
            return;
        }
        s6.f fVarQ = this.g.q(uri2, true);
        s.s(fVarQ);
        this.r = fVarQ.c;
        B(fVarQ);
        long jA = fVarQ.h - this.g.a();
        Pair<Long, Integer> pairG = g(fVar, z3, fVarQ, jA, j);
        long jLongValue = ((Long) pairG.first).longValue();
        int iIntValue = ((Integer) pairG.second).intValue();
        boolean z4 = z3;
        int i2 = iB;
        s6.f fVar2 = fVarQ;
        f fVar3 = fVar;
        long j5 = jLongValue;
        if (A(z4, fVar2, j5, iIntValue, fVar3, jA, j2)) {
            Uri uri3 = this.e[i2];
            s6.f fVarQ2 = this.g.q(uri3, true);
            s.s(fVarQ2);
            long jA2 = fVarQ2.h - this.g.a();
            i = i2;
            Pair<Long, Integer> pairG2 = g(fVar3, false, fVarQ2, jA2, j);
            long jLongValue2 = ((Long) pairG2.first).longValue();
            iIntValue = ((Integer) pairG2.second).intValue();
            fVar2 = fVarQ2;
            uri = uri3;
            j5 = jLongValue2;
            j3 = jA2;
            selectedIndexInTrackGroup = i;
        } else {
            i = i2;
            uri = uri2;
            j3 = jA;
        }
        if (selectedIndexInTrackGroup != i && i != -1) {
            this.g.g(this.e[i]);
        }
        if (j5 < fVar2.k) {
            this.o = new b7.b();
            return;
        }
        e eVarH = h(fVar2, j5, iIntValue);
        if (eVarH != null) {
            z2 = true;
            eVar = eVarH;
        } else if (!fVar2.o) {
            bVar.c = uri;
            this.q = uri;
            return;
        } else if (z || fVar2.r.isEmpty()) {
            bVar.b = true;
            return;
        } else {
            eVar = new e((s6.f.g) com.google.common.collect.k1.i(fVar2.r), (fVar2.k + ((long) fVar2.r.size())) - 1, -1);
            z2 = true;
        }
        this.q = null;
        this.u = SystemClock.elapsedRealtime();
        Uri uriE = e(fVar2, eVar.a.b);
        c7.f fVarP = p(uriE, selectedIndexInTrackGroup, z2, null);
        bVar.a = fVarP;
        if (fVarP != null) {
            return;
        }
        Uri uriE2 = e(fVar2, eVar.a);
        c7.f fVarP2 = p(uriE2, selectedIndexInTrackGroup, false, null);
        bVar.a = fVarP2;
        if (fVarP2 != null) {
            return;
        }
        boolean zO = o(eVar, fVar2);
        boolean zX = f.x(fVar3, j, uri, zO, eVar, j3);
        Uri uri4 = uri;
        if (zX && eVar.d) {
            return;
        }
        bVar.a = f.j(this.a, this.b, this.f[selectedIndexInTrackGroup], j3, fVar2, eVar, uri4, this.i, this.s.getSelectionReason(), this.s.getSelectionData(), this.m, this.d, this.l, fVar3, this.j.a(uriE2), this.j.a(uriE), zX, zO, this.k, null);
    }

    public int i(long j, List<? extends n> list) {
        return (this.o != null || this.s.length() < 2) ? list.size() : this.s.evaluateQueueSize(j, list);
    }

    public long j(f fVar) {
        s.y(fVar.o != -1);
        s6.f fVar2 = (s6.f) s.s(this.g.q(this.e[this.h.b(fVar.d)], false));
        int i = (int) (fVar.j - fVar2.k);
        if (i < 0) {
            return 0L;
        }
        return (i < fVar2.r.size() ? fVar2.r.get(i).m : fVar2.s).get(fVar.o).c;
    }

    public e0 l() {
        return this.h;
    }

    public r m() {
        return this.s;
    }

    public boolean n() {
        return this.r;
    }

    public boolean q(c7.f fVar, long j) {
        r rVar = this.s;
        return rVar.b(rVar.indexOf(this.h.b(fVar.d)), j);
    }

    public void r() throws IOException {
        IOException iOException = this.o;
        if (iOException != null) {
            throw iOException;
        }
        Uri uri = this.p;
        if (uri == null || !uri.equals(this.q)) {
            return;
        }
        this.g.h(this.p);
    }

    public boolean s(Uri uri) {
        return q0.r(this.e, uri);
    }

    public void t(c7.f fVar) {
        if (fVar instanceof a) {
            a aVar = (a) fVar;
            this.n = aVar.f();
            this.j.b(aVar.b.a, (byte[]) s.s(aVar.h()));
        }
    }

    public boolean u(Uri uri, long j) {
        int iIndexOf;
        int i = 0;
        while (true) {
            Uri[] uriArr = this.e;
            if (i >= uriArr.length) {
                i = -1;
                break;
            }
            if (uriArr[i].equals(uri)) {
                break;
            }
            i++;
        }
        if (i == -1 || (iIndexOf = this.s.indexOf(i)) == -1) {
            return true;
        }
        this.p = uri;
        return j != -9223372036854775807L && this.s.b(iIndexOf, j) && this.g.o(uri, j);
    }

    public void v() {
        b();
        this.o = null;
    }

    public void x(boolean z) {
        this.m = z;
    }

    public void y(r rVar) {
        b();
        this.s = rVar;
    }

    public boolean z(long j, c7.f fVar, List<? extends n> list) {
        if (this.o != null) {
            return false;
        }
        return this.s.c(j, fVar, list);
    }
}
