package s6;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import androidx.preference.Preference;
import b7.b0;
import b7.l0;
import b7.y;
import com.google.common.base.z;
import com.google.common.collect.h1;
import e6.w;
import f7.m;
import f7.o;
import h6.q0;
import j6.s;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class c implements l, m.b<o<i>> {
    public static final l.a q = new l.a() { // from class: s6.b
        @Override // s6.l.a
        public final l a(r6.e eVar, f7.k kVar, k kVar2, f7.e eVar2, z zVar) {
            return new c(eVar, kVar, kVar2, eVar2, zVar);
        }
    };
    private final r6.e a;
    private final k b;
    private final f7.k c;
    private final HashMap<Uri, C0302c> d;
    private final CopyOnWriteArrayList<l.b> e;
    private final double f;
    private final z<g7.a> g;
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

        @Override // s6.l.b
        public void d() {
            c.this.e.remove(this);
        }

        @Override // s6.l.b
        public boolean e(Uri uri, f7.k.c cVar, boolean z) {
            C0302c c0302c;
            if (c.this.n == null) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                List<h.b> list = ((h) q0.i(c.this.l)).e;
                int i = 0;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    C0302c c0302c2 = (C0302c) c.this.d.get(list.get(i2).a);
                    if (c0302c2 != null && jElapsedRealtime < c0302c2.h) {
                        i++;
                    }
                }
                f7.k.b bVarA = c.this.c.a(new f7.k.a(1, 0, c.this.l.e.size(), i), cVar);
                if (bVarA != null && bVarA.a == 2 && (c0302c = (C0302c) c.this.d.get(uri)) != null) {
                    return c0302c.j(bVarA.b);
                }
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s6.c$c, reason: collision with other inner class name */
    final class C0302c implements m.b<o<i>> {
        private final Uri a;
        private final m b;
        private final j6.f c;
        private f d;
        private long e;
        private long f;
        private long g;
        private long h;
        private boolean i;
        private IOException j;
        private boolean k;

        public C0302c(Uri uri) {
            this.a = uri;
            this.b = c.this.g != null ? new m((g7.a) c.this.g.get()) : new m("DefaultHlsPlaylistTracker:MediaPlaylist");
            this.c = c.this.a.a(4);
        }

        public static /* synthetic */ void a(C0302c c0302c, Uri uri) {
            c0302c.i = false;
            c0302c.r(uri);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean j(long j) {
            this.h = SystemClock.elapsedRealtime() + j;
            return !this.a.equals(c.this.m) || c.this.Q();
        }

        private Uri k() {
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
                            if (!list.isEmpty() && ((f.d) h1.i(list)).m) {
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

        private void r(Uri uri) {
            o.a<i> aVarA = c.this.b.a(c.this.l, this.d);
            j6.j jVarA = new j6.j.b().i(uri).b(1).a();
            c.w(c.this);
            o oVar = new o(this.c, jVarA, 4, aVarA);
            this.b.m(oVar, this, c.this.c.getMinimumLoadableRetryCount(oVar.c));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s(final Uri uri) {
            this.h = 0L;
            if (this.i || this.b.i() || this.b.h()) {
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime >= this.g) {
                r(uri);
            } else {
                this.i = true;
                c.this.j.postDelayed(new Runnable() { // from class: s6.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        c.C0302c.a(this.a, uri);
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
                    if (jElapsedRealtime - this.f > q0.A1(fVar3.m) * c.this.f) {
                        dVar = new l.d(this.a);
                    }
                }
                if (dVar != null) {
                    this.j = dVar;
                    c.this.S(this.a, new f7.k.c(yVar, new b0(4), dVar, 1), z);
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
            this.g = (jElapsedRealtime + q0.A1(j)) - yVar.f;
            if (this.d.o) {
                return;
            }
            if (this.a.equals(c.this.m) || this.k) {
                s(k());
            }
        }

        public void A(boolean z) {
            this.k = z;
        }

        public f m() {
            return this.d;
        }

        public boolean o() {
            return this.k;
        }

        public boolean p() {
            int i;
            if (this.d == null) {
                return false;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long jMax = Math.max(30000L, q0.A1(this.d.u));
            f fVar = this.d;
            return fVar.o || (i = fVar.d) == 2 || i == 1 || this.e + jMax > jElapsedRealtime;
        }

        public void q(boolean z) {
            s(z ? k() : this.a);
        }

        public void t() throws IOException {
            this.b.maybeThrowError();
            IOException iOException = this.j;
            if (iOException != null) {
                throw iOException;
            }
        }

        @Override // f7.m.b
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public void f(o<i> oVar, long j, long j2, boolean z) {
            y yVar = new y(oVar.a, oVar.b, oVar.d(), oVar.b(), j, j2, oVar.a());
            c.this.c.onLoadTaskConcluded(oVar.a);
            c.this.h.l(yVar, 4);
        }

        @Override // f7.m.b
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public void n(o<i> oVar, long j, long j2) {
            i iVarC = oVar.c();
            y yVar = new y(oVar.a, oVar.b, oVar.d(), oVar.b(), j, j2, oVar.a());
            if (iVarC instanceof f) {
                y((f) iVarC, yVar);
                c.this.h.o(yVar, 4);
            } else {
                this.j = w.c("Loaded playlist has unexpected type.", null);
                c.this.h.s(yVar, 4, this.j, true);
            }
            c.this.c.onLoadTaskConcluded(oVar.a);
        }

        @Override // f7.m.b
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public m.c d(o<i> oVar, long j, long j2, IOException iOException, int i) {
            m.c cVarG;
            y yVar = new y(oVar.a, oVar.b, oVar.d(), oVar.b(), j, j2, oVar.a());
            boolean z = iOException instanceof j.a;
            if ((oVar.d().getQueryParameter("_HLS_msn") != null) || z) {
                int i2 = iOException instanceof s ? ((s) iOException).d : Preference.DEFAULT_ORDER;
                if (z || i2 == 400 || i2 == 503) {
                    this.g = SystemClock.elapsedRealtime();
                    q(false);
                    ((l0.a) q0.i(c.this.h)).s(yVar, oVar.c, iOException, true);
                    return m.f;
                }
            }
            f7.k.c cVar = new f7.k.c(yVar, new b0(oVar.c), iOException, i);
            if (c.this.S(this.a, cVar, false)) {
                long jB = c.this.c.b(cVar);
                cVarG = jB != -9223372036854775807L ? m.g(false, jB) : m.g;
            } else {
                cVarG = m.f;
            }
            boolean zC = cVarG.c();
            c.this.h.s(yVar, oVar.c, iOException, !zC);
            if (!zC) {
                c.this.c.onLoadTaskConcluded(oVar.a);
            }
            return cVarG;
        }

        @Override // f7.m.b
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public void l(o<i> oVar, long j, long j2, int i) {
            c.this.h.u(i == 0 ? new y(oVar.a, oVar.b, j) : new y(oVar.a, oVar.b, oVar.d(), oVar.b(), j, j2, oVar.a()), oVar.c, i);
        }

        public void z() {
            this.b.k();
        }
    }

    public c(r6.e eVar, f7.k kVar, k kVar2, f7.e eVar2, z<g7.a> zVar) {
        this(eVar, kVar, kVar2, eVar2, 3.5d, zVar);
    }

    private void I(List<Uri> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Uri uri = list.get(i);
            this.d.put(uri, new C0302c(uri));
        }
    }

    private static f.C0303f J(f fVar, f fVar2) {
        int i = (int) (fVar2.k - fVar.k);
        List<f.C0303f> list = fVar.r;
        if (i < list.size()) {
            return list.get(i);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public f K(f fVar, f fVar2) {
        if (fVar2.e(fVar)) {
            return fVar2.b(M(fVar, fVar2), L(fVar, fVar2));
        }
        return fVar2.o ? fVar.c() : fVar;
    }

    private int L(f fVar, f fVar2) {
        f.C0303f c0303fJ;
        if (fVar2.i) {
            return fVar2.j;
        }
        f fVar3 = this.n;
        int i = fVar3 != null ? fVar3.j : 0;
        return (fVar == null || (c0303fJ = J(fVar, fVar2)) == null) ? i : (fVar.j + c0303fJ.d) - fVar2.r.get(0).d;
    }

    private long M(f fVar, f fVar2) {
        if (fVar2.p) {
            return fVar2.h;
        }
        f fVar3 = this.n;
        long j = fVar3 != null ? fVar3.h : 0L;
        if (fVar != null) {
            int size = fVar.r.size();
            f.C0303f c0303fJ = J(fVar, fVar2);
            if (c0303fJ != null) {
                return fVar.h + c0303fJ.e;
            }
            if (size == fVar2.k - fVar.k) {
                return fVar.d();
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
        C0302c c0302c = this.d.get(uri);
        f fVarM = c0302c.m();
        if (c0302c.o()) {
            return;
        }
        c0302c.A(true);
        if (fVarM == null || fVarM.o) {
            return;
        }
        c0302c.q(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Q() {
        List<h.b> list = this.l.e;
        int size = list.size();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < size; i++) {
            C0302c c0302c = (C0302c) com.google.common.base.s.s(this.d.get(list.get(i).a));
            if (jElapsedRealtime > c0302c.h) {
                Uri uri = c0302c.a;
                this.m = uri;
                c0302c.s(N(uri));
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
            C0302c c0302c = this.d.get(uri);
            f fVar2 = c0302c.d;
            if (fVar2 == null || !fVar2.o) {
                c0302c.s(N(uri));
            } else {
                this.n = fVar2;
                this.k.j(fVar2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean S(Uri uri, f7.k.c cVar, boolean z) {
        Iterator<l.b> it = this.e.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            z2 |= !it.next().e(uri, cVar, z);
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
            this.k.j(fVar);
        }
        Iterator<l.b> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().d();
        }
    }

    static /* synthetic */ f7.e w(c cVar) {
        cVar.getClass();
        return null;
    }

    @Override // f7.m.b
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public void f(o<i> oVar, long j, long j2, boolean z) {
        y yVar = new y(oVar.a, oVar.b, oVar.d(), oVar.b(), j, j2, oVar.a());
        this.c.onLoadTaskConcluded(oVar.a);
        this.h.l(yVar, 4);
    }

    @Override // f7.m.b
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public void n(o<i> oVar, long j, long j2) {
        i iVarC = oVar.c();
        boolean z = iVarC instanceof f;
        h hVarD = z ? h.d(iVarC.a) : (h) iVarC;
        this.l = hVarD;
        this.m = hVarD.e.get(0).a;
        this.e.add(new b());
        I(hVarD.d);
        y yVar = new y(oVar.a, oVar.b, oVar.d(), oVar.b(), j, j2, oVar.a());
        C0302c c0302c = this.d.get(this.m);
        if (z) {
            c0302c.y((f) iVarC, yVar);
        } else {
            c0302c.q(false);
        }
        this.c.onLoadTaskConcluded(oVar.a);
        this.h.o(yVar, 4);
    }

    @Override // f7.m.b
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public m.c d(o<i> oVar, long j, long j2, IOException iOException, int i) {
        y yVar = new y(oVar.a, oVar.b, oVar.d(), oVar.b(), j, j2, oVar.a());
        long jB = this.c.b(new f7.k.c(yVar, new b0(oVar.c), iOException, i));
        boolean z = jB == -9223372036854775807L;
        this.h.s(yVar, oVar.c, iOException, z);
        if (z) {
            this.c.onLoadTaskConcluded(oVar.a);
        }
        return z ? m.g : m.g(false, jB);
    }

    @Override // f7.m.b
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public void l(o<i> oVar, long j, long j2, int i) {
        this.h.u(i == 0 ? new y(oVar.a, oVar.b, j) : new y(oVar.a, oVar.b, oVar.d(), oVar.b(), j, j2, oVar.a()), oVar.c, i);
    }

    @Override // s6.l
    public long a() {
        return this.p;
    }

    @Override // s6.l
    public void b(l.b bVar) {
        com.google.common.base.s.s(bVar);
        this.e.add(bVar);
    }

    @Override // s6.l
    public void c(Uri uri, l0.a aVar, l.e eVar) {
        this.j = q0.z();
        this.h = aVar;
        this.k = eVar;
        o oVar = new o(this.a.a(4), new j6.j.b().i(uri).b(1).a(), 4, this.b.b());
        com.google.common.base.s.y(this.i == null);
        m mVar = this.g != null ? new m((g7.a) this.g.get()) : new m("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        this.i = mVar;
        mVar.m(oVar, this, this.c.getMinimumLoadableRetryCount(oVar.c));
    }

    @Override // s6.l
    public void e(l.b bVar) {
        this.e.remove(bVar);
    }

    @Override // s6.l
    public void g(Uri uri) {
        C0302c c0302c = this.d.get(uri);
        if (c0302c != null) {
            c0302c.A(false);
        }
    }

    @Override // s6.l
    public void h(Uri uri) throws IOException {
        this.d.get(uri).t();
    }

    @Override // s6.l
    public h i() {
        return this.l;
    }

    @Override // s6.l
    public void j(Uri uri) {
        this.d.get(uri).q(true);
    }

    @Override // s6.l
    public boolean k(Uri uri) {
        return this.d.get(uri).p();
    }

    @Override // s6.l
    public boolean m() {
        return this.o;
    }

    @Override // s6.l
    public boolean o(Uri uri, long j) {
        C0302c c0302c = this.d.get(uri);
        if (c0302c != null) {
            return c0302c.j(j);
        }
        return false;
    }

    @Override // s6.l
    public void p() throws IOException {
        m mVar = this.i;
        if (mVar != null) {
            mVar.maybeThrowError();
        }
        Uri uri = this.m;
        if (uri != null) {
            h(uri);
        }
    }

    @Override // s6.l
    public f q(Uri uri, boolean z) {
        f fVarM = this.d.get(uri).m();
        if (fVarM != null && z) {
            R(uri);
            P(uri);
        }
        return fVarM;
    }

    @Override // s6.l
    public void stop() {
        this.m = null;
        this.n = null;
        this.l = null;
        this.p = -9223372036854775807L;
        this.i.k();
        this.i = null;
        Iterator<C0302c> it = this.d.values().iterator();
        while (it.hasNext()) {
            it.next().z();
        }
        this.j.removeCallbacksAndMessages(null);
        this.j = null;
        this.d.clear();
    }

    public c(r6.e eVar, f7.k kVar, k kVar2, f7.e eVar2, double d, z<g7.a> zVar) {
        this.a = eVar;
        this.b = kVar2;
        this.c = kVar;
        this.f = d;
        this.g = zVar;
        this.e = new CopyOnWriteArrayList<>();
        this.d = new HashMap<>();
        this.p = -9223372036854775807L;
    }
}
