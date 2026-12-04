package com.google.firebase.messaging;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.firebase.messaging.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1448a implements X5.a {
    public static final X5.a a = new C1448a();

    /* JADX INFO: renamed from: com.google.firebase.messaging.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    private static final class C0073a implements W5.c<p029k6.a> {
        static final C0073a a = new C0073a();
        private static final W5.b b = W5.b.a("projectNumber").b(Z5.a.b().c(1).a()).a();
        private static final W5.b c = W5.b.a("messageId").b(Z5.a.b().c(2).a()).a();
        private static final W5.b d = W5.b.a("instanceId").b(Z5.a.b().c(3).a()).a();
        private static final W5.b e = W5.b.a("messageType").b(Z5.a.b().c(4).a()).a();
        private static final W5.b f = W5.b.a("sdkPlatform").b(Z5.a.b().c(5).a()).a();
        private static final W5.b g = W5.b.a("packageName").b(Z5.a.b().c(6).a()).a();
        private static final W5.b h = W5.b.a("collapseKey").b(Z5.a.b().c(7).a()).a();
        private static final W5.b i = W5.b.a("priority").b(Z5.a.b().c(8).a()).a();
        private static final W5.b j = W5.b.a("ttl").b(Z5.a.b().c(9).a()).a();
        private static final W5.b k = W5.b.a("topic").b(Z5.a.b().c(10).a()).a();
        private static final W5.b l = W5.b.a("bulkId").b(Z5.a.b().c(11).a()).a();
        private static final W5.b m = W5.b.a("event").b(Z5.a.b().c(12).a()).a();
        private static final W5.b n = W5.b.a("analyticsLabel").b(Z5.a.b().c(13).a()).a();
        private static final W5.b o = W5.b.a("campaignId").b(Z5.a.b().c(14).a()).a();
        private static final W5.b p = W5.b.a("composerLabel").b(Z5.a.b().c(15).a()).a();

        private C0073a() {
        }

        @Override // W5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p029k6.a aVar, W5.d dVar) throws IOException {
            dVar.d(b, aVar.l());
            dVar.a(c, aVar.h());
            dVar.a(d, aVar.g());
            dVar.a(e, aVar.i());
            dVar.a(f, aVar.m());
            dVar.a(g, aVar.j());
            dVar.a(h, aVar.d());
            dVar.c(i, aVar.k());
            dVar.c(j, aVar.o());
            dVar.a(k, aVar.n());
            dVar.d(l, aVar.b());
            dVar.a(m, aVar.f());
            dVar.a(n, aVar.a());
            dVar.d(o, aVar.c());
            dVar.a(p, aVar.e());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.messaging.a$b */
    /* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    private static final class b implements W5.c<p029k6.b> {
        static final b a = new b();
        private static final W5.b b = W5.b.a("messagingClientEvent").b(Z5.a.b().c(1).a()).a();

        private b() {
        }

        @Override // W5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p029k6.b bVar, W5.d dVar) throws IOException {
            dVar.a(b, bVar.a());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.messaging.a$c */
    /* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    private static final class c implements W5.c<O> {
        static final c a = new c();
        private static final W5.b b = W5.b.d("messagingClientEventExtension");

        private c() {
        }

        @Override // W5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(O o, W5.d dVar) throws IOException {
            dVar.a(b, o.b());
        }
    }

    private C1448a() {
    }

    @Override // X5.a
    public void a(X5.b<?> bVar) {
        bVar.a(O.class, c.a);
        bVar.a(p029k6.b.class, b.a);
        bVar.a(p029k6.a.class, C0073a.a);
    }
}
