package da0;

import java.io.IOException;

/* JADX INFO: loaded from: classes30.dex */
public final class a implements tc0.a {
    public static final tc0.a a = new a();

    /* JADX INFO: renamed from: da0.a$a, reason: collision with other inner class name */
    private static final class C0033a implements sc0.d<ga0.a> {
        static final C0033a a = new C0033a();
        private static final sc0.c b = sc0.c.a("window").b(vc0.a.b().c(1).a()).a();
        private static final sc0.c c = sc0.c.a("logSourceMetrics").b(vc0.a.b().c(2).a()).a();
        private static final sc0.c d = sc0.c.a("globalMetrics").b(vc0.a.b().c(3).a()).a();
        private static final sc0.c e = sc0.c.a("appNamespace").b(vc0.a.b().c(4).a()).a();

        private C0033a() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(ga0.a aVar, sc0.e eVar) throws IOException {
            eVar.add(b, aVar.d());
            eVar.add(c, aVar.c());
            eVar.add(d, aVar.b());
            eVar.add(e, aVar.a());
        }
    }

    private static final class b implements sc0.d<ga0.b> {
        static final b a = new b();
        private static final sc0.c b = sc0.c.a("storageMetrics").b(vc0.a.b().c(1).a()).a();

        private b() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(ga0.b bVar, sc0.e eVar) throws IOException {
            eVar.add(b, bVar.a());
        }
    }

    private static final class c implements sc0.d<ga0.c> {
        static final c a = new c();
        private static final sc0.c b = sc0.c.a("eventsDroppedCount").b(vc0.a.b().c(1).a()).a();
        private static final sc0.c c = sc0.c.a("reason").b(vc0.a.b().c(3).a()).a();

        private c() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(ga0.c cVar, sc0.e eVar) throws IOException {
            eVar.add(b, cVar.a());
            eVar.add(c, cVar.b());
        }
    }

    private static final class d implements sc0.d<ga0.d> {
        static final d a = new d();
        private static final sc0.c b = sc0.c.a("logSource").b(vc0.a.b().c(1).a()).a();
        private static final sc0.c c = sc0.c.a("logEventDropped").b(vc0.a.b().c(2).a()).a();

        private d() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(ga0.d dVar, sc0.e eVar) throws IOException {
            eVar.add(b, dVar.b());
            eVar.add(c, dVar.a());
        }
    }

    private static final class e implements sc0.d<l> {
        static final e a = new e();
        private static final sc0.c b = sc0.c.d("clientMetrics");

        private e() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(l lVar, sc0.e eVar) throws IOException {
            eVar.add(b, lVar.b());
        }
    }

    private static final class f implements sc0.d<ga0.e> {
        static final f a = new f();
        private static final sc0.c b = sc0.c.a("currentCacheSizeBytes").b(vc0.a.b().c(1).a()).a();
        private static final sc0.c c = sc0.c.a("maxCacheSizeBytes").b(vc0.a.b().c(2).a()).a();

        private f() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(ga0.e eVar, sc0.e eVar2) throws IOException {
            eVar2.add(b, eVar.a());
            eVar2.add(c, eVar.b());
        }
    }

    private static final class g implements sc0.d<ga0.f> {
        static final g a = new g();
        private static final sc0.c b = sc0.c.a("startMs").b(vc0.a.b().c(1).a()).a();
        private static final sc0.c c = sc0.c.a("endMs").b(vc0.a.b().c(2).a()).a();

        private g() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(ga0.f fVar, sc0.e eVar) throws IOException {
            eVar.add(b, fVar.b());
            eVar.add(c, fVar.a());
        }
    }

    private a() {
    }

    public void configure(tc0.b<?> bVar) {
        bVar.registerEncoder(l.class, e.a);
        bVar.registerEncoder(ga0.a.class, C0033a.a);
        bVar.registerEncoder(ga0.f.class, g.a);
        bVar.registerEncoder(ga0.d.class, d.a);
        bVar.registerEncoder(ga0.c.class, c.a);
        bVar.registerEncoder(ga0.b.class, b.a);
        bVar.registerEncoder(ga0.e.class, f.a);
    }
}
