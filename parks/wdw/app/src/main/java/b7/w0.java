package b7;

import android.net.Uri;
import android.os.Looper;
import m6.k2;

/* JADX INFO: loaded from: classes13.dex */
public final class w0 extends b7.a implements v0.d {
    private final j6.f.a h;
    private final q0.a i;
    private final q6.u j;
    private final f7.k k;
    private final int l;
    private final boolean m;
    private final int n;
    private final androidx.media3.common.a o;
    private final com.google.common.base.z<g7.a> p;
    private boolean q;
    private long r;
    private boolean s;
    private boolean t;
    private boolean u;
    private j6.x v;
    private e6.r w;

    class a extends w {
        a(e6.d0 d0Var) {
            super(d0Var);
        }

        @Override // b7.w, e6.d0
        public e6.d0.b g(int i, e6.d0.b bVar, boolean z) {
            super.g(i, bVar, z);
            bVar.f = true;
            return bVar;
        }

        @Override // b7.w, e6.d0
        public e6.d0.c o(int i, e6.d0.c cVar, long j) {
            super.o(i, cVar, j);
            cVar.k = true;
            return cVar;
        }
    }

    public static final class b implements m0 {
        private final j6.f.a c;
        private q0.a d;
        private q6.w e;
        private f7.k f;
        private int g;
        private com.google.common.base.z<g7.a> h;
        private int i;
        private androidx.media3.common.a j;
        private boolean k;

        public b(j6.f.a aVar) {
            this(aVar, new j7.n());
        }

        public static /* synthetic */ q0 i(j7.v vVar, k2 k2Var) {
            return new d(vVar);
        }

        @Override // b7.d0.a
        public d0.a h(com.google.common.base.z<g7.a> zVar) {
            this.h = zVar;
            return this;
        }

        @Override // b7.d0.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public w0 g(e6.r rVar) {
            com.google.common.base.s.s(rVar.b);
            return new w0(rVar, this.c, this.d, this.e.a(rVar), this.f, this.g, this.k, this.i, this.j, this.h, null);
        }

        b k(int i, androidx.media3.common.a aVar) {
            this.i = i;
            this.j = (androidx.media3.common.a) com.google.common.base.s.s(aVar);
            return this;
        }

        @Override // b7.d0.a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public b e(q6.w wVar) {
            this.e = (q6.w) com.google.common.base.s.t(wVar, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // b7.d0.a
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public b f(f7.k kVar) {
            this.f = (f7.k) com.google.common.base.s.t(kVar, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        public b n(boolean z) {
            this.k = z;
            return this;
        }

        public b(j6.f.a aVar, final j7.v vVar) {
            this(aVar, new q0.a() { // from class: b7.x0
                @Override // b7.q0.a
                public final q0 a(k2 k2Var) {
                    return w0.b.i(vVar, k2Var);
                }
            });
        }

        public b(j6.f.a aVar, q0.a aVar2) {
            this(aVar, aVar2, new q6.l(), new f7.j(), 1048576);
        }

        public b(j6.f.a aVar, q0.a aVar2, q6.w wVar, f7.k kVar, int i) {
            this.c = aVar;
            this.d = aVar2;
            this.e = wVar;
            this.f = kVar;
            this.g = i;
        }
    }

    /* synthetic */ w0(e6.r rVar, j6.f.a aVar, q0.a aVar2, q6.u uVar, f7.k kVar, int i, boolean z, int i2, androidx.media3.common.a aVar3, com.google.common.base.z zVar, a aVar4) {
        this(rVar, aVar, aVar2, uVar, kVar, i, z, i2, aVar3, zVar);
    }

    private e6.r.h C() {
        return (e6.r.h) com.google.common.base.s.s(getMediaItem().b);
    }

    private void D() {
        e6.d0 e1Var = new e1(this.r, this.s, false, this.t, null, getMediaItem());
        if (this.q) {
            e1Var = new a(e1Var);
        }
        A(e1Var);
    }

    @Override // b7.a
    protected void B() {
        this.j.release();
    }

    @Override // b7.d0
    public synchronized void c(e6.r rVar) {
        this.w = rVar;
    }

    @Override // b7.v0.d
    public void g(long j, j7.n0 n0Var, boolean z) {
        if (this.u && n0Var.b()) {
            return;
        }
        this.u = !n0Var.b();
        if (j == -9223372036854775807L) {
            j = this.r;
        }
        boolean zIsSeekable = n0Var.isSeekable();
        if (!this.q && this.r == j && this.s == zIsSeekable && this.t == z) {
            return;
        }
        this.r = j;
        this.s = zIsSeekable;
        this.t = z;
        this.q = false;
        D();
    }

    @Override // b7.d0
    public synchronized e6.r getMediaItem() {
        return this.w;
    }

    @Override // b7.d0
    public void h(c0 c0Var) {
        ((v0) c0Var).T();
    }

    @Override // b7.d0
    public void maybeThrowSourceInfoRefreshError() {
    }

    @Override // b7.d0
    public c0 o(d0.b bVar, f7.b bVar2, long j) {
        j6.f fVarCreateDataSource = this.h.createDataSource();
        j6.x xVar = this.v;
        if (xVar != null) {
            fVarCreateDataSource.a(xVar);
        }
        e6.r.h hVarC = C();
        Uri uri = hVarC.a;
        q0 q0VarA = this.i.a(x());
        q6.u uVar = this.j;
        q6.t.a aVarS = s(bVar);
        f7.k kVar = this.k;
        l0.a aVarU = u(bVar);
        String str = hVarC.e;
        int i = this.l;
        boolean z = this.m;
        int i2 = this.n;
        androidx.media3.common.a aVar = this.o;
        long jU0 = h6.q0.U0(hVarC.i);
        com.google.common.base.z<g7.a> zVar = this.p;
        return new v0(uri, fVarCreateDataSource, q0VarA, uVar, aVarS, kVar, aVarU, this, bVar2, str, i, z, i2, aVar, jU0, zVar != null ? (g7.a) zVar.get() : null);
    }

    @Override // b7.a
    protected void z(j6.x xVar) {
        this.v = xVar;
        this.j.c((Looper) com.google.common.base.s.s(Looper.myLooper()), x());
        this.j.prepare();
        D();
    }

    private w0(e6.r rVar, j6.f.a aVar, q0.a aVar2, q6.u uVar, f7.k kVar, int i, boolean z, int i2, androidx.media3.common.a aVar3, com.google.common.base.z<g7.a> zVar) {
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
        this.p = zVar;
    }
}
