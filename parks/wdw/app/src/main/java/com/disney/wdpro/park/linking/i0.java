package com.disney.wdpro.park.linking;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;

/* JADX INFO: loaded from: classes22.dex */
public final class i0 implements jm0.e<h0> {
    private final jm0.j<AuthenticationManager> authenticaManagerProvider;
    private final jm0.j<e> gamEnvironmentProvider;
    private final jm0.j<com.disney.wdpro.httpclient.x> httpApiClientProvider;

    private i0(jm0.j<com.disney.wdpro.httpclient.x> jVar, jm0.j<e> jVar2, jm0.j<AuthenticationManager> jVar3) {
        this.httpApiClientProvider = jVar;
        this.gamEnvironmentProvider = jVar2;
        this.authenticaManagerProvider = jVar3;
    }

    public static i0 a(jm0.j<com.disney.wdpro.httpclient.x> jVar, jm0.j<e> jVar2, jm0.j<AuthenticationManager> jVar3) {
        return new i0(jVar, jVar2, jVar3);
    }

    public static h0 c(com.disney.wdpro.httpclient.x xVar, e eVar, AuthenticationManager authenticationManager) {
        return new h0(xVar, eVar, authenticationManager);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h0 get() {
        return c((com.disney.wdpro.httpclient.x) this.httpApiClientProvider.get(), (e) this.gamEnvironmentProvider.get(), (AuthenticationManager) this.authenticaManagerProvider.get());
    }
}
