package com.google.firebase.messaging;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class a implements lb0.a {
    public static final lb0.a a = new a();

    /* JADX INFO: renamed from: com.google.firebase.messaging.a$a, reason: collision with other inner class name */
    private static final class C0005a implements kb0.d<yb0.a> {
        static final C0005a a = new C0005a();
        private static final kb0.c b = kb0.c.a("projectNumber").b(nb0.a.b().c(1).a()).a();
        private static final kb0.c c = kb0.c.a("messageId").b(nb0.a.b().c(2).a()).a();
        private static final kb0.c d = kb0.c.a("instanceId").b(nb0.a.b().c(3).a()).a();
        private static final kb0.c e = kb0.c.a("messageType").b(nb0.a.b().c(4).a()).a();
        private static final kb0.c f = kb0.c.a("sdkPlatform").b(nb0.a.b().c(5).a()).a();
        private static final kb0.c g = kb0.c.a("packageName").b(nb0.a.b().c(6).a()).a();
        private static final kb0.c h = kb0.c.a("collapseKey").b(nb0.a.b().c(7).a()).a();
        private static final kb0.c i = kb0.c.a("priority").b(nb0.a.b().c(8).a()).a();
        private static final kb0.c j = kb0.c.a("ttl").b(nb0.a.b().c(9).a()).a();
        private static final kb0.c k = kb0.c.a("topic").b(nb0.a.b().c(10).a()).a();
        private static final kb0.c l = kb0.c.a("bulkId").b(nb0.a.b().c(11).a()).a();
        private static final kb0.c m = kb0.c.a("event").b(nb0.a.b().c(12).a()).a();
        private static final kb0.c n = kb0.c.a("analyticsLabel").b(nb0.a.b().c(13).a()).a();
        private static final kb0.c o = kb0.c.a("campaignId").b(nb0.a.b().c(14).a()).a();
        private static final kb0.c p = kb0.c.a("composerLabel").b(nb0.a.b().c(15).a()).a();

        private C0005a() {
        }

        @Override // kb0.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(yb0.a aVar, kb0.e eVar) throws IOException {
            eVar.add(b, aVar.l());
            eVar.add(c, aVar.h());
            eVar.add(d, aVar.g());
            eVar.add(e, aVar.i());
            eVar.add(f, aVar.m());
            eVar.add(g, aVar.j());
            eVar.add(h, aVar.d());
            eVar.add(i, aVar.k());
            eVar.add(j, aVar.o());
            eVar.add(k, aVar.n());
            eVar.add(l, aVar.b());
            eVar.add(m, aVar.f());
            eVar.add(n, aVar.a());
            eVar.add(o, aVar.c());
            eVar.add(p, aVar.e());
        }
    }

    private static final class b implements kb0.d<yb0.b> {
        static final b a = new b();
        private static final kb0.c b = kb0.c.a("messagingClientEvent").b(nb0.a.b().c(1).a()).a();

        private b() {
        }

        @Override // kb0.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(yb0.b bVar, kb0.e eVar) throws IOException {
            eVar.add(b, bVar.a());
        }
    }

    private static final class c implements kb0.d<o0> {
        static final c a = new c();
        private static final kb0.c b = kb0.c.d("messagingClientEventExtension");

        private c() {
        }

        @Override // kb0.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(o0 o0Var, kb0.e eVar) throws IOException {
            eVar.add(b, o0Var.b());
        }
    }

    private a() {
    }

    @Override // lb0.a
    public void configure(lb0.b<?> bVar) {
        bVar.registerEncoder(o0.class, c.a);
        bVar.registerEncoder(yb0.b.class, b.a);
        bVar.registerEncoder(yb0.a.class, C0005a.a);
    }
}
