package com.google.firebase.messaging;

import java.io.IOException;

/* JADX INFO: loaded from: classes35.dex */
public final class a implements tc0.a {
    public static final tc0.a a = new a();

    /* JADX INFO: renamed from: com.google.firebase.messaging.a$a, reason: collision with other inner class name */
    private static final class C0033a implements sc0.d<gd0.a> {
        static final C0033a a = new C0033a();
        private static final sc0.c b = sc0.c.a("projectNumber").b(vc0.a.b().c(1).a()).a();
        private static final sc0.c c = sc0.c.a("messageId").b(vc0.a.b().c(2).a()).a();
        private static final sc0.c d = sc0.c.a("instanceId").b(vc0.a.b().c(3).a()).a();
        private static final sc0.c e = sc0.c.a("messageType").b(vc0.a.b().c(4).a()).a();
        private static final sc0.c f = sc0.c.a("sdkPlatform").b(vc0.a.b().c(5).a()).a();
        private static final sc0.c g = sc0.c.a("packageName").b(vc0.a.b().c(6).a()).a();
        private static final sc0.c h = sc0.c.a("collapseKey").b(vc0.a.b().c(7).a()).a();
        private static final sc0.c i = sc0.c.a("priority").b(vc0.a.b().c(8).a()).a();
        private static final sc0.c j = sc0.c.a("ttl").b(vc0.a.b().c(9).a()).a();
        private static final sc0.c k = sc0.c.a("topic").b(vc0.a.b().c(10).a()).a();
        private static final sc0.c l = sc0.c.a("bulkId").b(vc0.a.b().c(11).a()).a();
        private static final sc0.c m = sc0.c.a("event").b(vc0.a.b().c(12).a()).a();
        private static final sc0.c n = sc0.c.a("analyticsLabel").b(vc0.a.b().c(13).a()).a();
        private static final sc0.c o = sc0.c.a("campaignId").b(vc0.a.b().c(14).a()).a();
        private static final sc0.c p = sc0.c.a("composerLabel").b(vc0.a.b().c(15).a()).a();

        private C0033a() {
        }

        @Override // sc0.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(gd0.a aVar, sc0.e eVar) throws IOException {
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

    private static final class b implements sc0.d<gd0.b> {
        static final b a = new b();
        private static final sc0.c b = sc0.c.a("messagingClientEvent").b(vc0.a.b().c(1).a()).a();

        private b() {
        }

        @Override // sc0.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(gd0.b bVar, sc0.e eVar) throws IOException {
            eVar.add(b, bVar.a());
        }
    }

    private static final class c implements sc0.d<o0> {
        static final c a = new c();
        private static final sc0.c b = sc0.c.d("messagingClientEventExtension");

        private c() {
        }

        @Override // sc0.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(o0 o0Var, sc0.e eVar) throws IOException {
            eVar.add(b, o0Var.b());
        }
    }

    private a() {
    }

    @Override // tc0.a
    public void configure(tc0.b<?> bVar) {
        bVar.registerEncoder(o0.class, c.a);
        bVar.registerEncoder(gd0.b.class, b.a);
        bVar.registerEncoder(gd0.a.class, C0033a.a);
    }
}
