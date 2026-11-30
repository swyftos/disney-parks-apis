package com.disney.wdpro.httpclient.authentication;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class d implements tk0.e<c> {
    private final tk0.j<a> authConfigProvider;
    private final tk0.j<b> authEnvironmentProvider;
    private final tk0.j<com.disney.wdpro.httpclient.l> clientProvider;

    private d(tk0.j<com.disney.wdpro.httpclient.l> jVar, tk0.j<b> jVar2, tk0.j<a> jVar3) {
        this.clientProvider = jVar;
        this.authEnvironmentProvider = jVar2;
        this.authConfigProvider = jVar3;
    }

    public static d a(tk0.j<com.disney.wdpro.httpclient.l> jVar, tk0.j<b> jVar2, tk0.j<a> jVar3) {
        return new d(jVar, jVar2, jVar3);
    }

    public static c c(com.disney.wdpro.httpclient.l lVar, b bVar, a aVar) {
        return new c(lVar, bVar, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((com.disney.wdpro.httpclient.l) this.clientProvider.get(), (b) this.authEnvironmentProvider.get(), (a) this.authConfigProvider.get());
    }
}
