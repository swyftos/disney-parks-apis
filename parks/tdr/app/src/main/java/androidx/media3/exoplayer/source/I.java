package androidx.media3.exoplayer.source;

import N0.C0574a;
import android.net.Uri;

/* JADX INFO: compiled from: SingleSampleMediaSource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class I extends AbstractC0887a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final P0.g f11169h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final P0.d.a f11170i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final K0.r f11171j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f11172k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.b f11173l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f11174m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final K0.E f11175n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final K0.u f11176o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private P0.o f11177p;

    /* JADX INFO: compiled from: SingleSampleMediaSource.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final P0.d.a f11178a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private androidx.media3.exoplayer.upstream.b f11179b = new androidx.media3.exoplayer.upstream.a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f11180c = true;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Object f11181d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f11182e;

        public b(P0.d.a aVar) {
            this.f11178a = (P0.d.a) C0574a.e(aVar);
        }

        public I a(K0.u.k kVar, long j5) {
            return new I(this.f11182e, kVar, this.f11178a, j5, this.f11179b, this.f11180c, this.f11181d);
        }

        public b b(androidx.media3.exoplayer.upstream.b bVar) {
            if (bVar == null) {
                bVar = new androidx.media3.exoplayer.upstream.a();
            }
            this.f11179b = bVar;
            return this;
        }
    }

    @Override // androidx.media3.exoplayer.source.r
    public q d(r.b bVar, p008b1.b bVar2, long j5) {
        return new H(this.f11169h, this.f11170i, this.f11177p, this.f11171j, this.f11172k, this.f11173l, t(bVar), this.f11174m);
    }

    @Override // androidx.media3.exoplayer.source.r
    public K0.u e() {
        return this.f11176o;
    }

    @Override // androidx.media3.exoplayer.source.r
    public void h(q qVar) {
        ((H) qVar).s();
    }

    @Override // androidx.media3.exoplayer.source.AbstractC0887a
    protected void y(P0.o oVar) {
        this.f11177p = oVar;
        z(this.f11175n);
    }

    private I(String str, K0.u.k kVar, P0.d.a aVar, long j5, androidx.media3.exoplayer.upstream.b bVar, boolean z4, Object obj) {
        this.f11170i = aVar;
        this.f11172k = j5;
        this.f11173l = bVar;
        this.f11174m = z4;
        K0.u uVarA = new K0.u.c().f(Uri.EMPTY).c(kVar.f2097a.toString()).d(v5.t.C(kVar)).e(obj).a();
        this.f11176o = uVarA;
        K0.r.b bVarC0 = new K0.r.b().o0((String) u5.i.a(kVar.f2098b, "text/x-unknown")).e0(kVar.f2099c).q0(kVar.f2100d).m0(kVar.f2101e).c0(kVar.f2102f);
        String str2 = kVar.f2103g;
        this.f11171j = bVarC0.a0(str2 != null ? str2 : str).K();
        this.f11169h = new P0.g.b().h(kVar.f2097a).b(1).a();
        this.f11175n = new Y0.s(j5, true, false, false, null, uVarA);
    }

    @Override // androidx.media3.exoplayer.source.AbstractC0887a
    protected void A() {
    }

    @Override // androidx.media3.exoplayer.source.r
    public void n() {
    }
}
