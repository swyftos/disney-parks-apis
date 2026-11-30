package androidx.media3.exoplayer.smoothstreaming;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.media3.common.StreamKey;
import b7.b0;
import b7.c0;
import b7.d0;
import b7.e1;
import b7.j;
import b7.l0;
import b7.m0;
import b7.y;
import com.google.common.base.s;
import com.google.common.base.z;
import e6.r;
import f7.e;
import f7.k;
import f7.m;
import f7.n;
import f7.o;
import h6.q0;
import j6.f;
import j6.x;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import q6.l;
import q6.u;
import q6.w;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class SsMediaSource extends b7.a implements m.b<o<a7.a>> {
    private r A;
    private final boolean h;
    private final Uri i;
    private final f.a j;
    private final b.a k;
    private final j l;
    private final u m;
    private final k n;
    private final long o;
    private final l0.a p;
    private final o.a<? extends a7.a> q;
    private final ArrayList<d> r;
    private z<g7.a> s;
    private f t;
    private m u;
    private n v;
    private x w;
    private long x;
    private a7.a y;
    private Handler z;

    public static final class Factory implements m0 {
        public static final /* synthetic */ int l = 0;
        private final b.a c;
        private final f.a d;
        private j e;
        private e.a f;
        private w g;
        private k h;
        private long i;
        private o.a<? extends a7.a> j;
        private z<g7.a> k;

        public Factory(f.a aVar) {
            this(new androidx.media3.exoplayer.smoothstreaming.a.C0034a(aVar), aVar);
        }

        @Override // b7.d0.a
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public SsMediaSource g(r rVar) {
            s.s(rVar.b);
            o.a bVar = this.j;
            if (bVar == null) {
                bVar = new a7.b();
            }
            List<StreamKey> list = rVar.b.d;
            o.a bVar2 = !list.isEmpty() ? new w6.b(bVar, list) : bVar;
            e.a aVar = this.f;
            if (aVar != null) {
                aVar.a(rVar);
            }
            return new SsMediaSource(rVar, null, this.d, bVar2, this.c, this.e, null, this.g.a(rVar), this.h, this.i, this.k);
        }

        @Override // b7.d0.a
        @Deprecated
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Factory b(boolean z) {
            this.c.b(z);
            return this;
        }

        @Override // b7.d0.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Factory d(e.a aVar) {
            this.f = (e.a) s.s(aVar);
            return this;
        }

        @Override // b7.d0.a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public Factory h(z<g7.a> zVar) {
            this.k = zVar;
            return this;
        }

        @Override // b7.d0.a
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public Factory e(w wVar) {
            this.g = (w) s.t(wVar, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // b7.d0.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public Factory f(k kVar) {
            this.h = (k) s.t(kVar, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // b7.d0.a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public Factory a(g8.s.a aVar) {
            this.c.a((g8.s.a) s.s(aVar));
            return this;
        }

        public Factory(b.a aVar, f.a aVar2) {
            this.c = (b.a) s.s(aVar);
            this.d = aVar2;
            this.k = null;
            this.g = new l();
            this.h = new f7.j();
            this.i = 30000L;
            this.e = new b7.k();
            b(true);
        }
    }

    static {
        e6.s.a("media3.exoplayer.smoothstreaming");
    }

    private void H() {
        e1 e1Var;
        for (int i = 0; i < this.r.size(); i++) {
            this.r.get(i).n(this.y);
        }
        long jMax = Long.MIN_VALUE;
        long jMax2 = Long.MAX_VALUE;
        for (a7.a.b bVar : this.y.f) {
            if (bVar.k > 0) {
                jMax2 = Math.min(jMax2, bVar.e(0));
                jMax = Math.max(jMax, bVar.e(bVar.k - 1) + bVar.c(bVar.k - 1));
            }
        }
        if (jMax2 == Long.MAX_VALUE) {
            long j = this.y.d ? -9223372036854775807L : 0L;
            a7.a aVar = this.y;
            boolean z = aVar.d;
            e1Var = new e1(j, 0L, 0L, 0L, true, z, z, aVar, getMediaItem());
        } else {
            a7.a aVar2 = this.y;
            if (aVar2.d) {
                long j2 = aVar2.h;
                if (j2 != -9223372036854775807L && j2 > 0) {
                    jMax2 = Math.max(jMax2, jMax - j2);
                }
                long j3 = jMax2;
                long j4 = jMax - j3;
                long jU0 = j4 - q0.U0(this.o);
                if (jU0 < 5000000) {
                    jU0 = Math.min(5000000L, j4 / 2);
                }
                e1Var = new e1(-9223372036854775807L, j4, j3, jU0, true, true, true, this.y, getMediaItem());
            } else {
                long j5 = aVar2.g;
                if (j5 == -9223372036854775807L) {
                    j5 = jMax - jMax2;
                }
                long j10 = j5;
                e1Var = new e1(jMax2 + j10, j10, jMax2, 0L, true, false, false, this.y, getMediaItem());
            }
        }
        A(e1Var);
    }

    private void I() {
        if (this.y.d) {
            this.z.postDelayed(new Runnable() { // from class: z6.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.J();
                }
            }, Math.max(0L, (this.x + 5000) - SystemClock.elapsedRealtime()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J() {
        if (this.u.h()) {
            return;
        }
        o oVar = new o(this.t, new j6.j.b().i(this.i).b(1).a(), 4, this.q);
        this.u.m(oVar, this, this.n.getMinimumLoadableRetryCount(oVar.c));
    }

    @Override // b7.a
    protected void B() {
        this.y = this.h ? this.y : null;
        this.t = null;
        this.x = 0L;
        m mVar = this.u;
        if (mVar != null) {
            mVar.k();
            this.u = null;
        }
        Handler handler = this.z;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.z = null;
        }
        this.m.release();
    }

    @Override // f7.m.b
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public void f(o<a7.a> oVar, long j, long j2, boolean z) {
        y yVar = new y(oVar.a, oVar.b, oVar.d(), oVar.b(), j, j2, oVar.a());
        this.n.onLoadTaskConcluded(oVar.a);
        this.p.l(yVar, oVar.c);
    }

    @Override // f7.m.b
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public void n(o<a7.a> oVar, long j, long j2) {
        y yVar = new y(oVar.a, oVar.b, oVar.d(), oVar.b(), j, j2, oVar.a());
        this.n.onLoadTaskConcluded(oVar.a);
        this.p.o(yVar, oVar.c);
        this.y = oVar.c();
        this.x = j - j2;
        H();
        I();
    }

    @Override // f7.m.b
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public m.c d(o<a7.a> oVar, long j, long j2, IOException iOException, int i) {
        y yVar = new y(oVar.a, oVar.b, oVar.d(), oVar.b(), j, j2, oVar.a());
        long jB = this.n.b(new k.c(yVar, new b0(oVar.c), iOException, i));
        m.c cVarG = jB == -9223372036854775807L ? m.g : m.g(false, jB);
        boolean zC = cVarG.c();
        this.p.s(yVar, oVar.c, iOException, !zC);
        if (!zC) {
            this.n.onLoadTaskConcluded(oVar.a);
        }
        return cVarG;
    }

    @Override // f7.m.b
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public void l(o<a7.a> oVar, long j, long j2, int i) {
        this.p.u(i == 0 ? new y(oVar.a, oVar.b, j) : new y(oVar.a, oVar.b, oVar.d(), oVar.b(), j, j2, oVar.a()), oVar.c, i);
    }

    @Override // b7.d0
    public synchronized void c(r rVar) {
        this.A = rVar;
    }

    @Override // b7.d0
    public synchronized r getMediaItem() {
        return this.A;
    }

    @Override // b7.d0
    public void h(c0 c0Var) {
        ((d) c0Var).m();
        this.r.remove(c0Var);
    }

    @Override // b7.d0
    public void maybeThrowSourceInfoRefreshError() throws IOException {
        this.v.maybeThrowError();
    }

    @Override // b7.d0
    public c0 o(d0.b bVar, f7.b bVar2, long j) {
        l0.a aVarU = u(bVar);
        d dVar = new d(this.y, this.k, this.w, this.l, null, this.m, s(bVar), this.n, aVarU, this.v, bVar2, this.s);
        this.r.add(dVar);
        return dVar;
    }

    @Override // b7.a
    protected void z(x xVar) {
        this.w = xVar;
        this.m.c(Looper.myLooper(), x());
        this.m.prepare();
        if (this.h) {
            this.v = new n.a();
            H();
            return;
        }
        this.t = this.j.createDataSource();
        m mVar = this.s != null ? new m((g7.a) this.s.get()) : new m("SsMediaSource");
        this.u = mVar;
        this.v = mVar;
        this.z = q0.z();
        J();
    }

    private SsMediaSource(r rVar, a7.a aVar, f.a aVar2, o.a<? extends a7.a> aVar3, b.a aVar4, j jVar, e eVar, u uVar, k kVar, long j, z<g7.a> zVar) {
        s.y(aVar == null || !aVar.d);
        this.A = rVar;
        r.h hVar = (r.h) s.s(rVar.b);
        this.y = aVar;
        this.i = hVar.a.equals(Uri.EMPTY) ? null : q0.F(hVar.a);
        this.j = aVar2;
        this.q = aVar3;
        this.k = aVar4;
        this.l = jVar;
        this.m = uVar;
        this.n = kVar;
        this.o = j;
        this.s = zVar;
        this.p = u(null);
        this.h = aVar != null;
        this.r = new ArrayList<>();
    }
}
