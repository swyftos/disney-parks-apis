package androidx.media3.exoplayer.hls;

import android.os.Looper;
import androidx.media3.common.StreamKey;
import b7.c0;
import b7.d0;
import b7.e1;
import b7.l0;
import b7.m0;
import com.google.common.base.z;
import e6.r;
import g8.s;
import h6.q0;
import j6.x;
import java.io.IOException;
import java.util.List;
import q6.u;
import q6.w;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class HlsMediaSource extends b7.a implements s6.l.e {
    private final r6.f h;
    private final r6.e i;
    private final b7.j j;
    private final u k;
    private final f7.k l;
    private final boolean m;
    private final int n;
    private final boolean o;
    private final s6.l p;
    private final long q;
    private final long r;
    private final z<g7.a> s;
    private r.g t;
    private x u;
    private r v;

    public static final class Factory implements m0 {
        public static final /* synthetic */ int t = 0;
        private final r6.e c;
        private r6.f d;
        private s.a e;
        private boolean f;
        private int g;
        private s6.k h;
        private s6.l.a i;
        private b7.j j;
        private f7.e.a k;
        private w l;
        private f7.k m;
        private z<g7.a> n;
        private boolean o;
        private int p;
        private boolean q;
        private long r;
        private long s;

        public Factory(j6.f.a aVar) {
            this(new r6.b(aVar));
        }

        @Override // b7.d0.a
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public HlsMediaSource g(r rVar) {
            com.google.common.base.s.s(rVar.b);
            if (this.d == null) {
                this.d = new r6.d();
            }
            s.a aVar = this.e;
            if (aVar != null) {
                this.d.a(aVar);
            }
            this.d.b(this.f);
            this.d.c(this.g);
            r6.f fVar = this.d;
            s6.k kVar = this.h;
            List<StreamKey> list = rVar.b.d;
            s6.k eVar = !list.isEmpty() ? new s6.e(kVar, list) : kVar;
            f7.e.a aVar2 = this.k;
            if (aVar2 != null) {
                aVar2.a(rVar);
            }
            r6.e eVar2 = this.c;
            b7.j jVar = this.j;
            u uVarA = this.l.a(rVar);
            f7.k kVar2 = this.m;
            return new HlsMediaSource(rVar, eVar2, fVar, jVar, null, uVarA, kVar2, this.i.a(this.c, kVar2, eVar, null, this.n), this.r, this.o, this.p, this.q, this.s, this.n);
        }

        @Override // b7.d0.a
        @Deprecated
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Factory b(boolean z) {
            this.f = z;
            return this;
        }

        @Override // b7.d0.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Factory c(int i) {
            this.g = i;
            return this;
        }

        @Override // b7.d0.a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public Factory d(f7.e.a aVar) {
            this.k = (f7.e.a) com.google.common.base.s.s(aVar);
            return this;
        }

        @Override // b7.d0.a
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public Factory h(z<g7.a> zVar) {
            this.n = zVar;
            return this;
        }

        @Override // b7.d0.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public Factory e(w wVar) {
            this.l = (w) com.google.common.base.s.t(wVar, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // b7.d0.a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public Factory f(f7.k kVar) {
            this.m = (f7.k) com.google.common.base.s.t(kVar, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // b7.d0.a
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public Factory a(s.a aVar) {
            this.e = aVar;
            return this;
        }

        public Factory(r6.e eVar) {
            this.c = (r6.e) com.google.common.base.s.s(eVar);
            this.l = new q6.l();
            this.h = new s6.a();
            this.i = s6.c.q;
            this.m = new f7.j();
            this.j = new b7.k();
            this.n = null;
            this.p = 1;
            this.r = -9223372036854775807L;
            this.o = true;
            b(true);
        }
    }

    static {
        e6.s.a("media3.exoplayer.hls");
    }

    private e1 C(s6.f fVar, long j, long j2, d dVar) {
        long jA = fVar.h - this.p.a();
        long j3 = fVar.o ? jA + fVar.u : -9223372036854775807L;
        long jG = G(fVar);
        long j4 = this.t.a;
        J(fVar, q0.p(j4 != -9223372036854775807L ? q0.U0(j4) : I(fVar, jG), jG, fVar.u + jG));
        return new e1(j, j2, -9223372036854775807L, j3, fVar.u, jA, H(fVar, jG), true, !fVar.o, fVar.d == 2 && fVar.f, dVar, getMediaItem(), this.t);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002e  */
    private e1 D(s6.f fVar, long j, long j2, d dVar) {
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
                j3 = F(fVar.r, j4).e;
            }
        }
        long j5 = j3;
        long j10 = fVar.u;
        return new e1(j, j2, -9223372036854775807L, j10, j10, 0L, j5, true, false, true, dVar, getMediaItem(), null);
    }

    private static s6.f.d E(List<s6.f.d> list, long j) {
        s6.f.d dVar = null;
        for (int i = 0; i < list.size(); i++) {
            s6.f.d dVar2 = list.get(i);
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

    private static s6.f.C0303f F(List<s6.f.C0303f> list, long j) {
        return list.get(q0.f(list, Long.valueOf(j), true, true));
    }

    private long G(s6.f fVar) {
        if (fVar.p) {
            return q0.U0(q0.j0(this.q)) - fVar.d();
        }
        return 0L;
    }

    private long H(s6.f fVar, long j) {
        long jU0 = fVar.e;
        if (jU0 == -9223372036854775807L) {
            jU0 = (fVar.u + j) - q0.U0(this.t.a);
        }
        if (fVar.g) {
            return jU0;
        }
        s6.f.d dVarE = E(fVar.s, jU0);
        if (dVarE != null) {
            return dVarE.e;
        }
        if (fVar.r.isEmpty()) {
            return 0L;
        }
        s6.f.C0303f c0303fF = F(fVar.r, jU0);
        s6.f.d dVarE2 = E(c0303fF.m, jU0);
        return dVarE2 != null ? dVarE2.e : c0303fF.e;
    }

    private static long I(s6.f fVar, long j) {
        long j2;
        s6.f.h hVar = fVar.v;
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
    private void J(s6.f fVar, long j) {
        boolean z;
        r.g gVar = getMediaItem().d;
        if (gVar.d == -3.4028235E38f && gVar.e == -3.4028235E38f) {
            s6.f.h hVar = fVar.v;
            if (hVar.c == -9223372036854775807L && hVar.d == -9223372036854775807L) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        this.t = this.t.a().k(q0.A1(j)).j(z ? 1.0f : this.t.d).h(z ? 1.0f : this.t.e).f();
    }

    @Override // b7.a
    protected void B() {
        this.p.stop();
        this.k.release();
    }

    @Override // b7.d0
    public synchronized void c(r rVar) {
        this.v = rVar;
    }

    @Override // b7.d0
    public synchronized r getMediaItem() {
        return this.v;
    }

    @Override // b7.d0
    public void h(c0 c0Var) {
        ((h) c0Var).u();
    }

    @Override // s6.l.e
    public void j(s6.f fVar) {
        HlsMediaSource hlsMediaSource;
        e1 e1VarD;
        long jA1 = fVar.p ? q0.A1(fVar.h) : -9223372036854775807L;
        int i = fVar.d;
        long j = (i == 2 || i == 1) ? jA1 : -9223372036854775807L;
        d dVar = new d((s6.h) com.google.common.base.s.s(this.p.i()), fVar);
        if (this.p.m()) {
            hlsMediaSource = this;
            e1VarD = hlsMediaSource.C(fVar, j, jA1, dVar);
        } else {
            hlsMediaSource = this;
            e1VarD = hlsMediaSource.D(fVar, j, jA1, dVar);
        }
        hlsMediaSource.A(e1VarD);
    }

    @Override // b7.d0
    public void maybeThrowSourceInfoRefreshError() throws IOException {
        this.p.p();
    }

    @Override // b7.d0
    public c0 o(d0.b bVar, f7.b bVar2, long j) {
        l0.a aVarU = u(bVar);
        return new h(this.h, this.p, this.i, this.u, null, this.k, s(bVar), this.l, aVarU, bVar2, this.j, this.m, this.n, this.o, x(), this.r, this.s);
    }

    @Override // b7.a
    protected void z(x xVar) {
        this.u = xVar;
        this.k.c((Looper) com.google.common.base.s.s(Looper.myLooper()), x());
        this.k.prepare();
        this.p.c(((r.h) com.google.common.base.s.s(getMediaItem().b)).a, u(null), this);
    }

    private HlsMediaSource(r rVar, r6.e eVar, r6.f fVar, b7.j jVar, f7.e eVar2, u uVar, f7.k kVar, s6.l lVar, long j, boolean z, int i, boolean z2, long j2, z<g7.a> zVar) {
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
        this.s = zVar;
    }
}
