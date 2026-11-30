package v80;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class a implements lb0.a {
    public static final lb0.a a = new a();

    /* JADX INFO: renamed from: v80.a$a, reason: collision with other inner class name */
    private static final class C0012a implements kb0.d<y80.a> {
        static final C0012a a = new C0012a();
        private static final kb0.c b = kb0.c.a("window").b(nb0.a.b().c(1).a()).a();
        private static final kb0.c c = kb0.c.a("logSourceMetrics").b(nb0.a.b().c(2).a()).a();
        private static final kb0.c d = kb0.c.a("globalMetrics").b(nb0.a.b().c(3).a()).a();
        private static final kb0.c e = kb0.c.a("appNamespace").b(nb0.a.b().c(4).a()).a();

        private C0012a() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(y80.a aVar, kb0.e eVar) throws IOException {
            eVar.add(b, aVar.d());
            eVar.add(c, aVar.c());
            eVar.add(d, aVar.b());
            eVar.add(e, aVar.a());
        }
    }

    private static final class b implements kb0.d<y80.b> {
        static final b a = new b();
        private static final kb0.c b = kb0.c.a("storageMetrics").b(nb0.a.b().c(1).a()).a();

        private b() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(y80.b bVar, kb0.e eVar) throws IOException {
            eVar.add(b, bVar.a());
        }
    }

    private static final class c implements kb0.d<y80.c> {
        static final c a = new c();
        private static final kb0.c b = kb0.c.a("eventsDroppedCount").b(nb0.a.b().c(1).a()).a();
        private static final kb0.c c = kb0.c.a("reason").b(nb0.a.b().c(3).a()).a();

        private c() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(y80.c cVar, kb0.e eVar) throws IOException {
            eVar.add(b, cVar.a());
            eVar.add(c, cVar.b());
        }
    }

    private static final class d implements kb0.d<y80.d> {
        static final d a = new d();
        private static final kb0.c b = kb0.c.a("logSource").b(nb0.a.b().c(1).a()).a();
        private static final kb0.c c = kb0.c.a("logEventDropped").b(nb0.a.b().c(2).a()).a();

        private d() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(y80.d dVar, kb0.e eVar) throws IOException {
            eVar.add(b, dVar.b());
            eVar.add(c, dVar.a());
        }
    }

    private static final class e implements kb0.d<l> {
        static final e a = new e();
        private static final kb0.c b = kb0.c.d("clientMetrics");

        private e() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(l lVar, kb0.e eVar) throws IOException {
            eVar.add(b, lVar.b());
        }
    }

    private static final class f implements kb0.d<y80.e> {
        static final f a = new f();
        private static final kb0.c b = kb0.c.a("currentCacheSizeBytes").b(nb0.a.b().c(1).a()).a();
        private static final kb0.c c = kb0.c.a("maxCacheSizeBytes").b(nb0.a.b().c(2).a()).a();

        private f() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(y80.e eVar, kb0.e eVar2) throws IOException {
            eVar2.add(b, eVar.a());
            eVar2.add(c, eVar.b());
        }
    }

    private static final class g implements kb0.d<y80.f> {
        static final g a = new g();
        private static final kb0.c b = kb0.c.a("startMs").b(nb0.a.b().c(1).a()).a();
        private static final kb0.c c = kb0.c.a("endMs").b(nb0.a.b().c(2).a()).a();

        private g() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(y80.f fVar, kb0.e eVar) throws IOException {
            eVar.add(b, fVar.b());
            eVar.add(c, fVar.a());
        }
    }

    private a() {
    }

    public void configure(lb0.b<?> bVar) {
        bVar.registerEncoder(l.class, e.a);
        bVar.registerEncoder(y80.a.class, C0012a.a);
        bVar.registerEncoder(y80.f.class, g.a);
        bVar.registerEncoder(y80.d.class, d.a);
        bVar.registerEncoder(y80.c.class, c.a);
        bVar.registerEncoder(y80.b.class, b.a);
        bVar.registerEncoder(y80.e.class, f.a);
    }
}
