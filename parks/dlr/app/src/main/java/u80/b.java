package u80;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class b implements lb0.a {
    public static final lb0.a a = new b();

    private static final class a implements kb0.d<u80.a> {
        static final a a = new a();
        private static final kb0.c b = kb0.c.d("sdkVersion");
        private static final kb0.c c = kb0.c.d("model");
        private static final kb0.c d = kb0.c.d("hardware");
        private static final kb0.c e = kb0.c.d("device");
        private static final kb0.c f = kb0.c.d("product");
        private static final kb0.c g = kb0.c.d("osBuild");
        private static final kb0.c h = kb0.c.d("manufacturer");
        private static final kb0.c i = kb0.c.d("fingerprint");
        private static final kb0.c j = kb0.c.d("locale");
        private static final kb0.c k = kb0.c.d("country");
        private static final kb0.c l = kb0.c.d("mccMnc");
        private static final kb0.c m = kb0.c.d("applicationBuild");

        private a() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(u80.a aVar, kb0.e eVar) throws IOException {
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

    /* JADX INFO: renamed from: u80.b$b, reason: collision with other inner class name */
    private static final class C0011b implements kb0.d<j> {
        static final C0011b a = new C0011b();
        private static final kb0.c b = kb0.c.d("logRequest");

        private C0011b() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(j jVar, kb0.e eVar) throws IOException {
            eVar.add(b, jVar.c());
        }
    }

    private static final class c implements kb0.d<k> {
        static final c a = new c();
        private static final kb0.c b = kb0.c.d("clientType");
        private static final kb0.c c = kb0.c.d("androidClientInfo");

        private c() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(k kVar, kb0.e eVar) throws IOException {
            eVar.add(b, kVar.c());
            eVar.add(c, kVar.b());
        }
    }

    private static final class d implements kb0.d<l> {
        static final d a = new d();
        private static final kb0.c b = kb0.c.d("eventTimeMs");
        private static final kb0.c c = kb0.c.d("eventCode");
        private static final kb0.c d = kb0.c.d("eventUptimeMs");
        private static final kb0.c e = kb0.c.d("sourceExtension");
        private static final kb0.c f = kb0.c.d("sourceExtensionJsonProto3");
        private static final kb0.c g = kb0.c.d("timezoneOffsetSeconds");
        private static final kb0.c h = kb0.c.d("networkConnectionInfo");

        private d() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(l lVar, kb0.e eVar) throws IOException {
            eVar.add(b, lVar.c());
            eVar.add(c, lVar.b());
            eVar.add(d, lVar.d());
            eVar.add(e, lVar.f());
            eVar.add(f, lVar.g());
            eVar.add(g, lVar.h());
            eVar.add(h, lVar.e());
        }
    }

    private static final class e implements kb0.d<m> {
        static final e a = new e();
        private static final kb0.c b = kb0.c.d("requestTimeMs");
        private static final kb0.c c = kb0.c.d("requestUptimeMs");
        private static final kb0.c d = kb0.c.d("clientInfo");
        private static final kb0.c e = kb0.c.d("logSource");
        private static final kb0.c f = kb0.c.d("logSourceName");
        private static final kb0.c g = kb0.c.d("logEvent");
        private static final kb0.c h = kb0.c.d("qosTier");

        private e() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(m mVar, kb0.e eVar) throws IOException {
            eVar.add(b, mVar.g());
            eVar.add(c, mVar.h());
            eVar.add(d, mVar.b());
            eVar.add(e, mVar.d());
            eVar.add(f, mVar.e());
            eVar.add(g, mVar.c());
            eVar.add(h, mVar.f());
        }
    }

    private static final class f implements kb0.d<o> {
        static final f a = new f();
        private static final kb0.c b = kb0.c.d("networkType");
        private static final kb0.c c = kb0.c.d("mobileSubtype");

        private f() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(o oVar, kb0.e eVar) throws IOException {
            eVar.add(b, oVar.c());
            eVar.add(c, oVar.b());
        }
    }

    private b() {
    }

    public void configure(lb0.b<?> bVar) {
        C0011b c0011b = C0011b.a;
        bVar.registerEncoder(j.class, c0011b);
        bVar.registerEncoder(u80.d.class, c0011b);
        e eVar = e.a;
        bVar.registerEncoder(m.class, eVar);
        bVar.registerEncoder(g.class, eVar);
        c cVar = c.a;
        bVar.registerEncoder(k.class, cVar);
        bVar.registerEncoder(u80.e.class, cVar);
        a aVar = a.a;
        bVar.registerEncoder(u80.a.class, aVar);
        bVar.registerEncoder(u80.c.class, aVar);
        d dVar = d.a;
        bVar.registerEncoder(l.class, dVar);
        bVar.registerEncoder(u80.f.class, dVar);
        f fVar = f.a;
        bVar.registerEncoder(o.class, fVar);
        bVar.registerEncoder(i.class, fVar);
    }
}
