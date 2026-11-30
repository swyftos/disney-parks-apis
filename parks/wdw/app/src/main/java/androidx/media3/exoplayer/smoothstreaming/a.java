package androidx.media3.exoplayer.smoothstreaming;

import android.net.Uri;
import android.os.SystemClock;
import androidx.media3.exoplayer.k1;
import c7.g;
import c7.k;
import c7.o;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.common.collect.y0;
import d8.w;
import e7.r;
import f7.e;
import f7.n;
import g8.h;
import g8.s;
import j6.f;
import j6.j;
import j6.x;
import java.io.IOException;
import java.util.List;
import l6.f0;

/* JADX INFO: loaded from: classes13.dex */
public class a implements androidx.media3.exoplayer.smoothstreaming.b {
    private final n a;
    private final int b;
    private final g[] c;
    private final f d;
    private r e;
    private a7.a f;
    private int g;
    private IOException h;
    private long i = -9223372036854775807L;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.smoothstreaming.a$a, reason: collision with other inner class name */
    public static final class C0034a implements androidx.media3.exoplayer.smoothstreaming.b.a {
        private final f.a a;
        private s.a b = new h();
        private boolean c;

        public C0034a(f.a aVar) {
            this.a = aVar;
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.b.a
        public androidx.media3.exoplayer.smoothstreaming.b c(n nVar, a7.a aVar, int i, r rVar, x xVar, e eVar) {
            f fVarCreateDataSource = this.a.createDataSource();
            if (xVar != null) {
                fVarCreateDataSource.a(xVar);
            }
            return new a(nVar, aVar, i, rVar, fVarCreateDataSource, eVar, this.b, this.c);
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
                str = ResidentOffersDataFactory.EMPTY_STRING;
            }
            sb.append(str);
            return bVarY.U(sb.toString()).C0(Long.MAX_VALUE).P();
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.b.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public C0034a b(boolean z) {
            this.c = z;
            return this;
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.b.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public C0034a a(s.a aVar) {
            this.b = aVar;
            return this;
        }
    }

    private static final class b extends c7.b {
        private final a7.a.b e;
        private final int f;

        public b(a7.a.b bVar, int i, int i2) {
            super(i2, bVar.k - 1);
            this.e = bVar;
            this.f = i;
        }

        @Override // c7.o
        public long getChunkEndTimeUs() {
            return getChunkStartTimeUs() + this.e.c((int) b());
        }

        @Override // c7.o
        public long getChunkStartTimeUs() {
            a();
            return this.e.e((int) b());
        }
    }

    public a(n nVar, a7.a aVar, int i, r rVar, f fVar, e eVar, s.a aVar2, boolean z) {
        this.a = nVar;
        this.f = aVar;
        this.b = i;
        this.e = rVar;
        this.d = fVar;
        a7.a.b bVar = aVar.f[i];
        this.c = new g[rVar.length()];
        for (int i2 = 0; i2 < this.c.length; i2++) {
            int indexInTrackGroup = rVar.getIndexInTrackGroup(i2);
            androidx.media3.common.a aVar3 = bVar.j[indexInTrackGroup];
            d8.x[] xVarArr = aVar3.s != null ? ((a7.a.C0000a) com.google.common.base.s.s(aVar.e)).c : null;
            int i3 = bVar.a;
            int i4 = i3 == 2 ? 4 : 0;
            long j = bVar.c;
            long j2 = aVar.g;
            this.c[i2] = new c7.d(new d8.h(aVar2, !z ? 35 : 3, null, new w(indexInTrackGroup, i3, j, -9223372036854775807L, j2, j2, aVar3, 0, xVarArr, i4, null, null), y0.x(), null), bVar.a, aVar3);
        }
    }

    private static c7.n i(androidx.media3.common.a aVar, f fVar, Uri uri, int i, long j, long j2, long j3, int i2, Object obj, g gVar, f7.f.a aVar2) {
        return new k(fVar, new j.b().i(uri).a(), aVar, i2, obj, j, j2, j3, -9223372036854775807L, i, 1, j, gVar);
    }

    private long j(long j) {
        a7.a aVar = this.f;
        if (!aVar.d) {
            return -9223372036854775807L;
        }
        a7.a.b bVar = aVar.f[this.b];
        int i = bVar.k - 1;
        return (bVar.e(i) + bVar.c(i)) - j;
    }

    @Override // c7.j
    public long a(long j, f0 f0Var) {
        a7.a.b bVar = this.f.f[this.b];
        int iD = bVar.d(j);
        long jE = bVar.e(iD);
        return f0Var.a(j, jE, (jE >= j || iD >= bVar.k + (-1)) ? jE : bVar.e(iD + 1));
    }

    @Override // androidx.media3.exoplayer.smoothstreaming.b
    public void b(r rVar) {
        this.e = rVar;
    }

    @Override // androidx.media3.exoplayer.smoothstreaming.b
    public void d(a7.a aVar) {
        a7.a.b[] bVarArr = this.f.f;
        int i = this.b;
        a7.a.b bVar = bVarArr[i];
        int i2 = bVar.k;
        a7.a.b bVar2 = aVar.f[i];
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

    @Override // c7.j
    public boolean e(long j, c7.f fVar, List<? extends c7.n> list) {
        if (this.h != null) {
            return false;
        }
        return this.e.c(j, fVar, list);
    }

    @Override // c7.j
    public void f(c7.f fVar) {
    }

    @Override // c7.j
    public final void g(k1 k1Var, long j, List<? extends c7.n> list, c7.h hVar) {
        List<? extends c7.n> list2;
        int iE;
        if (this.h != null) {
            return;
        }
        a7.a aVar = this.f;
        a7.a.b bVar = aVar.f[this.b];
        if (bVar.k == 0) {
            hVar.b = !aVar.d;
            return;
        }
        if (list.isEmpty()) {
            iE = bVar.d(j);
            list2 = list;
        } else {
            list2 = list;
            iE = (int) (list2.get(list.size() - 1).e() - ((long) this.g));
            if (iE < 0) {
                this.h = new b7.b();
                return;
            }
        }
        if (iE >= bVar.k) {
            hVar.b = !this.f.d;
            return;
        }
        long j2 = k1Var.a;
        long j3 = j - j2;
        long j4 = j(j2);
        int length = this.e.length();
        o[] oVarArr = new o[length];
        for (int i = 0; i < length; i++) {
            oVarArr[i] = new b(bVar, this.e.getIndexInTrackGroup(i), iE);
        }
        this.e.d(j2, j3, j4, list2, oVarArr);
        long jE = bVar.e(iE);
        long jC = jE + bVar.c(iE);
        long j5 = list.isEmpty() ? j : -9223372036854775807L;
        int i2 = iE + this.g;
        int selectedIndex = this.e.getSelectedIndex();
        g gVar = this.c[selectedIndex];
        Uri uriA = bVar.a(this.e.getIndexInTrackGroup(selectedIndex), iE);
        this.i = SystemClock.elapsedRealtime();
        hVar.a = i(this.e.getSelectedFormat(), this.d, uriA, i2, jE, jC, j5, this.e.getSelectionReason(), this.e.getSelectionData(), gVar, null);
    }

    @Override // c7.j
    public int getPreferredQueueSize(long j, List<? extends c7.n> list) {
        return (this.h != null || this.e.length() < 2) ? list.size() : this.e.evaluateQueueSize(j, list);
    }

    @Override // c7.j
    public boolean h(c7.f fVar, boolean z, f7.k.c cVar, f7.k kVar) {
        f7.k.b bVarA = kVar.a(e7.w.c(this.e), cVar);
        if (!z || bVarA == null || bVarA.a != 2) {
            return false;
        }
        r rVar = this.e;
        return rVar.b(rVar.e(fVar.d), bVarA.b);
    }

    @Override // c7.j
    public void maybeThrowError() throws IOException {
        IOException iOException = this.h;
        if (iOException != null) {
            throw iOException;
        }
        this.a.maybeThrowError();
    }

    @Override // c7.j
    public void release() {
        for (g gVar : this.c) {
            gVar.release();
        }
    }
}
