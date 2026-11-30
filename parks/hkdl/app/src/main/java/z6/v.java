package z6;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class v extends z6.a {
    private final t h;
    private final long i;
    private x5.r j;

    public static final class b implements d0.a {
        private final long c;
        private final t d;

        public b(long j, t tVar) {
            this.c = j;
            this.d = tVar;
        }

        @Override // z6.d0.a
        public d0.a d(l6.w wVar) {
            return this;
        }

        @Override // z6.d0.a
        public d0.a e(androidx.media3.exoplayer.upstream.k kVar) {
            return this;
        }

        @Override // z6.d0.a
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public v g(x5.r rVar) {
            return new v(rVar, this.c, this.d);
        }
    }

    @Override // z6.a
    protected void D(c6.d0 d0Var) {
        E(new e1(this.i, true, false, false, null, a()));
    }

    @Override // z6.a
    protected void F() {
    }

    @Override // z6.d0
    public synchronized x5.r a() {
        return this.j;
    }

    @Override // z6.d0
    public void b(c0 c0Var) {
        ((u) c0Var).n();
    }

    @Override // z6.d0
    public c0 c(d0.b bVar, androidx.media3.exoplayer.upstream.b bVar2, long j) {
        x5.r rVarA = a();
        com.google.common.base.p.s(rVarA.b);
        com.google.common.base.p.t(rVarA.b.b, "Externally loaded mediaItems require a MIME type.");
        x5.r.h hVar = rVarA.b;
        return new u(hVar.a, hVar.b, this.h);
    }

    @Override // z6.d0
    public synchronized void d(x5.r rVar) {
        this.j = rVar;
    }

    @Override // z6.d0
    public void g() {
    }

    private v(x5.r rVar, long j, t tVar) {
        this.j = rVar;
        this.i = j;
        this.h = tVar;
    }
}
