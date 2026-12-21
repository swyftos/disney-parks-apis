package com.google.firebase.messaging;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.firebase.messaging.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3237a implements U5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final U5.a f31992a = new C3237a();

    /* JADX INFO: renamed from: com.google.firebase.messaging.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    private static final class C0307a implements T5.c<p099h6.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C0307a f31993a = new C0307a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final T5.b f31994b = T5.b.a("projectNumber").b(W5.a.b().c(1).a()).a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final T5.b f31995c = T5.b.a("messageId").b(W5.a.b().c(2).a()).a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final T5.b f31996d = T5.b.a("instanceId").b(W5.a.b().c(3).a()).a();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final T5.b f31997e = T5.b.a("messageType").b(W5.a.b().c(4).a()).a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final T5.b f31998f = T5.b.a("sdkPlatform").b(W5.a.b().c(5).a()).a();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final T5.b f31999g = T5.b.a("packageName").b(W5.a.b().c(6).a()).a();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final T5.b f32000h = T5.b.a("collapseKey").b(W5.a.b().c(7).a()).a();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final T5.b f32001i = T5.b.a("priority").b(W5.a.b().c(8).a()).a();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final T5.b f32002j = T5.b.a("ttl").b(W5.a.b().c(9).a()).a();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final T5.b f32003k = T5.b.a("topic").b(W5.a.b().c(10).a()).a();

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final T5.b f32004l = T5.b.a("bulkId").b(W5.a.b().c(11).a()).a();

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final T5.b f32005m = T5.b.a("event").b(W5.a.b().c(12).a()).a();

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final T5.b f32006n = T5.b.a("analyticsLabel").b(W5.a.b().c(13).a()).a();

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final T5.b f32007o = T5.b.a("campaignId").b(W5.a.b().c(14).a()).a();

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final T5.b f32008p = T5.b.a("composerLabel").b(W5.a.b().c(15).a()).a();

        private C0307a() {
        }

        @Override // T5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p099h6.a aVar, T5.d dVar) throws IOException {
            dVar.c(f31994b, aVar.l());
            dVar.e(f31995c, aVar.h());
            dVar.e(f31996d, aVar.g());
            dVar.e(f31997e, aVar.i());
            dVar.e(f31998f, aVar.m());
            dVar.e(f31999g, aVar.j());
            dVar.e(f32000h, aVar.d());
            dVar.d(f32001i, aVar.k());
            dVar.d(f32002j, aVar.o());
            dVar.e(f32003k, aVar.n());
            dVar.c(f32004l, aVar.b());
            dVar.e(f32005m, aVar.f());
            dVar.e(f32006n, aVar.a());
            dVar.c(f32007o, aVar.c());
            dVar.e(f32008p, aVar.e());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.messaging.a$b */
    /* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    private static final class b implements T5.c<p099h6.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f32009a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final T5.b f32010b = T5.b.a("messagingClientEvent").b(W5.a.b().c(1).a()).a();

        private b() {
        }

        @Override // T5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p099h6.b bVar, T5.d dVar) throws IOException {
            dVar.e(f32010b, bVar.a());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.messaging.a$c */
    /* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    private static final class c implements T5.c<O> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f32011a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final T5.b f32012b = T5.b.d("messagingClientEventExtension");

        private c() {
        }

        @Override // T5.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(O o10, T5.d dVar) throws IOException {
            dVar.e(f32012b, o10.b());
        }
    }

    private C3237a() {
    }

    @Override // U5.a
    public void a(U5.b<?> bVar) {
        bVar.a(O.class, c.f32011a);
        bVar.a(p099h6.b.class, b.f32009a);
        bVar.a(p099h6.a.class, C0307a.f31993a);
    }
}
