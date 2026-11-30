package com.disney.wdpro.httpclient;

import com.disney.wdpro.httpclient.authentication.AuthConfig;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class z implements dl0.e<y> {
    private final dl0.j<AuthConfig> authConfigProvider;
    private final dl0.j<AuthenticationManager> authManagerProvider;
    private final dl0.j<l> clientProvider;

    private z(dl0.j<AuthenticationManager> jVar, dl0.j<l> jVar2, dl0.j<AuthConfig> jVar3) {
        this.authManagerProvider = jVar;
        this.clientProvider = jVar2;
        this.authConfigProvider = jVar3;
    }

    public static z a(dl0.j<AuthenticationManager> jVar, dl0.j<l> jVar2, dl0.j<AuthConfig> jVar3) {
        return new z(jVar, jVar2, jVar3);
    }

    public static y c(AuthenticationManager authenticationManager, l lVar, AuthConfig authConfig) {
        return new y(authenticationManager, lVar, authConfig);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public y get() {
        return c((AuthenticationManager) this.authManagerProvider.get(), (l) this.clientProvider.get(), (AuthConfig) this.authConfigProvider.get());
    }
}
