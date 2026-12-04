package androidx.media3.exoplayer.source;

import N0.C0574a;
import S0.u1;
import android.os.Looper;
import androidx.media3.exoplayer.source.C;
import androidx.media3.exoplayer.source.w;

/* JADX INFO: compiled from: ProgressiveMediaSource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C extends AbstractC0887a implements B.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final P0.d.a f11066h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final w.a f11067i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final androidx.media3.exoplayer.drm.i f11068j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.b f11069k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f11070l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f11071m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f11072n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f11073o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f11074p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private P0.o f11075q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private K0.u f11076r;

    /* JADX INFO: compiled from: ProgressiveMediaSource.java */
    class a extends m {
        a(K0.E e5) {
            super(e5);
        }

        @Override // androidx.media3.exoplayer.source.m, K0.E
        public K0.E.b g(int i5, K0.E.b bVar, boolean z4) {
            super.g(i5, bVar, z4);
            bVar.f1575f = true;
            return bVar;
        }

        @Override // androidx.media3.exoplayer.source.m, K0.E
        public K0.E.c o(int i5, K0.E.c cVar, long j5) {
            super.o(i5, cVar, j5);
            cVar.f1603k = true;
            return cVar;
        }
    }

    /* JADX INFO: compiled from: ProgressiveMediaSource.java */
    public static final class b implements t {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final P0.d.a f11078c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private w.a f11079d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private U0.k f11080e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private androidx.media3.exoplayer.upstream.b f11081f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f11082g;

        public b(P0.d.a aVar, final p023e1.u uVar) {
            this(aVar, new w.a() { // from class: Y0.p
                @Override // androidx.media3.exoplayer.source.w.a
                public final w a(u1 u1Var) {
                    return C.b.g(uVar, u1Var);
                }
            });
        }

        public static /* synthetic */ w g(p023e1.u uVar, u1 u1Var) {
            return new Y0.b(uVar);
        }

        @Override // androidx.media3.exoplayer.source.r.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public C d(K0.u uVar) {
            C0574a.e(uVar.f1979b);
            return new C(uVar, this.f11078c, this.f11079d, this.f11080e.a(uVar), this.f11081f, this.f11082g, null);
        }

        @Override // androidx.media3.exoplayer.source.r.a
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public b c(U0.k kVar) {
            this.f11080e = (U0.k) C0574a.f(kVar, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // androidx.media3.exoplayer.source.r.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public b e(androidx.media3.exoplayer.upstream.b bVar) {
            this.f11081f = (androidx.media3.exoplayer.upstream.b) C0574a.f(bVar, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        public b(P0.d.a aVar, w.a aVar2) {
            this(aVar, aVar2, new androidx.media3.exoplayer.drm.g(), new androidx.media3.exoplayer.upstream.a(), 1048576);
        }

        public b(P0.d.a aVar, w.a aVar2, U0.k kVar, androidx.media3.exoplayer.upstream.b bVar, int i5) {
            this.f11078c = aVar;
            this.f11079d = aVar2;
            this.f11080e = kVar;
            this.f11081f = bVar;
            this.f11082g = i5;
        }
    }

    /* synthetic */ C(K0.u uVar, P0.d.a aVar, w.a aVar2, androidx.media3.exoplayer.drm.i iVar, androidx.media3.exoplayer.upstream.b bVar, int i5, a aVar3) {
        this(uVar, aVar, aVar2, iVar, bVar, i5);
    }

    private K0.u.h B() {
        return (K0.u.h) C0574a.e(e().f1979b);
    }

    private void C() {
        K0.E sVar = new Y0.s(this.f11072n, this.f11073o, false, this.f11074p, null, e());
        if (this.f11071m) {
            sVar = new a(sVar);
        }
        z(sVar);
    }

    @Override // androidx.media3.exoplayer.source.AbstractC0887a
    protected void A() {
        this.f11068j.a();
    }

    @Override // androidx.media3.exoplayer.source.r
    public synchronized void c(K0.u uVar) {
        this.f11076r = uVar;
    }

    @Override // androidx.media3.exoplayer.source.r
    public q d(r.b bVar, p008b1.b bVar2, long j5) {
        P0.d dVarA = this.f11066h.a();
        P0.o oVar = this.f11075q;
        if (oVar != null) {
            dVarA.d(oVar);
        }
        K0.u.h hVarB = B();
        return new B(hVarB.f2071a, dVarA, this.f11067i.a(w()), this.f11068j, r(bVar), this.f11069k, t(bVar), this, bVar2, hVarB.f2075e, this.f11070l, N0.G.L0(hVarB.f2079i));
    }

    @Override // androidx.media3.exoplayer.source.r
    public synchronized K0.u e() {
        return this.f11076r;
    }

    @Override // androidx.media3.exoplayer.source.r
    public void h(q qVar) {
        ((B) qVar).d0();
    }

    @Override // androidx.media3.exoplayer.source.B.c
    public void m(long j5, boolean z4, boolean z5) {
        if (j5 == -9223372036854775807L) {
            j5 = this.f11072n;
        }
        if (!this.f11071m && this.f11072n == j5 && this.f11073o == z4 && this.f11074p == z5) {
            return;
        }
        this.f11072n = j5;
        this.f11073o = z4;
        this.f11074p = z5;
        this.f11071m = false;
        C();
    }

    @Override // androidx.media3.exoplayer.source.AbstractC0887a
    protected void y(P0.o oVar) {
        this.f11075q = oVar;
        this.f11068j.b((Looper) C0574a.e(Looper.myLooper()), w());
        this.f11068j.t();
        C();
    }

    private C(K0.u uVar, P0.d.a aVar, w.a aVar2, androidx.media3.exoplayer.drm.i iVar, androidx.media3.exoplayer.upstream.b bVar, int i5) {
        this.f11076r = uVar;
        this.f11066h = aVar;
        this.f11067i = aVar2;
        this.f11068j = iVar;
        this.f11069k = bVar;
        this.f11070l = i5;
        this.f11071m = true;
        this.f11072n = -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.source.r
    public void n() {
    }
}
