package com.disney.wdpro.dash.dash_secure;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class d implements tk0.e<c> {
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<com.disney.wdpro.dash.couchbase.j> couchBaseEnvironmentProvider;
    private final tk0.j<com.disney.wdpro.httpclient.l> httpApiClientProvider;

    private d(tk0.j<com.disney.wdpro.dash.couchbase.j> jVar, tk0.j<com.disney.wdpro.httpclient.l> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3) {
        this.couchBaseEnvironmentProvider = jVar;
        this.httpApiClientProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
    }

    public static d a(tk0.j<com.disney.wdpro.dash.couchbase.j> jVar, tk0.j<com.disney.wdpro.httpclient.l> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3) {
        return new d(jVar, jVar2, jVar3);
    }

    public static c c(com.disney.wdpro.dash.couchbase.j jVar, com.disney.wdpro.httpclient.l lVar, com.disney.wdpro.httpclient.authentication.f fVar) {
        return new c(jVar, lVar, fVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((com.disney.wdpro.dash.couchbase.j) this.couchBaseEnvironmentProvider.get(), (com.disney.wdpro.httpclient.l) this.httpApiClientProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
    }
}
