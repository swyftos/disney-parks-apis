package l90;

import com.disney.wdpro.profile_ui.AnalyticsConstants;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class b implements mc0.a {
    public static final mc0.a a = new b();

    private static final class a implements lc0.d<l90.a> {
        static final a a = new a();
        private static final lc0.c b = lc0.c.d("sdkVersion");
        private static final lc0.c c = lc0.c.d("model");
        private static final lc0.c d = lc0.c.d("hardware");
        private static final lc0.c e = lc0.c.d("device");
        private static final lc0.c f = lc0.c.d("product");
        private static final lc0.c g = lc0.c.d("osBuild");
        private static final lc0.c h = lc0.c.d("manufacturer");
        private static final lc0.c i = lc0.c.d("fingerprint");
        private static final lc0.c j = lc0.c.d("locale");
        private static final lc0.c k = lc0.c.d(AnalyticsConstants.ACTION_COUNTRY);
        private static final lc0.c l = lc0.c.d("mccMnc");
        private static final lc0.c m = lc0.c.d("applicationBuild");

        private a() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(l90.a aVar, lc0.e eVar) throws IOException {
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

    /* JADX INFO: renamed from: l90.b$b, reason: collision with other inner class name */
    private static final class C0035b implements lc0.d<j> {
        static final C0035b a = new C0035b();
        private static final lc0.c b = lc0.c.d("logRequest");

        private C0035b() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(j jVar, lc0.e eVar) throws IOException {
            eVar.add(b, jVar.c());
        }
    }

    private static final class c implements lc0.d<k> {
        static final c a = new c();
        private static final lc0.c b = lc0.c.d("clientType");
        private static final lc0.c c = lc0.c.d("androidClientInfo");

        private c() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(k kVar, lc0.e eVar) throws IOException {
            eVar.add(b, kVar.c());
            eVar.add(c, kVar.b());
        }
    }

    private static final class d implements lc0.d<l> {
        static final d a = new d();
        private static final lc0.c b = lc0.c.d("eventTimeMs");
        private static final lc0.c c = lc0.c.d("eventCode");
        private static final lc0.c d = lc0.c.d("eventUptimeMs");
        private static final lc0.c e = lc0.c.d("sourceExtension");
        private static final lc0.c f = lc0.c.d("sourceExtensionJsonProto3");
        private static final lc0.c g = lc0.c.d("timezoneOffsetSeconds");
        private static final lc0.c h = lc0.c.d("networkConnectionInfo");

        private d() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(l lVar, lc0.e eVar) throws IOException {
            eVar.add(b, lVar.c());
            eVar.add(c, lVar.b());
            eVar.add(d, lVar.d());
            eVar.add(e, lVar.f());
            eVar.add(f, lVar.g());
            eVar.add(g, lVar.h());
            eVar.add(h, lVar.e());
        }
    }

    private static final class e implements lc0.d<m> {
        static final e a = new e();
        private static final lc0.c b = lc0.c.d("requestTimeMs");
        private static final lc0.c c = lc0.c.d("requestUptimeMs");
        private static final lc0.c d = lc0.c.d("clientInfo");
        private static final lc0.c e = lc0.c.d("logSource");
        private static final lc0.c f = lc0.c.d("logSourceName");
        private static final lc0.c g = lc0.c.d("logEvent");
        private static final lc0.c h = lc0.c.d("qosTier");

        private e() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(m mVar, lc0.e eVar) throws IOException {
            eVar.add(b, mVar.g());
            eVar.add(c, mVar.h());
            eVar.add(d, mVar.b());
            eVar.add(e, mVar.d());
            eVar.add(f, mVar.e());
            eVar.add(g, mVar.c());
            eVar.add(h, mVar.f());
        }
    }

    private static final class f implements lc0.d<o> {
        static final f a = new f();
        private static final lc0.c b = lc0.c.d("networkType");
        private static final lc0.c c = lc0.c.d("mobileSubtype");

        private f() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(o oVar, lc0.e eVar) throws IOException {
            eVar.add(b, oVar.c());
            eVar.add(c, oVar.b());
        }
    }

    private b() {
    }

    public void configure(mc0.b<?> bVar) {
        C0035b c0035b = C0035b.a;
        bVar.registerEncoder(j.class, c0035b);
        bVar.registerEncoder(l90.d.class, c0035b);
        e eVar = e.a;
        bVar.registerEncoder(m.class, eVar);
        bVar.registerEncoder(g.class, eVar);
        c cVar = c.a;
        bVar.registerEncoder(k.class, cVar);
        bVar.registerEncoder(l90.e.class, cVar);
        a aVar = a.a;
        bVar.registerEncoder(l90.a.class, aVar);
        bVar.registerEncoder(l90.c.class, aVar);
        d dVar = d.a;
        bVar.registerEncoder(l.class, dVar);
        bVar.registerEncoder(l90.f.class, dVar);
        f fVar = f.a;
        bVar.registerEncoder(o.class, fVar);
        bVar.registerEncoder(i.class, fVar);
    }
}
