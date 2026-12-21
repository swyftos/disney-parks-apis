package androidx.media3.exoplayer.source;

import M0.C1466a;
import android.net.Uri;
import p267u5.AbstractC5173t;

/* JADX INFO: compiled from: SingleSampleMediaSource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class I extends AbstractC2360a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final O0.g f20521h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final O0.d.a f20522i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final J0.r f20523j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f20524k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.b f20525l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f20526m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final J0.E f20527n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final J0.u f20528o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private O0.o f20529p;

    /* JADX INFO: compiled from: SingleSampleMediaSource.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final O0.d.a f20530a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private androidx.media3.exoplayer.upstream.b f20531b = new androidx.media3.exoplayer.upstream.a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f20532c = true;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Object f20533d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f20534e;

        public b(O0.d.a aVar) {
            this.f20530a = (O0.d.a) C1466a.e(aVar);
        }

        public I a(J0.u.k kVar, long j10) {
            return new I(this.f20534e, kVar, this.f20530a, j10, this.f20531b, this.f20532c, this.f20533d);
        }

        public b b(androidx.media3.exoplayer.upstream.b bVar) {
            if (bVar == null) {
                bVar = new androidx.media3.exoplayer.upstream.a();
            }
            this.f20531b = bVar;
            return this;
        }
    }

    @Override // androidx.media3.exoplayer.source.r
    public J0.u c() {
        return this.f20528o;
    }

    @Override // androidx.media3.exoplayer.source.r
    public void g(q qVar) {
        ((H) qVar).s();
    }

    @Override // androidx.media3.exoplayer.source.r
    public q h(r.b bVar, p002a1.b bVar2, long j10) {
        return new H(this.f20521h, this.f20522i, this.f20529p, this.f20523j, this.f20524k, this.f20525l, t(bVar), this.f20526m);
    }

    @Override // androidx.media3.exoplayer.source.AbstractC2360a
    protected void y(O0.o oVar) {
        this.f20529p = oVar;
        z(this.f20527n);
    }

    private I(String str, J0.u.k kVar, O0.d.a aVar, long j10, androidx.media3.exoplayer.upstream.b bVar, boolean z10, Object obj) {
        this.f20522i = aVar;
        this.f20524k = j10;
        this.f20525l = bVar;
        this.f20526m = z10;
        J0.u uVarA = new J0.u.c().f(Uri.EMPTY).c(kVar.f3652a.toString()).d(AbstractC5173t.C(kVar)).e(obj).a();
        this.f20528o = uVarA;
        J0.r.b bVarC0 = new J0.r.b().o0((String) p254t5.i.a(kVar.f3653b, "text/x-unknown")).e0(kVar.f3654c).q0(kVar.f3655d).m0(kVar.f3656e).c0(kVar.f3657f);
        String str2 = kVar.f3658g;
        this.f20523j = bVarC0.a0(str2 != null ? str2 : str).K();
        this.f20521h = new O0.g.b().h(kVar.f3652a).b(1).a();
        this.f20527n = new X0.s(j10, true, false, false, null, uVarA);
    }

    @Override // androidx.media3.exoplayer.source.AbstractC2360a
    protected void A() {
    }

    @Override // androidx.media3.exoplayer.source.r
    public void n() {
    }
}
