package com.disney.wdpro.httpclient;

import com.disney.wdpro.httpclient.authentication.AuthConfig;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;

/* JADX INFO: loaded from: classes3.dex */
public final class y implements jm0.e<x> {
    private final jm0.j<AuthConfig> authConfigProvider;
    private final jm0.j<AuthenticationManager> authManagerProvider;
    private final jm0.j<l> clientProvider;

    private y(jm0.j<AuthenticationManager> jVar, jm0.j<l> jVar2, jm0.j<AuthConfig> jVar3) {
        this.authManagerProvider = jVar;
        this.clientProvider = jVar2;
        this.authConfigProvider = jVar3;
    }

    public static y a(jm0.j<AuthenticationManager> jVar, jm0.j<l> jVar2, jm0.j<AuthConfig> jVar3) {
        return new y(jVar, jVar2, jVar3);
    }

    public static x c(AuthenticationManager authenticationManager, l lVar, AuthConfig authConfig) {
        return new x(authenticationManager, lVar, authConfig);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x get() {
        return c((AuthenticationManager) this.authManagerProvider.get(), (l) this.clientProvider.get(), (AuthConfig) this.authConfigProvider.get());
    }
}
