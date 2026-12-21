package p084g4;

import java.io.IOException;

/* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class b implements U5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final U5.a f33462a = new b();

    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    private static final class a implements T5.c<p084g4.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final a f33463a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final T5.b f33464b = T5.b.d("sdkVersion");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final T5.b f33465c = T5.b.d("model");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final T5.b f33466d = T5.b.d("hardware");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final T5.b f33467e = T5.b.d("device");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final T5.b f33468f = T5.b.d("product");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final T5.b f33469g = T5.b.d("osBuild");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final T5.b f33470h = T5.b.d("manufacturer");

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final T5.b f33471i = T5.b.d("fingerprint");

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final T5.b f33472j = T5.b.d("locale");

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final T5.b f33473k = T5.b.d("country");

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final T5.b f33474l = T5.b.d("mccMnc");

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final T5.b f33475m = T5.b.d("applicationBuild");

        private a() {
        }

        @Override // T5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p084g4.a aVar, T5.d dVar) throws IOException {
            dVar.e(f33464b, aVar.m());
            dVar.e(f33465c, aVar.j());
            dVar.e(f33466d, aVar.f());
            dVar.e(f33467e, aVar.d());
            dVar.e(f33468f, aVar.l());
            dVar.e(f33469g, aVar.k());
            dVar.e(f33470h, aVar.h());
            dVar.e(f33471i, aVar.e());
            dVar.e(f33472j, aVar.g());
            dVar.e(f33473k, aVar.c());
            dVar.e(f33474l, aVar.i());
            dVar.e(f33475m, aVar.b());
        }
    }

    /* JADX INFO: renamed from: g4.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    private static final class C0335b implements T5.c<j> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C0335b f33476a = new C0335b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final T5.b f33477b = T5.b.d("logRequest");

        private C0335b() {
        }

        @Override // T5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(j jVar, T5.d dVar) throws IOException {
            dVar.e(f33477b, jVar.c());
        }
    }

    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    private static final class c implements T5.c<k> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f33478a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final T5.b f33479b = T5.b.d("clientType");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final T5.b f33480c = T5.b.d("androidClientInfo");

        private c() {
        }

        @Override // T5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(k kVar, T5.d dVar) throws IOException {
            dVar.e(f33479b, kVar.c());
            dVar.e(f33480c, kVar.b());
        }
    }

    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    private static final class d implements T5.c<l> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final d f33481a = new d();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final T5.b f33482b = T5.b.d("eventTimeMs");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final T5.b f33483c = T5.b.d("eventCode");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final T5.b f33484d = T5.b.d("eventUptimeMs");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final T5.b f33485e = T5.b.d("sourceExtension");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final T5.b f33486f = T5.b.d("sourceExtensionJsonProto3");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final T5.b f33487g = T5.b.d("timezoneOffsetSeconds");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final T5.b f33488h = T5.b.d("networkConnectionInfo");

        private d() {
        }

        @Override // T5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(l lVar, T5.d dVar) throws IOException {
            dVar.c(f33482b, lVar.c());
            dVar.e(f33483c, lVar.b());
            dVar.c(f33484d, lVar.d());
            dVar.e(f33485e, lVar.f());
            dVar.e(f33486f, lVar.g());
            dVar.c(f33487g, lVar.h());
            dVar.e(f33488h, lVar.e());
        }
    }

    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    private static final class e implements T5.c<m> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final e f33489a = new e();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final T5.b f33490b = T5.b.d("requestTimeMs");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final T5.b f33491c = T5.b.d("requestUptimeMs");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final T5.b f33492d = T5.b.d("clientInfo");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final T5.b f33493e = T5.b.d("logSource");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final T5.b f33494f = T5.b.d("logSourceName");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final T5.b f33495g = T5.b.d("logEvent");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final T5.b f33496h = T5.b.d("qosTier");

        private e() {
        }

        @Override // T5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(m mVar, T5.d dVar) throws IOException {
            dVar.c(f33490b, mVar.g());
            dVar.c(f33491c, mVar.h());
            dVar.e(f33492d, mVar.b());
            dVar.e(f33493e, mVar.d());
            dVar.e(f33494f, mVar.e());
            dVar.e(f33495g, mVar.c());
            dVar.e(f33496h, mVar.f());
        }
    }

    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    private static final class f implements T5.c<o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final f f33497a = new f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final T5.b f33498b = T5.b.d("networkType");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final T5.b f33499c = T5.b.d("mobileSubtype");

        private f() {
        }

        @Override // T5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(o oVar, T5.d dVar) throws IOException {
            dVar.e(f33498b, oVar.c());
            dVar.e(f33499c, oVar.b());
        }
    }

    private b() {
    }

    @Override // U5.a
    public void a(U5.b<?> bVar) {
        C0335b c0335b = C0335b.f33476a;
        bVar.a(j.class, c0335b);
        bVar.a(p084g4.d.class, c0335b);
        e eVar = e.f33489a;
        bVar.a(m.class, eVar);
        bVar.a(g.class, eVar);
        c cVar = c.f33478a;
        bVar.a(k.class, cVar);
        bVar.a(p084g4.e.class, cVar);
        a aVar = a.f33463a;
        bVar.a(p084g4.a.class, aVar);
        bVar.a(p084g4.c.class, aVar);
        d dVar = d.f33481a;
        bVar.a(l.class, dVar);
        bVar.a(p084g4.f.class, dVar);
        f fVar = f.f33497a;
        bVar.a(o.class, fVar);
        bVar.a(i.class, fVar);
    }
}
