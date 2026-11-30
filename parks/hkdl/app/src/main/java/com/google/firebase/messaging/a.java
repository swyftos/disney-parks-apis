package com.google.firebase.messaging;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class a implements mc0.a {
    public static final mc0.a a = new a();

    /* JADX INFO: renamed from: com.google.firebase.messaging.a$a, reason: collision with other inner class name */
    private static final class C0033a implements lc0.d<zc0.a> {
        static final C0033a a = new C0033a();
        private static final lc0.c b = lc0.c.a("projectNumber").b(oc0.a.b().c(1).a()).a();
        private static final lc0.c c = lc0.c.a("messageId").b(oc0.a.b().c(2).a()).a();
        private static final lc0.c d = lc0.c.a("instanceId").b(oc0.a.b().c(3).a()).a();
        private static final lc0.c e = lc0.c.a("messageType").b(oc0.a.b().c(4).a()).a();
        private static final lc0.c f = lc0.c.a("sdkPlatform").b(oc0.a.b().c(5).a()).a();
        private static final lc0.c g = lc0.c.a("packageName").b(oc0.a.b().c(6).a()).a();
        private static final lc0.c h = lc0.c.a("collapseKey").b(oc0.a.b().c(7).a()).a();
        private static final lc0.c i = lc0.c.a("priority").b(oc0.a.b().c(8).a()).a();
        private static final lc0.c j = lc0.c.a("ttl").b(oc0.a.b().c(9).a()).a();
        private static final lc0.c k = lc0.c.a("topic").b(oc0.a.b().c(10).a()).a();
        private static final lc0.c l = lc0.c.a("bulkId").b(oc0.a.b().c(11).a()).a();
        private static final lc0.c m = lc0.c.a("event").b(oc0.a.b().c(12).a()).a();
        private static final lc0.c n = lc0.c.a("analyticsLabel").b(oc0.a.b().c(13).a()).a();
        private static final lc0.c o = lc0.c.a("campaignId").b(oc0.a.b().c(14).a()).a();
        private static final lc0.c p = lc0.c.a("composerLabel").b(oc0.a.b().c(15).a()).a();

        private C0033a() {
        }

        @Override // lc0.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(zc0.a aVar, lc0.e eVar) throws IOException {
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

    private static final class b implements lc0.d<zc0.b> {
        static final b a = new b();
        private static final lc0.c b = lc0.c.a("messagingClientEvent").b(oc0.a.b().c(1).a()).a();

        private b() {
        }

        @Override // lc0.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(zc0.b bVar, lc0.e eVar) throws IOException {
            eVar.add(b, bVar.a());
        }
    }

    private static final class c implements lc0.d<o0> {
        static final c a = new c();
        private static final lc0.c b = lc0.c.d("messagingClientEventExtension");

        private c() {
        }

        @Override // lc0.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(o0 o0Var, lc0.e eVar) throws IOException {
            eVar.add(b, o0Var.b());
        }
    }

    private a() {
    }

    @Override // mc0.a
    public void configure(mc0.b<?> bVar) {
        bVar.registerEncoder(o0.class, c.a);
        bVar.registerEncoder(zc0.b.class, b.a);
        bVar.registerEncoder(zc0.a.class, C0033a.a);
    }
}
