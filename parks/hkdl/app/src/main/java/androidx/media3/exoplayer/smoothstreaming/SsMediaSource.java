package androidx.media3.exoplayer.smoothstreaming;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.media3.exoplayer.upstream.e;
import androidx.media3.exoplayer.upstream.k;
import androidx.media3.exoplayer.upstream.m;
import androidx.media3.exoplayer.upstream.n;
import androidx.media3.exoplayer.upstream.o;
import b8.s;
import c6.d0;
import c6.g;
import com.google.common.base.p;
import com.google.common.base.w;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import l6.l;
import l6.u;
import x5.r;
import z5.t0;
import z6.b0;
import z6.c0;
import z6.e1;
import z6.j;
import z6.l0;
import z6.m0;
import z6.y;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class SsMediaSource extends z6.a implements m.b<o<x6.a>> {
    private r A;
    private final boolean h;
    private final Uri i;
    private final g.a j;
    private final b.a k;
    private final j l;
    private final u m;
    private final k n;
    private final long o;
    private final l0.a p;
    private final o.a<? extends x6.a> q;
    private final ArrayList<d> r;
    private w<androidx.media3.exoplayer.util.b> s;
    private g t;
    private m u;
    private n v;
    private d0 w;
    private long x;
    private x6.a y;
    private Handler z;

    public static final class Factory implements m0 {
        public static final /* synthetic */ int l = 0;
        private final b.a c;
        private final g.a d;
        private j e;
        private e.a f;
        private l6.w g;
        private k h;
        private long i;
        private o.a<? extends x6.a> j;
        private w<androidx.media3.exoplayer.util.b> k;

        public Factory(g.a aVar) {
            this(new androidx.media3.exoplayer.smoothstreaming.a.C0021a(aVar), aVar);
        }

        @Override // z6.d0.a
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public SsMediaSource g(r rVar) {
            p.s(rVar.b);
            o.a bVar = this.j;
            if (bVar == null) {
                bVar = new x6.b();
            }
            List list = rVar.b.d;
            o.a nVar = !list.isEmpty() ? new s6.n(bVar, list) : bVar;
            e.a aVar = this.f;
            if (aVar != null) {
                aVar.a(rVar);
            }
            return new SsMediaSource(rVar, null, this.d, nVar, this.c, this.e, null, this.g.get(rVar), this.h, this.i, this.k);
        }

        @Override // z6.d0.a
        @Deprecated
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Factory b(boolean z) {
            this.c.b(z);
            return this;
        }

        @Override // z6.d0.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Factory f(e.a aVar) {
            this.f = (e.a) p.s(aVar);
            return this;
        }

        @Override // z6.d0.a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public Factory h(w<androidx.media3.exoplayer.util.b> wVar) {
            this.k = wVar;
            return this;
        }

        @Override // z6.d0.a
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public Factory d(l6.w wVar) {
            this.g = (l6.w) p.t(wVar, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // z6.d0.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public Factory e(k kVar) {
            this.h = (k) p.t(kVar, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // z6.d0.a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public Factory a(s.a aVar) {
            this.c.a((s.a) p.s(aVar));
            return this;
        }

        public Factory(b.a aVar, g.a aVar2) {
            this.c = (b.a) p.s(aVar);
            this.d = aVar2;
            this.k = null;
            this.g = new l();
            this.h = new androidx.media3.exoplayer.upstream.j();
            this.i = 30000L;
            this.e = new z6.k();
            b(true);
        }
    }

    static {
        x5.s.a("media3.exoplayer.smoothstreaming");
    }

    private void L() {
        e1 e1Var;
        for (int i = 0; i < this.r.size(); i++) {
            this.r.get(i).y(this.y);
        }
        long jMax = Long.MIN_VALUE;
        long jMax2 = Long.MAX_VALUE;
        for (x6.a.b bVar : this.y.f) {
            if (bVar.k > 0) {
                jMax2 = Math.min(jMax2, bVar.e(0));
                jMax = Math.max(jMax, bVar.e(bVar.k - 1) + bVar.c(bVar.k - 1));
            }
        }
        if (jMax2 == Long.MAX_VALUE) {
            long j = this.y.d ? -9223372036854775807L : 0L;
            x6.a aVar = this.y;
            boolean z = aVar.d;
            e1Var = new e1(j, 0L, 0L, 0L, true, z, z, aVar, a());
        } else {
            x6.a aVar2 = this.y;
            if (aVar2.d) {
                long j2 = aVar2.h;
                if (j2 != -9223372036854775807L && j2 > 0) {
                    jMax2 = Math.max(jMax2, jMax - j2);
                }
                long j3 = jMax2;
                long j4 = jMax - j3;
                long jU0 = j4 - t0.U0(this.o);
                if (jU0 < 5000000) {
                    jU0 = Math.min(5000000L, j4 / 2);
                }
                e1Var = new e1(-9223372036854775807L, j4, j3, jU0, true, true, true, this.y, a());
            } else {
                long j5 = aVar2.g;
                if (j5 == -9223372036854775807L) {
                    j5 = jMax - jMax2;
                }
                long j10 = j5;
                e1Var = new e1(jMax2 + j10, j10, jMax2, 0L, true, false, false, this.y, a());
            }
        }
        E(e1Var);
    }

    private void M() {
        if (this.y.d) {
            this.z.postDelayed(new Runnable() { // from class: w6.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.N();
                }
            }, Math.max(0L, (this.x + 5000) - SystemClock.elapsedRealtime()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N() {
        if (this.u.i()) {
            return;
        }
        o oVar = new o(this.t, new c6.k.b().i(this.i).b(1).a(), 4, this.q);
        this.u.n(oVar, this, this.n.getMinimumLoadableRetryCount(oVar.c));
    }

    @Override // z6.a
    protected void D(d0 d0Var) {
        this.w = d0Var;
        this.m.j(Looper.myLooper(), B());
        this.m.f();
        if (this.h) {
            this.v = new n.a();
            L();
            return;
        }
        this.t = this.j.createDataSource();
        m mVar = this.s != null ? new m((androidx.media3.exoplayer.util.b) this.s.get()) : new m("SsMediaSource");
        this.u = mVar;
        this.v = mVar;
        this.z = t0.z();
        N();
    }

    @Override // z6.a
    protected void F() {
        this.y = this.h ? this.y : null;
        this.t = null;
        this.x = 0L;
        m mVar = this.u;
        if (mVar != null) {
            mVar.l();
            this.u = null;
        }
        Handler handler = this.z;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.z = null;
        }
        this.m.release();
    }

    @Override // androidx.media3.exoplayer.upstream.m.b
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public void r(o<x6.a> oVar, long j, long j2, boolean z) {
        y yVar = new y(oVar.a, oVar.b, oVar.f(), oVar.d(), j, j2, oVar.b());
        this.n.onLoadTaskConcluded(oVar.a);
        this.p.l(yVar, oVar.c);
    }

    @Override // androidx.media3.exoplayer.upstream.m.b
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public void v(o<x6.a> oVar, long j, long j2) {
        y yVar = new y(oVar.a, oVar.b, oVar.f(), oVar.d(), j, j2, oVar.b());
        this.n.onLoadTaskConcluded(oVar.a);
        this.p.o(yVar, oVar.c);
        this.y = oVar.e();
        this.x = j - j2;
        L();
        M();
    }

    @Override // androidx.media3.exoplayer.upstream.m.b
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public m.c i(o<x6.a> oVar, long j, long j2, IOException iOException, int i) {
        y yVar = new y(oVar.a, oVar.b, oVar.f(), oVar.d(), j, j2, oVar.b());
        long retryDelayMsFor = this.n.getRetryDelayMsFor(new k.c(yVar, new b0(oVar.c), iOException, i));
        m.c cVarH = retryDelayMsFor == -9223372036854775807L ? m.g : m.h(false, retryDelayMsFor);
        boolean zC = cVarH.c();
        this.p.s(yVar, oVar.c, iOException, !zC);
        if (!zC) {
            this.n.onLoadTaskConcluded(oVar.a);
        }
        return cVarH;
    }

    @Override // androidx.media3.exoplayer.upstream.m.b
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public void o(o<x6.a> oVar, long j, long j2, int i) {
        this.p.u(i == 0 ? new y(oVar.a, oVar.b, j) : new y(oVar.a, oVar.b, oVar.f(), oVar.d(), j, j2, oVar.b()), oVar.c, i);
    }

    @Override // z6.d0
    public synchronized r a() {
        return this.A;
    }

    @Override // z6.d0
    public void b(c0 c0Var) {
        ((d) c0Var).v();
        this.r.remove(c0Var);
    }

    @Override // z6.d0
    public c0 c(z6.d0.b bVar, androidx.media3.exoplayer.upstream.b bVar2, long j) {
        l0.a aVarY = y(bVar);
        d dVar = new d(this.y, this.k, this.w, this.l, null, this.m, w(bVar), this.n, aVarY, this.v, bVar2, this.s);
        this.r.add(dVar);
        return dVar;
    }

    @Override // z6.d0
    public synchronized void d(r rVar) {
        this.A = rVar;
    }

    @Override // z6.d0
    public void g() throws IOException {
        this.v.a();
    }

    private SsMediaSource(r rVar, x6.a aVar, g.a aVar2, o.a<? extends x6.a> aVar3, b.a aVar4, j jVar, e eVar, u uVar, k kVar, long j, w<androidx.media3.exoplayer.util.b> wVar) {
        p.y(aVar == null || !aVar.d);
        this.A = rVar;
        r.h hVar = (r.h) p.s(rVar.b);
        this.y = aVar;
        this.i = hVar.a.equals(Uri.EMPTY) ? null : t0.F(hVar.a);
        this.j = aVar2;
        this.q = aVar3;
        this.k = aVar4;
        this.l = jVar;
        this.m = uVar;
        this.n = kVar;
        this.o = j;
        this.s = wVar;
        this.p = y(null);
        this.h = aVar != null;
        this.r = new ArrayList<>();
    }
}
