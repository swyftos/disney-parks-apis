package com.disney.wdpro.ma.das.services.auth;

import com.disney.wdpro.httpclient.authentication.f;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class AuthenticationManagerSwidProvider_Factory implements e<AuthenticationManagerSwidProvider> {
    private final j<f> authenticationManagerProvider;

    private AuthenticationManagerSwidProvider_Factory(j<f> jVar) {
        this.authenticationManagerProvider = jVar;
    }

    public static AuthenticationManagerSwidProvider_Factory create(j<f> jVar) {
        return new AuthenticationManagerSwidProvider_Factory(jVar);
    }

    public static AuthenticationManagerSwidProvider newInstance(f fVar) {
        return new AuthenticationManagerSwidProvider(fVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AuthenticationManagerSwidProvider m3get() {
        return newInstance((f) this.authenticationManagerProvider.get());
    }
}
