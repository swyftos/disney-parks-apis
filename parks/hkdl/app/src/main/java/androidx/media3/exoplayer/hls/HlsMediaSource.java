package androidx.media3.exoplayer.hls;

import android.os.Looper;
import b8.s;
import c6.d0;
import com.google.common.base.p;
import com.google.common.base.w;
import java.io.IOException;
import java.util.List;
import l6.u;
import x5.r;
import z5.t0;
import z6.c0;
import z6.e1;
import z6.l0;
import z6.m0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class HlsMediaSource extends z6.a implements o6.l.e {
    private final m6.f h;
    private final m6.e i;
    private final z6.j j;
    private final u k;
    private final androidx.media3.exoplayer.upstream.k l;
    private final boolean m;
    private final int n;
    private final boolean o;
    private final o6.l p;
    private final long q;
    private final long r;
    private final w<androidx.media3.exoplayer.util.b> s;
    private r.g t;
    private d0 u;
    private r v;

    public static final class Factory implements m0 {
        public static final /* synthetic */ int t = 0;
        private final m6.e c;
        private m6.f d;
        private s.a e;
        private boolean f;
        private int g;
        private o6.k h;
        private o6.l.a i;
        private z6.j j;
        private androidx.media3.exoplayer.upstream.e.a k;
        private l6.w l;
        private androidx.media3.exoplayer.upstream.k m;
        private w<androidx.media3.exoplayer.util.b> n;
        private boolean o;
        private int p;
        private boolean q;
        private long r;
        private long s;

        public Factory(c6.g.a aVar) {
            this(new m6.b(aVar));
        }

        @Override // z6.d0.a
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public HlsMediaSource g(r rVar) {
            p.s(rVar.b);
            if (this.d == null) {
                this.d = new m6.d();
            }
            s.a aVar = this.e;
            if (aVar != null) {
                this.d.a(aVar);
            }
            this.d.b(this.f);
            this.d.c(this.g);
            m6.f fVar = this.d;
            o6.k kVar = this.h;
            List list = rVar.b.d;
            o6.k eVar = !list.isEmpty() ? new o6.e(kVar, list) : kVar;
            androidx.media3.exoplayer.upstream.e.a aVar2 = this.k;
            if (aVar2 != null) {
                aVar2.a(rVar);
            }
            m6.e eVar2 = this.c;
            z6.j jVar = this.j;
            u uVar = this.l.get(rVar);
            androidx.media3.exoplayer.upstream.k kVar2 = this.m;
            return new HlsMediaSource(rVar, eVar2, fVar, jVar, null, uVar, kVar2, this.i.a(this.c, kVar2, eVar, null, this.n), this.r, this.o, this.p, this.q, this.s, this.n);
        }

        @Override // z6.d0.a
        @Deprecated
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Factory b(boolean z) {
            this.f = z;
            return this;
        }

        @Override // z6.d0.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Factory c(int i) {
            this.g = i;
            return this;
        }

        @Override // z6.d0.a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public Factory f(androidx.media3.exoplayer.upstream.e.a aVar) {
            this.k = (androidx.media3.exoplayer.upstream.e.a) p.s(aVar);
            return this;
        }

        @Override // z6.d0.a
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public Factory h(w<androidx.media3.exoplayer.util.b> wVar) {
            this.n = wVar;
            return this;
        }

        @Override // z6.d0.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public Factory d(l6.w wVar) {
            this.l = (l6.w) p.t(wVar, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        public Factory o(m6.f fVar) {
            this.d = fVar;
            return this;
        }

        @Override // z6.d0.a
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public Factory e(androidx.media3.exoplayer.upstream.k kVar) {
            this.m = (androidx.media3.exoplayer.upstream.k) p.t(kVar, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        public Factory q(o6.k kVar) {
            this.h = (o6.k) p.t(kVar, "HlsMediaSource.Factory#setPlaylistParserFactory no longer handles null by instantiating a new DefaultHlsPlaylistParserFactory. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // z6.d0.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public Factory a(s.a aVar) {
            this.e = aVar;
            return this;
        }

        public Factory(m6.e eVar) {
            this.c = (m6.e) p.s(eVar);
            this.l = new l6.l();
            this.h = new o6.a();
            this.i = o6.c.q;
            this.m = new androidx.media3.exoplayer.upstream.j();
            this.j = new z6.k();
            this.n = null;
            this.p = 1;
            this.r = -9223372036854775807L;
            this.o = true;
            b(true);
        }
    }

    static {
        x5.s.a("media3.exoplayer.hls");
    }

    private e1 G(o6.f fVar, long j, long j2, d dVar) {
        long jA = fVar.h - this.p.a();
        long j3 = fVar.o ? jA + fVar.u : -9223372036854775807L;
        long jK = K(fVar);
        long j4 = this.t.a;
        N(fVar, t0.p(j4 != -9223372036854775807L ? t0.U0(j4) : M(fVar, jK), jK, fVar.u + jK));
        return new e1(j, j2, -9223372036854775807L, j3, fVar.u, jA, L(fVar, jK), true, !fVar.o, fVar.d == 2 && fVar.f, dVar, a(), this.t);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002e  */
    private e1 H(o6.f fVar, long j, long j2, d dVar) {
        long j3;
        if (fVar.e == -9223372036854775807L || fVar.r.isEmpty()) {
            j3 = 0;
        } else if (fVar.g) {
            j3 = fVar.e;
        } else {
            long j4 = fVar.e;
            if (j4 == fVar.u) {
                j3 = fVar.e;
            } else {
                j3 = J(fVar.r, j4).e;
            }
        }
        long j5 = j3;
        long j10 = fVar.u;
        return new e1(j, j2, -9223372036854775807L, j10, j10, 0L, j5, true, false, true, dVar, a(), null);
    }

    private static o6.f.d I(List<o6.f.d> list, long j) {
        o6.f.d dVar = null;
        for (int i = 0; i < list.size(); i++) {
            o6.f.d dVar2 = list.get(i);
            long j2 = dVar2.e;
            if (j2 > j || !dVar2.l) {
                if (j2 > j) {
                    break;
                }
            } else {
                dVar = dVar2;
            }
        }
        return dVar;
    }

    private static o6.f.C0228f J(List<o6.f.C0228f> list, long j) {
        return list.get(t0.e(list, Long.valueOf(j), true, true));
    }

    private long K(o6.f fVar) {
        if (fVar.p) {
            return t0.U0(t0.j0(this.q)) - fVar.e();
        }
        return 0L;
    }

    private long L(o6.f fVar, long j) {
        long jU0 = fVar.e;
        if (jU0 == -9223372036854775807L) {
            jU0 = (fVar.u + j) - t0.U0(this.t.a);
        }
        if (fVar.g) {
            return jU0;
        }
        o6.f.d dVarI = I(fVar.s, jU0);
        if (dVarI != null) {
            return dVarI.e;
        }
        if (fVar.r.isEmpty()) {
            return 0L;
        }
        o6.f.C0228f c0228fJ = J(fVar.r, jU0);
        o6.f.d dVarI2 = I(c0228fJ.m, jU0);
        return dVarI2 != null ? dVarI2.e : c0228fJ.e;
    }

    private static long M(o6.f fVar, long j) {
        long j2;
        o6.f.h hVar = fVar.v;
        long j3 = fVar.e;
        if (j3 != -9223372036854775807L) {
            j2 = fVar.u - j3;
        } else {
            long j4 = hVar.d;
            if (j4 == -9223372036854775807L || fVar.n == -9223372036854775807L) {
                long j5 = hVar.c;
                j2 = j5 != -9223372036854775807L ? j5 : fVar.m * 3;
            } else {
                j2 = j4;
            }
        }
        return j2 + j;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002a  */
    private void N(o6.f fVar, long j) {
        boolean z;
        r.g gVar = a().d;
        if (gVar.d == -3.4028235E38f && gVar.e == -3.4028235E38f) {
            o6.f.h hVar = fVar.v;
            if (hVar.c == -9223372036854775807L && hVar.d == -9223372036854775807L) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        this.t = this.t.a().k(t0.F1(j)).j(z ? 1.0f : this.t.d).h(z ? 1.0f : this.t.e).f();
    }

    @Override // z6.a
    protected void D(d0 d0Var) {
        this.u = d0Var;
        this.k.j((Looper) p.s(Looper.myLooper()), B());
        this.k.f();
        this.p.c(((r.h) p.s(a().b)).a, y(null), this);
    }

    @Override // z6.a
    protected void F() {
        this.p.stop();
        this.k.release();
    }

    @Override // z6.d0
    public synchronized r a() {
        return this.v;
    }

    @Override // z6.d0
    public void b(c0 c0Var) {
        ((h) c0Var).E();
    }

    @Override // z6.d0
    public c0 c(z6.d0.b bVar, androidx.media3.exoplayer.upstream.b bVar2, long j) {
        l0.a aVarY = y(bVar);
        return new h(this.h, this.p, this.i, this.u, null, this.k, w(bVar), this.l, aVarY, bVar2, this.j, this.m, this.n, this.o, B(), this.r, this.s);
    }

    @Override // z6.d0
    public synchronized void d(r rVar) {
        this.v = rVar;
    }

    @Override // o6.l.e
    public void e(o6.f fVar) {
        HlsMediaSource hlsMediaSource;
        e1 e1VarH;
        long jF1 = fVar.p ? t0.F1(fVar.h) : -9223372036854775807L;
        int i = fVar.d;
        long j = (i == 2 || i == 1) ? jF1 : -9223372036854775807L;
        d dVar = new d((o6.h) p.s(this.p.f()), fVar);
        if (this.p.k()) {
            hlsMediaSource = this;
            e1VarH = hlsMediaSource.G(fVar, j, jF1, dVar);
        } else {
            hlsMediaSource = this;
            e1VarH = hlsMediaSource.H(fVar, j, jF1, dVar);
        }
        hlsMediaSource.E(e1VarH);
    }

    @Override // z6.d0
    public void g() throws IOException {
        this.p.m();
    }

    private HlsMediaSource(r rVar, m6.e eVar, m6.f fVar, z6.j jVar, androidx.media3.exoplayer.upstream.e eVar2, u uVar, androidx.media3.exoplayer.upstream.k kVar, o6.l lVar, long j, boolean z, int i, boolean z2, long j2, w<androidx.media3.exoplayer.util.b> wVar) {
        this.v = rVar;
        this.t = rVar.d;
        this.i = eVar;
        this.h = fVar;
        this.j = jVar;
        this.k = uVar;
        this.l = kVar;
        this.p = lVar;
        this.q = j;
        this.m = z;
        this.n = i;
        this.o = z2;
        this.r = j2;
        this.s = wVar;
    }
}
