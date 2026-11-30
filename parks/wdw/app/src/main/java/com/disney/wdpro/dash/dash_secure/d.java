package com.disney.wdpro.dash.dash_secure;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;

/* JADX INFO: loaded from: classes35.dex */
public final class d implements jm0.e<c> {
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<com.disney.wdpro.dash.couchbase.j> couchBaseEnvironmentProvider;
    private final jm0.j<com.disney.wdpro.httpclient.l> httpApiClientProvider;

    private d(jm0.j<com.disney.wdpro.dash.couchbase.j> jVar, jm0.j<com.disney.wdpro.httpclient.l> jVar2, jm0.j<AuthenticationManager> jVar3) {
        this.couchBaseEnvironmentProvider = jVar;
        this.httpApiClientProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
    }

    public static d a(jm0.j<com.disney.wdpro.dash.couchbase.j> jVar, jm0.j<com.disney.wdpro.httpclient.l> jVar2, jm0.j<AuthenticationManager> jVar3) {
        return new d(jVar, jVar2, jVar3);
    }

    public static c c(com.disney.wdpro.dash.couchbase.j jVar, com.disney.wdpro.httpclient.l lVar, AuthenticationManager authenticationManager) {
        return new c(jVar, lVar, authenticationManager);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((com.disney.wdpro.dash.couchbase.j) this.couchBaseEnvironmentProvider.get(), (com.disney.wdpro.httpclient.l) this.httpApiClientProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
