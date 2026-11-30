package com.disney.wdpro.hawkeye.ui.di;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.services.di.MAHeaderProvider;

/* JADX INFO: loaded from: classes37.dex */
public final class g implements jm0.e<MAHeaderProvider> {
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final d module;
    private final jm0.j<n> parkAppConfigurationProvider;

    private g(d dVar, jm0.j<AuthenticationManager> jVar, jm0.j<n> jVar2) {
        this.module = dVar;
        this.authenticationManagerProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
    }

    public static g a(d dVar, jm0.j<AuthenticationManager> jVar, jm0.j<n> jVar2) {
        return new g(dVar, jVar, jVar2);
    }

    public static MAHeaderProvider c(d dVar, AuthenticationManager authenticationManager, n nVar) {
        return (MAHeaderProvider) jm0.i.e(dVar.b(authenticationManager, nVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MAHeaderProvider get() {
        return c(this.module, (AuthenticationManager) this.authenticationManagerProvider.get(), (n) this.parkAppConfigurationProvider.get());
    }
}
