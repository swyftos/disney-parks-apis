package o6;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import androidx.media3.exoplayer.upstream.m;
import androidx.media3.exoplayer.upstream.o;
import c6.u;
import com.google.common.base.p;
import com.google.common.base.w;
import com.google.common.collect.r0;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import z5.t0;
import z6.b0;
import z6.l0;
import z6.y;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class c implements l, m.b<o<i>> {
    public static final l.a q = new l.a() { // from class: o6.b
        @Override // o6.l.a
        public final l a(m6.e eVar, androidx.media3.exoplayer.upstream.k kVar, k kVar2, androidx.media3.exoplayer.upstream.e eVar2, w wVar) {
            return new c(eVar, kVar, kVar2, eVar2, wVar);
        }
    };
    private final m6.e a;
    private final k b;
    private final androidx.media3.exoplayer.upstream.k c;
    private final HashMap<Uri, C0227c> d;
    private final CopyOnWriteArrayList<l.b> e;
    private final double f;
    private final w<androidx.media3.exoplayer.util.b> g;
    private l0.a h;
    private m i;
    private Handler j;
    private l.e k;
    private h l;
    private Uri m;
    private f n;
    private boolean o;
    private long p;

    private class b implements l.b {
        private b() {
        }

        @Override // o6.l.b
        public void a() {
            c.this.e.remove(this);
        }

        @Override // o6.l.b
        public boolean d(Uri uri, androidx.media3.exoplayer.upstream.k.c cVar, boolean z) {
            C0227c c0227c;
            if (c.this.n == null) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                List<h.b> list = ((h) t0.i(c.this.l)).e;
                int i = 0;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    C0227c c0227c2 = (C0227c) c.this.d.get(list.get(i2).a);
                    if (c0227c2 != null && jElapsedRealtime < c0227c2.h) {
                        i++;
                    }
                }
                androidx.media3.exoplayer.upstream.k.b fallbackSelectionFor = c.this.c.getFallbackSelectionFor(new androidx.media3.exoplayer.upstream.k.a(1, 0, c.this.l.e.size(), i), cVar);
                if (fallbackSelectionFor != null && fallbackSelectionFor.a == 2 && (c0227c = (C0227c) c.this.d.get(uri)) != null) {
                    return c0227c.h(fallbackSelectionFor.b);
                }
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o6.c$c, reason: collision with other inner class name */
    final class C0227c implements m.b<o<i>> {
        private final Uri a;
        private final m b;
        private final c6.g c;
        private f d;
        private long e;
        private long f;
        private long g;
        private long h;
        private boolean i;
        private IOException j;
        private boolean k;

        public C0227c(Uri uri) {
            this.a = uri;
            this.b = c.this.g != null ? new m((androidx.media3.exoplayer.util.b) c.this.g.get()) : new m("DefaultHlsPlaylistTracker:MediaPlaylist");
            this.c = c.this.a.a(4);
        }

        public static /* synthetic */ void a(C0227c c0227c, Uri uri) {
            c0227c.i = false;
            c0227c.p(uri);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean h(long j) {
            this.h = SystemClock.elapsedRealtime() + j;
            return !this.a.equals(c.this.m) || c.this.Q();
        }

        private Uri j() {
            f fVar = this.d;
            if (fVar != null) {
                f.h hVar = fVar.v;
                if (hVar.a != -9223372036854775807L || hVar.e) {
                    Uri.Builder builderBuildUpon = this.a.buildUpon();
                    f fVar2 = this.d;
                    if (fVar2.v.e) {
                        builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(fVar2.k + ((long) fVar2.r.size())));
                        f fVar3 = this.d;
                        if (fVar3.n != -9223372036854775807L) {
                            List<f.d> list = fVar3.s;
                            int size = list.size();
                            if (!list.isEmpty() && ((f.d) r0.h(list)).m) {
                                size--;
                            }
                            builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                        }
                    }
                    f.h hVar2 = this.d.v;
                    if (hVar2.a != -9223372036854775807L) {
                        builderBuildUpon.appendQueryParameter("_HLS_skip", hVar2.b ? "v2" : "YES");
                    }
                    return builderBuildUpon.build();
                }
            }
            return this.a;
        }

        private void p(Uri uri) {
            o.a<i> aVarCreatePlaylistParser = c.this.b.createPlaylistParser(c.this.l, this.d);
            c6.k kVarA = new c6.k.b().i(uri).b(1).a();
            c.w(c.this);
            o oVar = new o(this.c, kVarA, 4, aVarCreatePlaylistParser);
            this.b.n(oVar, this, c.this.c.getMinimumLoadableRetryCount(oVar.c));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void q(final Uri uri) {
            this.h = 0L;
            if (this.i || this.b.j() || this.b.i()) {
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime >= this.g) {
                p(uri);
            } else {
                this.i = true;
                c.this.j.postDelayed(new Runnable() { // from class: o6.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        c.C0227c.a(this.a, uri);
                    }
                }, this.g - jElapsedRealtime);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void y(f fVar, y yVar) {
            boolean z;
            long j;
            f fVar2 = this.d;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.e = jElapsedRealtime;
            f fVarK = c.this.K(fVar2, fVar);
            this.d = fVarK;
            IOException dVar = null;
            if (fVarK != fVar2) {
                this.j = null;
                this.f = jElapsedRealtime;
                c.this.X(this.a, fVarK);
            } else if (!fVarK.o) {
                long size = fVar.k + ((long) fVar.r.size());
                f fVar3 = this.d;
                if (size < fVar3.k) {
                    dVar = new l.c(this.a);
                    z = true;
                } else {
                    z = false;
                    if (jElapsedRealtime - this.f > t0.F1(fVar3.m) * c.this.f) {
                        dVar = new l.d(this.a);
                    }
                }
                if (dVar != null) {
                    this.j = dVar;
                    c.this.S(this.a, new androidx.media3.exoplayer.upstream.k.c(yVar, new b0(4), dVar, 1), z);
                }
            }
            f fVar4 = this.d;
            if (!fVar4.v.e) {
                j = fVar4 != fVar2 ? fVar4.m : fVar4.m / 2;
            } else if (fVar4 == fVar2) {
                long j2 = fVar4.n;
                j = j2 != -9223372036854775807L ? j2 / 2 : fVar4.m / 2;
            } else {
                j = 0;
            }
            this.g = (jElapsedRealtime + t0.F1(j)) - yVar.f;
            if (this.d.o) {
                return;
            }
            if (this.a.equals(c.this.m) || this.k) {
                q(j());
            }
        }

        public void A(boolean z) {
            this.k = z;
        }

        public f k() {
            return this.d;
        }

        public boolean l() {
            return this.k;
        }

        public boolean m() {
            int i;
            if (this.d == null) {
                return false;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long jMax = Math.max(30000L, t0.F1(this.d.u));
            f fVar = this.d;
            return fVar.o || (i = fVar.d) == 2 || i == 1 || this.e + jMax > jElapsedRealtime;
        }

        public void n(boolean z) {
            q(z ? j() : this.a);
        }

        public void s() throws IOException {
            this.b.a();
            IOException iOException = this.j;
            if (iOException != null) {
                throw iOException;
            }
        }

        @Override // androidx.media3.exoplayer.upstream.m.b
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public void r(o<i> oVar, long j, long j2, boolean z) {
            y yVar = new y(oVar.a, oVar.b, oVar.f(), oVar.d(), j, j2, oVar.b());
            c.this.c.onLoadTaskConcluded(oVar.a);
            c.this.h.l(yVar, 4);
        }

        @Override // androidx.media3.exoplayer.upstream.m.b
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public void v(o<i> oVar, long j, long j2) {
            i iVarE = oVar.e();
            y yVar = new y(oVar.a, oVar.b, oVar.f(), oVar.d(), j, j2, oVar.b());
            if (iVarE instanceof f) {
                y((f) iVarE, yVar);
                c.this.h.o(yVar, 4);
            } else {
                this.j = x5.w.c("Loaded playlist has unexpected type.", (Throwable) null);
                c.this.h.s(yVar, 4, this.j, true);
            }
            c.this.c.onLoadTaskConcluded(oVar.a);
        }

        @Override // androidx.media3.exoplayer.upstream.m.b
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public m.c i(o<i> oVar, long j, long j2, IOException iOException, int i) {
            m.c cVarH;
            y yVar = new y(oVar.a, oVar.b, oVar.f(), oVar.d(), j, j2, oVar.b());
            boolean z = iOException instanceof j.a;
            if ((oVar.f().getQueryParameter("_HLS_msn") != null) || z) {
                int i2 = iOException instanceof u ? ((u) iOException).d : Integer.MAX_VALUE;
                if (z || i2 == 400 || i2 == 503) {
                    this.g = SystemClock.elapsedRealtime();
                    n(false);
                    ((l0.a) t0.i(c.this.h)).s(yVar, oVar.c, iOException, true);
                    return m.f;
                }
            }
            androidx.media3.exoplayer.upstream.k.c cVar = new androidx.media3.exoplayer.upstream.k.c(yVar, new b0(oVar.c), iOException, i);
            if (c.this.S(this.a, cVar, false)) {
                long retryDelayMsFor = c.this.c.getRetryDelayMsFor(cVar);
                cVarH = retryDelayMsFor != -9223372036854775807L ? m.h(false, retryDelayMsFor) : m.g;
            } else {
                cVarH = m.f;
            }
            boolean zC = cVarH.c();
            c.this.h.s(yVar, oVar.c, iOException, !zC);
            if (!zC) {
                c.this.c.onLoadTaskConcluded(oVar.a);
            }
            return cVarH;
        }

        @Override // androidx.media3.exoplayer.upstream.m.b
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public void o(o<i> oVar, long j, long j2, int i) {
            c.this.h.u(i == 0 ? new y(oVar.a, oVar.b, j) : new y(oVar.a, oVar.b, oVar.f(), oVar.d(), j, j2, oVar.b()), oVar.c, i);
        }

        public void z() {
            this.b.l();
        }
    }

    public c(m6.e eVar, androidx.media3.exoplayer.upstream.k kVar, k kVar2, androidx.media3.exoplayer.upstream.e eVar2, w<androidx.media3.exoplayer.util.b> wVar) {
        this(eVar, kVar, kVar2, eVar2, 3.5d, wVar);
    }

    private void I(List<Uri> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Uri uri = list.get(i);
            this.d.put(uri, new C0227c(uri));
        }
    }

    private static f.C0228f J(f fVar, f fVar2) {
        int i = (int) (fVar2.k - fVar.k);
        List<f.C0228f> list = fVar.r;
        if (i < list.size()) {
            return list.get(i);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public f K(f fVar, f fVar2) {
        if (fVar2.f(fVar)) {
            return fVar2.c(M(fVar, fVar2), L(fVar, fVar2));
        }
        return fVar2.o ? fVar.d() : fVar;
    }

    private int L(f fVar, f fVar2) {
        f.C0228f c0228fJ;
        if (fVar2.i) {
            return fVar2.j;
        }
        f fVar3 = this.n;
        int i = fVar3 != null ? fVar3.j : 0;
        return (fVar == null || (c0228fJ = J(fVar, fVar2)) == null) ? i : (fVar.j + c0228fJ.d) - fVar2.r.get(0).d;
    }

    private long M(f fVar, f fVar2) {
        if (fVar2.p) {
            return fVar2.h;
        }
        f fVar3 = this.n;
        long j = fVar3 != null ? fVar3.h : 0L;
        if (fVar != null) {
            int size = fVar.r.size();
            f.C0228f c0228fJ = J(fVar, fVar2);
            if (c0228fJ != null) {
                return fVar.h + c0228fJ.e;
            }
            if (size == fVar2.k - fVar.k) {
                return fVar.e();
            }
        }
        return j;
    }

    private Uri N(Uri uri) {
        f.e eVar;
        f fVar = this.n;
        if (fVar == null || !fVar.v.e || (eVar = fVar.t.get(uri)) == null) {
            return uri;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(eVar.b));
        int i = eVar.c;
        if (i != -1) {
            builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(i));
        }
        return builderBuildUpon.build();
    }

    private boolean O(Uri uri) {
        List<h.b> list = this.l.e;
        for (int i = 0; i < list.size(); i++) {
            if (uri.equals(list.get(i).a)) {
                return true;
            }
        }
        return false;
    }

    private void P(Uri uri) {
        C0227c c0227c = this.d.get(uri);
        f fVarK = c0227c.k();
        if (c0227c.l()) {
            return;
        }
        c0227c.A(true);
        if (fVarK == null || fVarK.o) {
            return;
        }
        c0227c.n(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Q() {
        List<h.b> list = this.l.e;
        int size = list.size();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < size; i++) {
            C0227c c0227c = (C0227c) p.s(this.d.get(list.get(i).a));
            if (jElapsedRealtime > c0227c.h) {
                Uri uri = c0227c.a;
                this.m = uri;
                c0227c.q(N(uri));
                return true;
            }
        }
        return false;
    }

    private void R(Uri uri) {
        if (uri.equals(this.m) || !O(uri)) {
            return;
        }
        f fVar = this.n;
        if (fVar == null || !fVar.o) {
            this.m = uri;
            C0227c c0227c = this.d.get(uri);
            f fVar2 = c0227c.d;
            if (fVar2 == null || !fVar2.o) {
                c0227c.q(N(uri));
            } else {
                this.n = fVar2;
                this.k.e(fVar2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean S(Uri uri, androidx.media3.exoplayer.upstream.k.c cVar, boolean z) {
        Iterator<l.b> it = this.e.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            z2 |= !it.next().d(uri, cVar, z);
        }
        return z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X(Uri uri, f fVar) {
        if (uri.equals(this.m)) {
            if (this.n == null) {
                this.o = !fVar.o;
                this.p = fVar.h;
            }
            this.n = fVar;
            this.k.e(fVar);
        }
        Iterator<l.b> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    static /* synthetic */ androidx.media3.exoplayer.upstream.e w(c cVar) {
        cVar.getClass();
        return null;
    }

    @Override // androidx.media3.exoplayer.upstream.m.b
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public void r(o<i> oVar, long j, long j2, boolean z) {
        y yVar = new y(oVar.a, oVar.b, oVar.f(), oVar.d(), j, j2, oVar.b());
        this.c.onLoadTaskConcluded(oVar.a);
        this.h.l(yVar, 4);
    }

    @Override // androidx.media3.exoplayer.upstream.m.b
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public void v(o<i> oVar, long j, long j2) {
        i iVarE = oVar.e();
        boolean z = iVarE instanceof f;
        h hVarE = z ? h.e(iVarE.a) : (h) iVarE;
        this.l = hVarE;
        this.m = hVarE.e.get(0).a;
        this.e.add(new b());
        I(hVarE.d);
        y yVar = new y(oVar.a, oVar.b, oVar.f(), oVar.d(), j, j2, oVar.b());
        C0227c c0227c = this.d.get(this.m);
        if (z) {
            c0227c.y((f) iVarE, yVar);
        } else {
            c0227c.n(false);
        }
        this.c.onLoadTaskConcluded(oVar.a);
        this.h.o(yVar, 4);
    }

    @Override // androidx.media3.exoplayer.upstream.m.b
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public m.c i(o<i> oVar, long j, long j2, IOException iOException, int i) {
        y yVar = new y(oVar.a, oVar.b, oVar.f(), oVar.d(), j, j2, oVar.b());
        long retryDelayMsFor = this.c.getRetryDelayMsFor(new androidx.media3.exoplayer.upstream.k.c(yVar, new b0(oVar.c), iOException, i));
        boolean z = retryDelayMsFor == -9223372036854775807L;
        this.h.s(yVar, oVar.c, iOException, z);
        if (z) {
            this.c.onLoadTaskConcluded(oVar.a);
        }
        return z ? m.g : m.h(false, retryDelayMsFor);
    }

    @Override // androidx.media3.exoplayer.upstream.m.b
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public void o(o<i> oVar, long j, long j2, int i) {
        this.h.u(i == 0 ? new y(oVar.a, oVar.b, j) : new y(oVar.a, oVar.b, oVar.f(), oVar.d(), j, j2, oVar.b()), oVar.c, i);
    }

    @Override // o6.l
    public long a() {
        return this.p;
    }

    @Override // o6.l
    public void b(l.b bVar) {
        p.s(bVar);
        this.e.add(bVar);
    }

    @Override // o6.l
    public void c(Uri uri, l0.a aVar, l.e eVar) {
        this.j = t0.z();
        this.h = aVar;
        this.k = eVar;
        o oVar = new o(this.a.a(4), new c6.k.b().i(uri).b(1).a(), 4, this.b.createPlaylistParser());
        p.y(this.i == null);
        m mVar = this.g != null ? new m((androidx.media3.exoplayer.util.b) this.g.get()) : new m("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        this.i = mVar;
        mVar.n(oVar, this, this.c.getMinimumLoadableRetryCount(oVar.c));
    }

    @Override // o6.l
    public void d(Uri uri) {
        C0227c c0227c = this.d.get(uri);
        if (c0227c != null) {
            c0227c.A(false);
        }
    }

    @Override // o6.l
    public void e(Uri uri) throws IOException {
        this.d.get(uri).s();
    }

    @Override // o6.l
    public h f() {
        return this.l;
    }

    @Override // o6.l
    public void g(Uri uri) {
        this.d.get(uri).n(true);
    }

    @Override // o6.l
    public void h(l.b bVar) {
        this.e.remove(bVar);
    }

    @Override // o6.l
    public boolean j(Uri uri) {
        return this.d.get(uri).m();
    }

    @Override // o6.l
    public boolean k() {
        return this.o;
    }

    @Override // o6.l
    public boolean l(Uri uri, long j) {
        C0227c c0227c = this.d.get(uri);
        if (c0227c != null) {
            return c0227c.h(j);
        }
        return false;
    }

    @Override // o6.l
    public void m() throws IOException {
        m mVar = this.i;
        if (mVar != null) {
            mVar.a();
        }
        Uri uri = this.m;
        if (uri != null) {
            e(uri);
        }
    }

    @Override // o6.l
    public f n(Uri uri, boolean z) {
        f fVarK = this.d.get(uri).k();
        if (fVarK != null && z) {
            R(uri);
            P(uri);
        }
        return fVarK;
    }

    @Override // o6.l
    public void stop() {
        this.m = null;
        this.n = null;
        this.l = null;
        this.p = -9223372036854775807L;
        this.i.l();
        this.i = null;
        Iterator<C0227c> it = this.d.values().iterator();
        while (it.hasNext()) {
            it.next().z();
        }
        this.j.removeCallbacksAndMessages(null);
        this.j = null;
        this.d.clear();
    }

    public c(m6.e eVar, androidx.media3.exoplayer.upstream.k kVar, k kVar2, androidx.media3.exoplayer.upstream.e eVar2, double d, w<androidx.media3.exoplayer.util.b> wVar) {
        this.a = eVar;
        this.b = kVar2;
        this.c = kVar;
        this.f = d;
        this.g = wVar;
        this.e = new CopyOnWriteArrayList<>();
        this.d = new HashMap<>();
        this.p = -9223372036854775807L;
    }
}
