package com.disney.wdpro.httpclient;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class z implements tk0.e<y> {
    private final tk0.j<com.disney.wdpro.httpclient.authentication.a> authConfigProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authManagerProvider;
    private final tk0.j<l> clientProvider;

    private z(tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar, tk0.j<l> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.a> jVar3) {
        this.authManagerProvider = jVar;
        this.clientProvider = jVar2;
        this.authConfigProvider = jVar3;
    }

    public static z a(tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar, tk0.j<l> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.a> jVar3) {
        return new z(jVar, jVar2, jVar3);
    }

    public static y c(com.disney.wdpro.httpclient.authentication.f fVar, l lVar, com.disney.wdpro.httpclient.authentication.a aVar) {
        return new y(fVar, lVar, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public y get() {
        return c((com.disney.wdpro.httpclient.authentication.f) this.authManagerProvider.get(), (l) this.clientProvider.get(), (com.disney.wdpro.httpclient.authentication.a) this.authConfigProvider.get());
    }
}
