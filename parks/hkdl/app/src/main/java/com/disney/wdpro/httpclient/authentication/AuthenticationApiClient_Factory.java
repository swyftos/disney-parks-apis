package com.disney.wdpro.httpclient.authentication;

import com.disney.wdpro.httpclient.l;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class AuthenticationApiClient_Factory implements e<AuthenticationApiClient> {
    private final j<AuthConfig> authConfigProvider;
    private final j<AuthEnvironment> authEnvironmentProvider;
    private final j<l> clientProvider;

    private AuthenticationApiClient_Factory(j<l> jVar, j<AuthEnvironment> jVar2, j<AuthConfig> jVar3) {
        this.clientProvider = jVar;
        this.authEnvironmentProvider = jVar2;
        this.authConfigProvider = jVar3;
    }

    public static AuthenticationApiClient_Factory create(j<l> jVar, j<AuthEnvironment> jVar2, j<AuthConfig> jVar3) {
        return new AuthenticationApiClient_Factory(jVar, jVar2, jVar3);
    }

    public static AuthenticationApiClient newInstance(l lVar, AuthEnvironment authEnvironment, AuthConfig authConfig) {
        return new AuthenticationApiClient(lVar, authEnvironment, authConfig);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AuthenticationApiClient m272get() {
        return newInstance((l) this.clientProvider.get(), (AuthEnvironment) this.authEnvironmentProvider.get(), (AuthConfig) this.authConfigProvider.get());
    }
}
