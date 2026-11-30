package com.disney.wdpro.ma.das.services.auth;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class AuthenticationManagerSwidProvider_Factory implements e<AuthenticationManagerSwidProvider> {
    private final j<AuthenticationManager> authenticationManagerProvider;

    private AuthenticationManagerSwidProvider_Factory(j<AuthenticationManager> jVar) {
        this.authenticationManagerProvider = jVar;
    }

    public static AuthenticationManagerSwidProvider_Factory create(j<AuthenticationManager> jVar) {
        return new AuthenticationManagerSwidProvider_Factory(jVar);
    }

    public static AuthenticationManagerSwidProvider newInstance(AuthenticationManager authenticationManager) {
        return new AuthenticationManagerSwidProvider(authenticationManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AuthenticationManagerSwidProvider m41get() {
        return newInstance((AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
