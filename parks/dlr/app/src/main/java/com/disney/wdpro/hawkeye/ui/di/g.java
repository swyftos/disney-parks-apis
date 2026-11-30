package com.disney.wdpro.hawkeye.ui.di;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.ma.services.di.MAHeaderProvider;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class g implements tk0.e<MAHeaderProvider> {
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final d module;
    private final tk0.j<n> parkAppConfigurationProvider;

    private g(d dVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar, tk0.j<n> jVar2) {
        this.module = dVar;
        this.authenticationManagerProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
    }

    public static g a(d dVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar, tk0.j<n> jVar2) {
        return new g(dVar, jVar, jVar2);
    }

    public static MAHeaderProvider c(d dVar, com.disney.wdpro.httpclient.authentication.f fVar, n nVar) {
        return (MAHeaderProvider) tk0.i.e(dVar.b(fVar, nVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MAHeaderProvider get() {
        return c(this.module, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (n) this.parkAppConfigurationProvider.get());
    }
}
