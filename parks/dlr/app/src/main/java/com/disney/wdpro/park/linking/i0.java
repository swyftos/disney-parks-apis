package com.disney.wdpro.park.linking;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class i0 implements tk0.e<h0> {
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticaManagerProvider;
    private final tk0.j<e> gamEnvironmentProvider;
    private final tk0.j<com.disney.wdpro.httpclient.y> httpApiClientProvider;

    private i0(tk0.j<com.disney.wdpro.httpclient.y> jVar, tk0.j<e> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3) {
        this.httpApiClientProvider = jVar;
        this.gamEnvironmentProvider = jVar2;
        this.authenticaManagerProvider = jVar3;
    }

    public static i0 a(tk0.j<com.disney.wdpro.httpclient.y> jVar, tk0.j<e> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3) {
        return new i0(jVar, jVar2, jVar3);
    }

    public static h0 c(com.disney.wdpro.httpclient.y yVar, e eVar, com.disney.wdpro.httpclient.authentication.f fVar) {
        return new h0(yVar, eVar, fVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h0 get() {
        return c((com.disney.wdpro.httpclient.y) this.httpApiClientProvider.get(), (e) this.gamEnvironmentProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticaManagerProvider.get());
    }
}
