package androidx.media3.exoplayer.smoothstreaming;

import a7.g;
import a7.k;
import a7.o;
import android.net.Uri;
import android.os.SystemClock;
import androidx.media3.exoplayer.k1;
import androidx.media3.exoplayer.trackselection.r;
import androidx.media3.exoplayer.upstream.e;
import androidx.media3.exoplayer.upstream.f;
import androidx.media3.exoplayer.upstream.n;
import b8.h;
import b8.s;
import c6.d0;
import com.google.common.base.p;
import com.google.common.collect.j0;
import f6.l0;
import java.io.IOException;
import java.util.List;
import y7.w;
import y7.x;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class a implements androidx.media3.exoplayer.smoothstreaming.b {
    private final n a;
    private final int b;
    private final g[] c;
    private final c6.g d;
    private r e;
    private x6.a f;
    private int g;
    private IOException h;
    private long i = -9223372036854775807L;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.smoothstreaming.a$a, reason: collision with other inner class name */
    public static final class C0021a implements androidx.media3.exoplayer.smoothstreaming.b.a {
        private final c6.g.a a;
        private s.a b = new h();
        private boolean c;

        public C0021a(c6.g.a aVar) {
            this.a = aVar;
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.b.a
        public androidx.media3.exoplayer.smoothstreaming.b c(n nVar, x6.a aVar, int i, r rVar, d0 d0Var, e eVar) {
            c6.g gVarCreateDataSource = this.a.createDataSource();
            if (d0Var != null) {
                gVarCreateDataSource.addTransferListener(d0Var);
            }
            return new a(nVar, aVar, i, rVar, gVarCreateDataSource, eVar, this.b, this.c);
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.b.a
        public androidx.media3.common.a d(androidx.media3.common.a aVar) {
            String str;
            if (!this.c || !this.b.a(aVar)) {
                return aVar;
            }
            androidx.media3.common.a.b bVarY = aVar.b().y0("application/x-media3-cues").Y(this.b.b(aVar));
            StringBuilder sb = new StringBuilder();
            sb.append(aVar.o);
            if (aVar.k != null) {
                str = " " + aVar.k;
            } else {
                str = "";
            }
            sb.append(str);
            return bVarY.U(sb.toString()).C0(Long.MAX_VALUE).P();
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.b.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public C0021a b(boolean z) {
            this.c = z;
            return this;
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.b.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public C0021a a(s.a aVar) {
            this.b = aVar;
            return this;
        }
    }

    private static final class b extends a7.b {
        private final x6.a.b e;
        private final int f;

        public b(x6.a.b bVar, int i, int i2) {
            super(i2, bVar.k - 1);
            this.e = bVar;
            this.f = i;
        }

        @Override // a7.o
        public long a() {
            return b() + this.e.c((int) d());
        }

        @Override // a7.o
        public long b() {
            c();
            return this.e.e((int) d());
        }
    }

    public a(n nVar, x6.a aVar, int i, r rVar, c6.g gVar, e eVar, s.a aVar2, boolean z) {
        this.a = nVar;
        this.f = aVar;
        this.b = i;
        this.e = rVar;
        this.d = gVar;
        x6.a.b bVar = aVar.f[i];
        this.c = new g[rVar.length()];
        for (int i2 = 0; i2 < this.c.length; i2++) {
            int indexInTrackGroup = rVar.getIndexInTrackGroup(i2);
            androidx.media3.common.a aVar3 = bVar.j[indexInTrackGroup];
            x[] xVarArr = aVar3.s != null ? ((x6.a.C0302a) p.s(aVar.e)).c : null;
            int i3 = bVar.a;
            int i4 = i3 == 2 ? 4 : 0;
            long j = bVar.c;
            long j2 = aVar.g;
            this.c[i2] = new a7.d(new y7.h(aVar2, !z ? 35 : 3, null, new w(indexInTrackGroup, i3, j, -9223372036854775807L, j2, j2, aVar3, 0, xVarArr, i4, null, null), j0.w(), null), bVar.a, aVar3);
        }
    }

    private static a7.n k(androidx.media3.common.a aVar, c6.g gVar, Uri uri, int i, long j, long j2, long j3, int i2, Object obj, g gVar2, f.a aVar2) {
        return new k(gVar, new c6.k.b().i(uri).a(), aVar, i2, obj, j, j2, j3, -9223372036854775807L, i, 1, j, gVar2);
    }

    private long l(long j) {
        x6.a aVar = this.f;
        if (!aVar.d) {
            return -9223372036854775807L;
        }
        x6.a.b bVar = aVar.f[this.b];
        int i = bVar.k - 1;
        return (bVar.e(i) + bVar.c(i)) - j;
    }

    @Override // a7.j
    public void a() throws IOException {
        IOException iOException = this.h;
        if (iOException != null) {
            throw iOException;
        }
        this.a.a();
    }

    @Override // androidx.media3.exoplayer.smoothstreaming.b
    public void b(r rVar) {
        this.e = rVar;
    }

    @Override // a7.j
    public long c(long j, l0 l0Var) {
        x6.a.b bVar = this.f.f[this.b];
        int iD = bVar.d(j);
        long jE = bVar.e(iD);
        return l0Var.a(j, jE, (jE >= j || iD >= bVar.k + (-1)) ? jE : bVar.e(iD + 1));
    }

    @Override // androidx.media3.exoplayer.smoothstreaming.b
    public void d(x6.a aVar) {
        x6.a.b[] bVarArr = this.f.f;
        int i = this.b;
        x6.a.b bVar = bVarArr[i];
        int i2 = bVar.k;
        x6.a.b bVar2 = aVar.f[i];
        if (i2 == 0 || bVar2.k == 0) {
            this.g += i2;
        } else {
            int i3 = i2 - 1;
            long jE = bVar.e(i3) + bVar.c(i3);
            long jE2 = bVar2.e(0);
            if (jE <= jE2) {
                this.g += i2;
            } else {
                this.g += bVar.d(jE2);
            }
        }
        this.f = aVar;
    }

    @Override // a7.j
    public final void e(k1 k1Var, long j, List<? extends a7.n> list, a7.h hVar) {
        List<? extends a7.n> list2;
        int iG;
        if (this.h != null) {
            return;
        }
        x6.a aVar = this.f;
        x6.a.b bVar = aVar.f[this.b];
        if (bVar.k == 0) {
            hVar.b = !aVar.d;
            return;
        }
        if (list.isEmpty()) {
            iG = bVar.d(j);
            list2 = list;
        } else {
            list2 = list;
            iG = (int) (list2.get(list.size() - 1).g() - ((long) this.g));
            if (iG < 0) {
                this.h = new z6.b();
                return;
            }
        }
        if (iG >= bVar.k) {
            hVar.b = !this.f.d;
            return;
        }
        long j2 = k1Var.a;
        long j3 = j - j2;
        long jL = l(j2);
        int length = this.e.length();
        o[] oVarArr = new o[length];
        for (int i = 0; i < length; i++) {
            oVarArr[i] = new b(bVar, this.e.getIndexInTrackGroup(i), iG);
        }
        this.e.updateSelectedTrack(j2, j3, jL, list2, oVarArr);
        long jE = bVar.e(iG);
        long jC = jE + bVar.c(iG);
        long j4 = list.isEmpty() ? j : -9223372036854775807L;
        int i2 = iG + this.g;
        int selectedIndex = this.e.getSelectedIndex();
        g gVar = this.c[selectedIndex];
        Uri uriA = bVar.a(this.e.getIndexInTrackGroup(selectedIndex), iG);
        this.i = SystemClock.elapsedRealtime();
        hVar.a = k(this.e.getSelectedFormat(), this.d, uriA, i2, jE, jC, j4, this.e.getSelectionReason(), this.e.getSelectionData(), gVar, null);
    }

    @Override // a7.j
    public void g(a7.f fVar) {
    }

    @Override // a7.j
    public int h(long j, List<? extends a7.n> list) {
        return (this.h != null || this.e.length() < 2) ? list.size() : this.e.evaluateQueueSize(j, list);
    }

    @Override // a7.j
    public boolean i(long j, a7.f fVar, List<? extends a7.n> list) {
        if (this.h != null) {
            return false;
        }
        return this.e.shouldCancelChunkLoad(j, fVar, list);
    }

    @Override // a7.j
    public boolean j(a7.f fVar, boolean z, androidx.media3.exoplayer.upstream.k.c cVar, androidx.media3.exoplayer.upstream.k kVar) {
        androidx.media3.exoplayer.upstream.k.b fallbackSelectionFor = kVar.getFallbackSelectionFor(androidx.media3.exoplayer.trackselection.w.c(this.e), cVar);
        if (!z || fallbackSelectionFor == null || fallbackSelectionFor.a != 2) {
            return false;
        }
        r rVar = this.e;
        return rVar.excludeTrack(rVar.indexOf(fVar.d), fallbackSelectionFor.b);
    }

    @Override // a7.j
    public void release() {
        for (g gVar : this.c) {
            gVar.release();
        }
    }
}
