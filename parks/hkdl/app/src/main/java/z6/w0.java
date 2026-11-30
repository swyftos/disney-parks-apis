package z6;

import android.net.Uri;
import android.os.Looper;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import g6.k2;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class w0 extends z6.a implements v0.d {
    private final c6.g.a h;
    private final q0.a i;
    private final l6.u j;
    private final androidx.media3.exoplayer.upstream.k k;
    private final int l;
    private final boolean m;
    private final int n;
    private final androidx.media3.common.a o;
    private final com.google.common.base.w<androidx.media3.exoplayer.util.b> p;
    private boolean q;
    private long r;
    private boolean s;
    private boolean t;
    private boolean u;
    private c6.d0 v;
    private x5.r w;
    private c x;

    class a extends w {
        a(x5.d0 d0Var) {
            super(d0Var);
        }

        @Override // z6.w
        public x5.d0.b g(int i, x5.d0.b bVar, boolean z) {
            super.g(i, bVar, z);
            bVar.f = true;
            return bVar;
        }

        @Override // z6.w
        public x5.d0.c o(int i, x5.d0.c cVar, long j) {
            super.o(i, cVar, j);
            cVar.k = true;
            return cVar;
        }
    }

    public static final class b implements m0 {
        private final c6.g.a c;
        private q0.a d;
        private l6.w e;
        private androidx.media3.exoplayer.upstream.k f;
        private int g;
        private com.google.common.base.w<androidx.media3.exoplayer.util.b> h;
        private int i;
        private androidx.media3.common.a j;
        private boolean k;

        public b(c6.g.a aVar) {
            this(aVar, new e7.n());
        }

        public static /* synthetic */ q0 i(e7.v vVar, k2 k2Var) {
            return new d(vVar);
        }

        @Override // z6.d0.a
        public d0.a h(com.google.common.base.w<androidx.media3.exoplayer.util.b> wVar) {
            this.h = wVar;
            return this;
        }

        @Override // z6.d0.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public w0 g(x5.r rVar) {
            com.google.common.base.p.s(rVar.b);
            return new w0(rVar, this.c, this.d, this.e.get(rVar), this.f, this.g, this.k, this.i, this.j, this.h, null);
        }

        b k(int i, androidx.media3.common.a aVar) {
            this.i = i;
            this.j = (androidx.media3.common.a) com.google.common.base.p.s(aVar);
            return this;
        }

        @Override // z6.d0.a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public b d(l6.w wVar) {
            this.e = (l6.w) com.google.common.base.p.t(wVar, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // z6.d0.a
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public b e(androidx.media3.exoplayer.upstream.k kVar) {
            this.f = (androidx.media3.exoplayer.upstream.k) com.google.common.base.p.t(kVar, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        public b n(boolean z) {
            this.k = z;
            return this;
        }

        public b(c6.g.a aVar, final e7.v vVar) {
            this(aVar, new q0.a() { // from class: z6.x0
                @Override // z6.q0.a
                public final q0 a(k2 k2Var) {
                    return w0.b.i(vVar, k2Var);
                }
            });
        }

        public b(c6.g.a aVar, q0.a aVar2) {
            this(aVar, aVar2, new l6.l(), new androidx.media3.exoplayer.upstream.j(), BmLocated.ALIGN_TOP);
        }

        public b(c6.g.a aVar, q0.a aVar2, l6.w wVar, androidx.media3.exoplayer.upstream.k kVar, int i) {
            this.c = aVar;
            this.d = aVar2;
            this.e = wVar;
            this.f = kVar;
            this.g = i;
        }
    }

    public interface c {
        void b(d0 d0Var, e7.n0 n0Var);
    }

    /* synthetic */ w0(x5.r rVar, c6.g.a aVar, q0.a aVar2, l6.u uVar, androidx.media3.exoplayer.upstream.k kVar, int i, boolean z, int i2, androidx.media3.common.a aVar3, com.google.common.base.w wVar, a aVar4) {
        this(rVar, aVar, aVar2, uVar, kVar, i, z, i2, aVar3, wVar);
    }

    private x5.r.h H() {
        return (x5.r.h) com.google.common.base.p.s(a().b);
    }

    private void I() {
        x5.d0 e1Var = new e1(this.r, this.s, false, this.t, null, a());
        if (this.q) {
            e1Var = new a(e1Var);
        }
        E(e1Var);
    }

    @Override // z6.a
    protected void D(c6.d0 d0Var) {
        this.v = d0Var;
        this.j.j((Looper) com.google.common.base.p.s(Looper.myLooper()), B());
        this.j.f();
        I();
    }

    @Override // z6.a
    protected void F() {
        this.j.release();
    }

    public void G() {
        this.x = null;
    }

    public void J(c cVar) {
        this.x = cVar;
    }

    @Override // z6.d0
    public synchronized x5.r a() {
        return this.w;
    }

    @Override // z6.d0
    public void b(c0 c0Var) {
        ((v0) c0Var).g0();
    }

    @Override // z6.d0
    public c0 c(d0.b bVar, androidx.media3.exoplayer.upstream.b bVar2, long j) {
        c6.g gVarCreateDataSource = this.h.createDataSource();
        c6.d0 d0Var = this.v;
        if (d0Var != null) {
            gVarCreateDataSource.addTransferListener(d0Var);
        }
        x5.r.h hVarH = H();
        Uri uri = hVarH.a;
        q0 q0VarA = this.i.a(B());
        l6.u uVar = this.j;
        l6.t.a aVarW = w(bVar);
        androidx.media3.exoplayer.upstream.k kVar = this.k;
        l0.a aVarY = y(bVar);
        String str = hVarH.e;
        int i = this.l;
        boolean z = this.m;
        int i2 = this.n;
        androidx.media3.common.a aVar = this.o;
        long jU0 = z5.t0.U0(hVarH.i);
        com.google.common.base.w<androidx.media3.exoplayer.util.b> wVar = this.p;
        return new v0(uri, gVarCreateDataSource, q0VarA, uVar, aVarW, kVar, aVarY, this, bVar2, str, i, z, i2, aVar, jU0, wVar != null ? (androidx.media3.exoplayer.util.b) wVar.get() : null);
    }

    @Override // z6.d0
    public synchronized void d(x5.r rVar) {
        this.w = rVar;
    }

    @Override // z6.d0
    public void g() {
    }

    @Override // z6.v0.d
    public void t(long j, e7.n0 n0Var, boolean z) {
        if (this.u && n0Var.f()) {
            return;
        }
        this.u = !n0Var.f();
        if (j == -9223372036854775807L) {
            j = this.r;
        }
        boolean zD = n0Var.d();
        if (!this.q && this.r == j && this.s == zD && this.t == z) {
            return;
        }
        this.r = j;
        this.s = zD;
        this.t = z;
        this.q = false;
        I();
        c cVar = this.x;
        if (cVar != null) {
            cVar.b(this, n0Var);
        }
    }

    private w0(x5.r rVar, c6.g.a aVar, q0.a aVar2, l6.u uVar, androidx.media3.exoplayer.upstream.k kVar, int i, boolean z, int i2, androidx.media3.common.a aVar3, com.google.common.base.w<androidx.media3.exoplayer.util.b> wVar) {
        this.w = rVar;
        this.h = aVar;
        this.i = aVar2;
        this.j = uVar;
        this.k = kVar;
        this.l = i;
        this.m = z;
        this.o = aVar3;
        this.n = i2;
        this.q = true;
        this.r = -9223372036854775807L;
        this.p = wVar;
    }
}
