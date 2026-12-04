package androidx.media3.exoplayer.source;

import N0.C0574a;

/* JADX INFO: renamed from: androidx.media3.exoplayer.source.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExternallyLoadedMediaSource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C0898l extends AbstractC0887a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final InterfaceC0896j f11279h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f11280i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private K0.u f11281j;

    @Override // androidx.media3.exoplayer.source.r
    public synchronized void c(K0.u uVar) {
        this.f11281j = uVar;
    }

    @Override // androidx.media3.exoplayer.source.r
    public q d(r.b bVar, p008b1.b bVar2, long j5) {
        K0.u uVarE = e();
        C0574a.e(uVarE.f1979b);
        C0574a.f(uVarE.f1979b.f2072b, "Externally loaded mediaItems require a MIME type.");
        K0.u.h hVar = uVarE.f1979b;
        return new C0897k(hVar.f2071a, hVar.f2072b, this.f11279h);
    }

    @Override // androidx.media3.exoplayer.source.r
    public synchronized K0.u e() {
        return this.f11281j;
    }

    @Override // androidx.media3.exoplayer.source.r
    public void h(q qVar) {
        ((C0897k) qVar).q();
    }

    @Override // androidx.media3.exoplayer.source.AbstractC0887a
    protected void y(P0.o oVar) {
        z(new Y0.s(this.f11280i, true, false, false, null, e()));
    }

    private C0898l(K0.u uVar, long j5, InterfaceC0896j interfaceC0896j) {
        this.f11281j = uVar;
        this.f11280i = j5;
        this.f11279h = interfaceC0896j;
    }

    @Override // androidx.media3.exoplayer.source.AbstractC0887a
    protected void A() {
    }

    @Override // androidx.media3.exoplayer.source.r
    public void n() {
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.source.l$b */
    /* JADX INFO: compiled from: ExternallyLoadedMediaSource.java */
    public static final class b implements r.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f11282c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final InterfaceC0896j f11283d;

        public b(long j5, InterfaceC0896j interfaceC0896j) {
            this.f11282c = j5;
            this.f11283d = interfaceC0896j;
        }

        @Override // androidx.media3.exoplayer.source.r.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public C0898l d(K0.u uVar) {
            return new C0898l(uVar, this.f11282c, this.f11283d);
        }

        @Override // androidx.media3.exoplayer.source.r.a
        public r.a c(U0.k kVar) {
            return this;
        }

        @Override // androidx.media3.exoplayer.source.r.a
        public r.a e(androidx.media3.exoplayer.upstream.b bVar) {
            return this;
        }
    }
}
