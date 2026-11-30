package ca0;

import java.io.IOException;

/* JADX INFO: loaded from: classes30.dex */
public final class b implements tc0.a {
    public static final tc0.a a = new b();

    private static final class a implements sc0.d<ca0.a> {
        static final a a = new a();
        private static final sc0.c b = sc0.c.d("sdkVersion");
        private static final sc0.c c = sc0.c.d("model");
        private static final sc0.c d = sc0.c.d("hardware");
        private static final sc0.c e = sc0.c.d("device");
        private static final sc0.c f = sc0.c.d("product");
        private static final sc0.c g = sc0.c.d("osBuild");
        private static final sc0.c h = sc0.c.d("manufacturer");
        private static final sc0.c i = sc0.c.d("fingerprint");
        private static final sc0.c j = sc0.c.d("locale");
        private static final sc0.c k = sc0.c.d("country");
        private static final sc0.c l = sc0.c.d("mccMnc");
        private static final sc0.c m = sc0.c.d("applicationBuild");

        private a() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(ca0.a aVar, sc0.e eVar) throws IOException {
            eVar.add(b, aVar.m());
            eVar.add(c, aVar.j());
            eVar.add(d, aVar.f());
            eVar.add(e, aVar.d());
            eVar.add(f, aVar.l());
            eVar.add(g, aVar.k());
            eVar.add(h, aVar.h());
            eVar.add(i, aVar.e());
            eVar.add(j, aVar.g());
            eVar.add(k, aVar.c());
            eVar.add(l, aVar.i());
            eVar.add(m, aVar.b());
        }
    }

    /* JADX INFO: renamed from: ca0.b$b, reason: collision with other inner class name */
    private static final class C0002b implements sc0.d<j> {
        static final C0002b a = new C0002b();
        private static final sc0.c b = sc0.c.d("logRequest");

        private C0002b() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(j jVar, sc0.e eVar) throws IOException {
            eVar.add(b, jVar.c());
        }
    }

    private static final class c implements sc0.d<k> {
        static final c a = new c();
        private static final sc0.c b = sc0.c.d("clientType");
        private static final sc0.c c = sc0.c.d("androidClientInfo");

        private c() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(k kVar, sc0.e eVar) throws IOException {
            eVar.add(b, kVar.c());
            eVar.add(c, kVar.b());
        }
    }

    private static final class d implements sc0.d<l> {
        static final d a = new d();
        private static final sc0.c b = sc0.c.d("eventTimeMs");
        private static final sc0.c c = sc0.c.d("eventCode");
        private static final sc0.c d = sc0.c.d("eventUptimeMs");
        private static final sc0.c e = sc0.c.d("sourceExtension");
        private static final sc0.c f = sc0.c.d("sourceExtensionJsonProto3");
        private static final sc0.c g = sc0.c.d("timezoneOffsetSeconds");
        private static final sc0.c h = sc0.c.d("networkConnectionInfo");

        private d() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(l lVar, sc0.e eVar) throws IOException {
            eVar.add(b, lVar.c());
            eVar.add(c, lVar.b());
            eVar.add(d, lVar.d());
            eVar.add(e, lVar.f());
            eVar.add(f, lVar.g());
            eVar.add(g, lVar.h());
            eVar.add(h, lVar.e());
        }
    }

    private static final class e implements sc0.d<m> {
        static final e a = new e();
        private static final sc0.c b = sc0.c.d("requestTimeMs");
        private static final sc0.c c = sc0.c.d("requestUptimeMs");
        private static final sc0.c d = sc0.c.d("clientInfo");
        private static final sc0.c e = sc0.c.d("logSource");
        private static final sc0.c f = sc0.c.d("logSourceName");
        private static final sc0.c g = sc0.c.d("logEvent");
        private static final sc0.c h = sc0.c.d("qosTier");

        private e() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(m mVar, sc0.e eVar) throws IOException {
            eVar.add(b, mVar.g());
            eVar.add(c, mVar.h());
            eVar.add(d, mVar.b());
            eVar.add(e, mVar.d());
            eVar.add(f, mVar.e());
            eVar.add(g, mVar.c());
            eVar.add(h, mVar.f());
        }
    }

    private static final class f implements sc0.d<o> {
        static final f a = new f();
        private static final sc0.c b = sc0.c.d("networkType");
        private static final sc0.c c = sc0.c.d("mobileSubtype");

        private f() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(o oVar, sc0.e eVar) throws IOException {
            eVar.add(b, oVar.c());
            eVar.add(c, oVar.b());
        }
    }

    private b() {
    }

    public void configure(tc0.b<?> bVar) {
        C0002b c0002b = C0002b.a;
        bVar.registerEncoder(j.class, c0002b);
        bVar.registerEncoder(ca0.d.class, c0002b);
        e eVar = e.a;
        bVar.registerEncoder(m.class, eVar);
        bVar.registerEncoder(g.class, eVar);
        c cVar = c.a;
        bVar.registerEncoder(k.class, cVar);
        bVar.registerEncoder(ca0.e.class, cVar);
        a aVar = a.a;
        bVar.registerEncoder(ca0.a.class, aVar);
        bVar.registerEncoder(ca0.c.class, aVar);
        d dVar = d.a;
        bVar.registerEncoder(l.class, dVar);
        bVar.registerEncoder(ca0.f.class, dVar);
        f fVar = f.a;
        bVar.registerEncoder(o.class, fVar);
        bVar.registerEncoder(i.class, fVar);
    }
}
