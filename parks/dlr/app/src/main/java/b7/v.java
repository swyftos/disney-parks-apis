package b7;

/* JADX INFO: loaded from: classes13.dex */
public final class v extends b7.a {
    private final t h;
    private final long i;
    private e6.r j;

    public static final class b implements d0.a {
        private final long c;
        private final t d;

        public b(long j, t tVar) {
            this.c = j;
            this.d = tVar;
        }

        @Override // b7.d0.a
        public d0.a e(q6.w wVar) {
            return this;
        }

        @Override // b7.d0.a
        public d0.a f(f7.k kVar) {
            return this;
        }

        @Override // b7.d0.a
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public v g(e6.r rVar) {
            return new v(rVar, this.c, this.d);
        }
    }

    @Override // b7.a
    protected void B() {
    }

    @Override // b7.d0
    public synchronized void c(e6.r rVar) {
        this.j = rVar;
    }

    @Override // b7.d0
    public synchronized e6.r getMediaItem() {
        return this.j;
    }

    @Override // b7.d0
    public void h(c0 c0Var) {
        ((u) c0Var).i();
    }

    @Override // b7.d0
    public void maybeThrowSourceInfoRefreshError() {
    }

    @Override // b7.d0
    public c0 o(d0.b bVar, f7.b bVar2, long j) {
        e6.r mediaItem = getMediaItem();
        com.google.common.base.s.s(mediaItem.b);
        com.google.common.base.s.t(mediaItem.b.b, "Externally loaded mediaItems require a MIME type.");
        e6.r.h hVar = mediaItem.b;
        return new u(hVar.a, hVar.b, this.h);
    }

    @Override // b7.a
    protected void z(j6.x xVar) {
        A(new e1(this.i, true, false, false, null, getMediaItem()));
    }

    private v(e6.r rVar, long j, t tVar) {
        this.j = rVar;
        this.i = j;
        this.h = tVar;
    }
}
