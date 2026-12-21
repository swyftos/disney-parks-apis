package androidx.media3.exoplayer.source;

import M0.C1466a;

/* JADX INFO: renamed from: androidx.media3.exoplayer.source.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExternallyLoadedMediaSource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C2371l extends AbstractC2360a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final InterfaceC2369j f20631h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f20632i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private J0.u f20633j;

    @Override // androidx.media3.exoplayer.source.r
    public synchronized J0.u c() {
        return this.f20633j;
    }

    @Override // androidx.media3.exoplayer.source.r
    public void g(q qVar) {
        ((C2370k) qVar).n();
    }

    @Override // androidx.media3.exoplayer.source.r
    public q h(r.b bVar, p002a1.b bVar2, long j10) {
        J0.u uVarC = c();
        C1466a.e(uVarC.f3534b);
        C1466a.f(uVarC.f3534b.f3627b, "Externally loaded mediaItems require a MIME type.");
        J0.u.h hVar = uVarC.f3534b;
        return new C2370k(hVar.f3626a, hVar.f3627b, this.f20631h);
    }

    @Override // androidx.media3.exoplayer.source.r
    public synchronized void j(J0.u uVar) {
        this.f20633j = uVar;
    }

    @Override // androidx.media3.exoplayer.source.AbstractC2360a
    protected void y(O0.o oVar) {
        z(new X0.s(this.f20632i, true, false, false, null, c()));
    }

    private C2371l(J0.u uVar, long j10, InterfaceC2369j interfaceC2369j) {
        this.f20633j = uVar;
        this.f20632i = j10;
        this.f20631h = interfaceC2369j;
    }

    @Override // androidx.media3.exoplayer.source.AbstractC2360a
    protected void A() {
    }

    @Override // androidx.media3.exoplayer.source.r
    public void n() {
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.source.l$b */
    /* JADX INFO: compiled from: ExternallyLoadedMediaSource.java */
    public static final class b implements r.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f20634c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final InterfaceC2369j f20635d;

        public b(long j10, InterfaceC2369j interfaceC2369j) {
            this.f20634c = j10;
            this.f20635d = interfaceC2369j;
        }

        @Override // androidx.media3.exoplayer.source.r.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public C2371l c(J0.u uVar) {
            return new C2371l(uVar, this.f20634c, this.f20635d);
        }

        @Override // androidx.media3.exoplayer.source.r.a
        public r.a b(T0.k kVar) {
            return this;
        }

        @Override // androidx.media3.exoplayer.source.r.a
        public r.a e(androidx.media3.exoplayer.upstream.b bVar) {
            return this;
        }
    }
}
