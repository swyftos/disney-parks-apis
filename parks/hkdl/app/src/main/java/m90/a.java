package m90;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class a implements mc0.a {
    public static final mc0.a a = new a();

    /* JADX INFO: renamed from: m90.a$a, reason: collision with other inner class name */
    private static final class C0039a implements lc0.d<p90.a> {
        static final C0039a a = new C0039a();
        private static final lc0.c b = lc0.c.a("window").b(oc0.a.b().c(1).a()).a();
        private static final lc0.c c = lc0.c.a("logSourceMetrics").b(oc0.a.b().c(2).a()).a();
        private static final lc0.c d = lc0.c.a("globalMetrics").b(oc0.a.b().c(3).a()).a();
        private static final lc0.c e = lc0.c.a("appNamespace").b(oc0.a.b().c(4).a()).a();

        private C0039a() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(p90.a aVar, lc0.e eVar) throws IOException {
            eVar.add(b, aVar.d());
            eVar.add(c, aVar.c());
            eVar.add(d, aVar.b());
            eVar.add(e, aVar.a());
        }
    }

    private static final class b implements lc0.d<p90.b> {
        static final b a = new b();
        private static final lc0.c b = lc0.c.a("storageMetrics").b(oc0.a.b().c(1).a()).a();

        private b() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(p90.b bVar, lc0.e eVar) throws IOException {
            eVar.add(b, bVar.a());
        }
    }

    private static final class c implements lc0.d<p90.c> {
        static final c a = new c();
        private static final lc0.c b = lc0.c.a("eventsDroppedCount").b(oc0.a.b().c(1).a()).a();
        private static final lc0.c c = lc0.c.a("reason").b(oc0.a.b().c(3).a()).a();

        private c() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(p90.c cVar, lc0.e eVar) throws IOException {
            eVar.add(b, cVar.a());
            eVar.add(c, cVar.b());
        }
    }

    private static final class d implements lc0.d<p90.d> {
        static final d a = new d();
        private static final lc0.c b = lc0.c.a("logSource").b(oc0.a.b().c(1).a()).a();
        private static final lc0.c c = lc0.c.a("logEventDropped").b(oc0.a.b().c(2).a()).a();

        private d() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(p90.d dVar, lc0.e eVar) throws IOException {
            eVar.add(b, dVar.b());
            eVar.add(c, dVar.a());
        }
    }

    private static final class e implements lc0.d<l> {
        static final e a = new e();
        private static final lc0.c b = lc0.c.d("clientMetrics");

        private e() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(l lVar, lc0.e eVar) throws IOException {
            eVar.add(b, lVar.b());
        }
    }

    private static final class f implements lc0.d<p90.e> {
        static final f a = new f();
        private static final lc0.c b = lc0.c.a("currentCacheSizeBytes").b(oc0.a.b().c(1).a()).a();
        private static final lc0.c c = lc0.c.a("maxCacheSizeBytes").b(oc0.a.b().c(2).a()).a();

        private f() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(p90.e eVar, lc0.e eVar2) throws IOException {
            eVar2.add(b, eVar.a());
            eVar2.add(c, eVar.b());
        }
    }

    private static final class g implements lc0.d<p90.f> {
        static final g a = new g();
        private static final lc0.c b = lc0.c.a("startMs").b(oc0.a.b().c(1).a()).a();
        private static final lc0.c c = lc0.c.a("endMs").b(oc0.a.b().c(2).a()).a();

        private g() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(p90.f fVar, lc0.e eVar) throws IOException {
            eVar.add(b, fVar.b());
            eVar.add(c, fVar.a());
        }
    }

    private a() {
    }

    public void configure(mc0.b<?> bVar) {
        bVar.registerEncoder(l.class, e.a);
        bVar.registerEncoder(p90.a.class, C0039a.a);
        bVar.registerEncoder(p90.f.class, g.a);
        bVar.registerEncoder(p90.d.class, d.a);
        bVar.registerEncoder(p90.c.class, c.a);
        bVar.registerEncoder(p90.b.class, b.a);
        bVar.registerEncoder(p90.e.class, f.a);
    }
}
