package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class k7 implements jm0.e<com.disney.wdpro.httpclient.l> {
    private final jm0.j<az.a> akamaiManagerProvider;
    private final jm0.j<com.disney.wdpro.httpclient.h.a> decoderProvider;
    private final jm0.j<com.disney.wdpro.httpclient.o> httpClientAdapterProvider;
    private final jm0.j<com.disney.wdpro.httpclient.l.b> interceptorFactoryProvider;
    private final i7 module;

    private k7(i7 i7Var, jm0.j<com.disney.wdpro.httpclient.o> jVar, jm0.j<com.disney.wdpro.httpclient.l.b> jVar2, jm0.j<com.disney.wdpro.httpclient.h.a> jVar3, jm0.j<az.a> jVar4) {
        this.module = i7Var;
        this.httpClientAdapterProvider = jVar;
        this.interceptorFactoryProvider = jVar2;
        this.decoderProvider = jVar3;
        this.akamaiManagerProvider = jVar4;
    }

    public static k7 a(i7 i7Var, jm0.j<com.disney.wdpro.httpclient.o> jVar, jm0.j<com.disney.wdpro.httpclient.l.b> jVar2, jm0.j<com.disney.wdpro.httpclient.h.a> jVar3, jm0.j<az.a> jVar4) {
        return new k7(i7Var, jVar, jVar2, jVar3, jVar4);
    }

    public static com.disney.wdpro.httpclient.l c(i7 i7Var, com.disney.wdpro.httpclient.o oVar, com.disney.wdpro.httpclient.l.b bVar, com.disney.wdpro.httpclient.h.a aVar, az.a aVar2) {
        return (com.disney.wdpro.httpclient.l) jm0.i.e(i7Var.b(oVar, bVar, aVar, aVar2));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.httpclient.l get() {
        return c(this.module, (com.disney.wdpro.httpclient.o) this.httpClientAdapterProvider.get(), (com.disney.wdpro.httpclient.l.b) this.interceptorFactoryProvider.get(), (com.disney.wdpro.httpclient.h.a) this.decoderProvider.get(), (az.a) this.akamaiManagerProvider.get());
    }
}
