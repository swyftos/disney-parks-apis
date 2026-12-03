package androidx.media3.exoplayer.source;

import N0.C0574a;
import android.content.Context;
import androidx.media3.exoplayer.source.C0895i;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import p023e1.C1157l;
import p023e1.InterfaceC1161p;
import p023e1.InterfaceC1162q;
import p023e1.O;

/* JADX INFO: renamed from: androidx.media3.exoplayer.source.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultMediaSourceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C0895i implements t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f11246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private P0.d.a f11247d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private B1.r.a f11248e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private r.a f11249f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private InterfaceC0896j f11250g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private androidx.media3.exoplayer.upstream.b f11251h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f11252i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f11253j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f11254k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f11255l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f11256m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f11257n;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.exoplayer.source.i$a */
    /* JADX INFO: compiled from: DefaultMediaSourceFactory.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p023e1.u f11258a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private P0.d.a f11261d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private B1.r.a f11263f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private p008b1.e f11264g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private U0.k f11265h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private androidx.media3.exoplayer.upstream.b f11266i;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map<Integer, u5.r<r.a>> f11259b = new HashMap();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map<Integer, r.a> f11260c = new HashMap();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f11262e = true;

        public a(p023e1.u uVar, B1.r.a aVar) {
            this.f11258a = uVar;
            this.f11263f = aVar;
        }

        public static /* synthetic */ r.a c(a aVar, P0.d.a aVar2) {
            aVar.getClass();
            return new C.b(aVar2, aVar.f11258a);
        }

        private u5.r<r.a> g(int i5) throws ClassNotFoundException {
            u5.r<r.a> rVar;
            u5.r<r.a> rVar2;
            u5.r<r.a> rVar3 = this.f11259b.get(Integer.valueOf(i5));
            if (rVar3 != null) {
                return rVar3;
            }
            final P0.d.a aVar = (P0.d.a) C0574a.e(this.f11261d);
            if (i5 == 0) {
                final Class<? extends U> clsAsSubclass = Class.forName("androidx.media3.exoplayer.dash.DashMediaSource$Factory").asSubclass(r.a.class);
                rVar = new u5.r() { // from class: androidx.media3.exoplayer.source.d
                    public final Object get() {
                        return C0895i.n(clsAsSubclass, aVar);
                    }
                };
            } else {
                if (i5 != 1) {
                    if (i5 == 2) {
                        final Class<? extends U> clsAsSubclass2 = Class.forName("androidx.media3.exoplayer.hls.HlsMediaSource$Factory").asSubclass(r.a.class);
                        rVar = new u5.r() { // from class: androidx.media3.exoplayer.source.f
                            public final Object get() {
                                return C0895i.n(clsAsSubclass2, aVar);
                            }
                        };
                    } else if (i5 == 3) {
                        final Class<? extends U> clsAsSubclass3 = Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(r.a.class);
                        rVar2 = new u5.r() { // from class: androidx.media3.exoplayer.source.g
                            public final Object get() {
                                return C0895i.m(clsAsSubclass3);
                            }
                        };
                    } else {
                        if (i5 != 4) {
                            throw new IllegalArgumentException("Unrecognized contentType: " + i5);
                        }
                        rVar2 = new u5.r() { // from class: androidx.media3.exoplayer.source.h
                            public final Object get() {
                                return C0895i.a.c(this.f11244a, aVar);
                            }
                        };
                    }
                    this.f11259b.put(Integer.valueOf(i5), rVar2);
                    return rVar2;
                }
                final Class<? extends U> clsAsSubclass4 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(r.a.class);
                rVar = new u5.r() { // from class: androidx.media3.exoplayer.source.e
                    public final Object get() {
                        return C0895i.n(clsAsSubclass4, aVar);
                    }
                };
            }
            rVar2 = rVar;
            this.f11259b.put(Integer.valueOf(i5), rVar2);
            return rVar2;
        }

        public r.a f(int i5) throws ClassNotFoundException {
            r.a aVar = this.f11260c.get(Integer.valueOf(i5));
            if (aVar != null) {
                return aVar;
            }
            r.a aVar2 = (r.a) g(i5).get();
            p008b1.e eVar = this.f11264g;
            if (eVar != null) {
                aVar2.b(eVar);
            }
            U0.k kVar = this.f11265h;
            if (kVar != null) {
                aVar2.c(kVar);
            }
            androidx.media3.exoplayer.upstream.b bVar = this.f11266i;
            if (bVar != null) {
                aVar2.e(bVar);
            }
            aVar2.a(this.f11263f);
            aVar2.f(this.f11262e);
            this.f11260c.put(Integer.valueOf(i5), aVar2);
            return aVar2;
        }

        public void h(p008b1.e eVar) {
            this.f11264g = eVar;
            Iterator<r.a> it = this.f11260c.values().iterator();
            while (it.hasNext()) {
                it.next().b(eVar);
            }
        }

        public void i(P0.d.a aVar) {
            if (aVar != this.f11261d) {
                this.f11261d = aVar;
                this.f11259b.clear();
                this.f11260c.clear();
            }
        }

        public void j(U0.k kVar) {
            this.f11265h = kVar;
            Iterator<r.a> it = this.f11260c.values().iterator();
            while (it.hasNext()) {
                it.next().c(kVar);
            }
        }

        public void k(int i5) {
            p023e1.u uVar = this.f11258a;
            if (uVar instanceof C1157l) {
                ((C1157l) uVar).l(i5);
            }
        }

        public void l(androidx.media3.exoplayer.upstream.b bVar) {
            this.f11266i = bVar;
            Iterator<r.a> it = this.f11260c.values().iterator();
            while (it.hasNext()) {
                it.next().e(bVar);
            }
        }

        public void m(boolean z4) {
            this.f11262e = z4;
            this.f11258a.b(z4);
            Iterator<r.a> it = this.f11260c.values().iterator();
            while (it.hasNext()) {
                it.next().f(z4);
            }
        }

        public void n(B1.r.a aVar) {
            this.f11263f = aVar;
            this.f11258a.a(aVar);
            Iterator<r.a> it = this.f11260c.values().iterator();
            while (it.hasNext()) {
                it.next().a(aVar);
            }
        }
    }

    public C0895i(Context context, p023e1.u uVar) {
        this(new P0.h.a(context), uVar);
    }

    public static /* synthetic */ InterfaceC1161p[] g(C0895i c0895i, K0.r rVar) {
        return new InterfaceC1161p[]{c0895i.f11248e.b(rVar) ? new B1.n(c0895i.f11248e.d(rVar), rVar) : new b(rVar)};
    }

    private static r k(K0.u uVar, r rVar) {
        K0.u.d dVar = uVar.f1983f;
        if (dVar.f2008b == 0 && dVar.f2010d == Long.MIN_VALUE && !dVar.f2012f) {
            return rVar;
        }
        K0.u.d dVar2 = uVar.f1983f;
        return new ClippingMediaSource(rVar, dVar2.f2008b, dVar2.f2010d, !dVar2.f2013g, dVar2.f2011e, dVar2.f2012f);
    }

    private r l(K0.u uVar, r rVar) {
        C0574a.e(uVar.f1979b);
        uVar.f1979b.getClass();
        return rVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r.a m(Class<? extends r.a> cls) {
        try {
            return cls.getConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception e5) {
            throw new IllegalStateException(e5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r.a n(Class<? extends r.a> cls, P0.d.a aVar) {
        try {
            return cls.getConstructor(P0.d.a.class).newInstance(aVar);
        } catch (Exception e5) {
            throw new IllegalStateException(e5);
        }
    }

    @Override // androidx.media3.exoplayer.source.r.a
    public r d(K0.u uVar) {
        C0574a.e(uVar.f1979b);
        String scheme = uVar.f1979b.f2071a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            return ((r.a) C0574a.e(this.f11249f)).d(uVar);
        }
        if (Objects.equals(uVar.f1979b.f2072b, "application/x-image-uri")) {
            return new C0898l.b(N0.G.L0(uVar.f1979b.f2079i), (InterfaceC0896j) C0574a.e(this.f11250g)).d(uVar);
        }
        K0.u.h hVar = uVar.f1979b;
        int iW0 = N0.G.w0(hVar.f2071a, hVar.f2072b);
        if (uVar.f1979b.f2079i != -9223372036854775807L) {
            this.f11246c.k(1);
        }
        try {
            r.a aVarF = this.f11246c.f(iW0);
            K0.u.g.a aVarA = uVar.f1981d.a();
            if (uVar.f1981d.f2053a == -9223372036854775807L) {
                aVarA.k(this.f11252i);
            }
            if (uVar.f1981d.f2056d == -3.4028235E38f) {
                aVarA.j(this.f11255l);
            }
            if (uVar.f1981d.f2057e == -3.4028235E38f) {
                aVarA.h(this.f11256m);
            }
            if (uVar.f1981d.f2054b == -9223372036854775807L) {
                aVarA.i(this.f11253j);
            }
            if (uVar.f1981d.f2055c == -9223372036854775807L) {
                aVarA.g(this.f11254k);
            }
            K0.u.g gVarF = aVarA.f();
            if (!gVarF.equals(uVar.f1981d)) {
                uVar = uVar.a().b(gVarF).a();
            }
            r rVarD = aVarF.d(uVar);
            v5.t<K0.u.k> tVar = ((K0.u.h) N0.G.h(uVar.f1979b)).f2076f;
            if (!tVar.isEmpty()) {
                r[] rVarArr = new r[tVar.size() + 1];
                rVarArr[0] = rVarD;
                for (int i5 = 0; i5 < tVar.size(); i5++) {
                    if (this.f11257n) {
                        final K0.r rVarK = new K0.r.b().o0(((K0.u.k) tVar.get(i5)).f2098b).e0(((K0.u.k) tVar.get(i5)).f2099c).q0(((K0.u.k) tVar.get(i5)).f2100d).m0(((K0.u.k) tVar.get(i5)).f2101e).c0(((K0.u.k) tVar.get(i5)).f2102f).a0(((K0.u.k) tVar.get(i5)).f2103g).K();
                        C.b bVar = new C.b(this.f11247d, new p023e1.u() { // from class: Y0.g
                            @Override // p023e1.u
                            public final InterfaceC1161p[] e() {
                                return C0895i.g(this.f5266b, rVarK);
                            }
                        });
                        androidx.media3.exoplayer.upstream.b bVar2 = this.f11251h;
                        if (bVar2 != null) {
                            bVar.e(bVar2);
                        }
                        rVarArr[i5 + 1] = bVar.d(K0.u.c(((K0.u.k) tVar.get(i5)).f2097a.toString()));
                    } else {
                        I.b bVar3 = new I.b(this.f11247d);
                        androidx.media3.exoplayer.upstream.b bVar4 = this.f11251h;
                        if (bVar4 != null) {
                            bVar3.b(bVar4);
                        }
                        rVarArr[i5 + 1] = bVar3.a((K0.u.k) tVar.get(i5), -9223372036854775807L);
                    }
                }
                rVarD = new MergingMediaSource(rVarArr);
            }
            return l(uVar, k(uVar, rVarD));
        } catch (ClassNotFoundException e5) {
            throw new IllegalStateException(e5);
        }
    }

    @Override // androidx.media3.exoplayer.source.r.a
    @Deprecated
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public C0895i f(boolean z4) {
        this.f11257n = z4;
        this.f11246c.m(z4);
        return this;
    }

    @Override // androidx.media3.exoplayer.source.r.a
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public C0895i b(p008b1.e eVar) {
        this.f11246c.h((p008b1.e) C0574a.e(eVar));
        return this;
    }

    @Override // androidx.media3.exoplayer.source.r.a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public C0895i c(U0.k kVar) {
        this.f11246c.j((U0.k) C0574a.f(kVar, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior."));
        return this;
    }

    @Override // androidx.media3.exoplayer.source.r.a
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public C0895i e(androidx.media3.exoplayer.upstream.b bVar) {
        this.f11251h = (androidx.media3.exoplayer.upstream.b) C0574a.f(bVar, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.f11246c.l(bVar);
        return this;
    }

    @Override // androidx.media3.exoplayer.source.r.a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public C0895i a(B1.r.a aVar) {
        this.f11248e = (B1.r.a) C0574a.e(aVar);
        this.f11246c.n(aVar);
        return this;
    }

    public C0895i(P0.d.a aVar, p023e1.u uVar) {
        this.f11247d = aVar;
        B1.h hVar = new B1.h();
        this.f11248e = hVar;
        a aVar2 = new a(uVar, hVar);
        this.f11246c = aVar2;
        aVar2.i(aVar);
        this.f11252i = -9223372036854775807L;
        this.f11253j = -9223372036854775807L;
        this.f11254k = -9223372036854775807L;
        this.f11255l = -3.4028235E38f;
        this.f11256m = -3.4028235E38f;
        this.f11257n = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.exoplayer.source.i$b */
    /* JADX INFO: compiled from: DefaultMediaSourceFactory.java */
    public static final class b implements InterfaceC1161p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final K0.r f11267a;

        public b(K0.r rVar) {
            this.f11267a = rVar;
        }

        @Override // p023e1.InterfaceC1161p
        public boolean c(InterfaceC1162q interfaceC1162q) {
            return true;
        }

        @Override // p023e1.InterfaceC1161p
        public int e(InterfaceC1162q interfaceC1162q, p023e1.I i5) throws IOException {
            return interfaceC1162q.a(Integer.MAX_VALUE) == -1 ? -1 : 0;
        }

        @Override // p023e1.InterfaceC1161p
        public void h(p023e1.r rVar) {
            O oS = rVar.s(0, 3);
            rVar.q(new e1.J.b(-9223372036854775807L));
            rVar.n();
            oS.a(this.f11267a.a().o0("text/x-unknown").O(this.f11267a.f1908n).K());
        }

        @Override // p023e1.InterfaceC1161p
        public void a() {
        }

        @Override // p023e1.InterfaceC1161p
        public void b(long j5, long j6) {
        }
    }
}
