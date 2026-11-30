package com.disney.wdpro.ma.orion.ui.di;

import com.disney.wdpro.ma.services.di.MAHeaderProvider;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionUiModule_ProvideMAHeaderProvider$orion_ui_releaseFactory implements tk0.e<MAHeaderProvider> {
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final OrionUiModule module;
    private final tk0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;

    private OrionUiModule_ProvideMAHeaderProvider$orion_ui_releaseFactory(OrionUiModule orionUiModule, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar, tk0.j<com.disney.wdpro.commons.n> jVar2) {
        this.module = orionUiModule;
        this.authenticationManagerProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
    }

    public static OrionUiModule_ProvideMAHeaderProvider$orion_ui_releaseFactory create(OrionUiModule orionUiModule, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar, tk0.j<com.disney.wdpro.commons.n> jVar2) {
        return new OrionUiModule_ProvideMAHeaderProvider$orion_ui_releaseFactory(orionUiModule, jVar, jVar2);
    }

    public static MAHeaderProvider provideMAHeaderProvider$orion_ui_release(OrionUiModule orionUiModule, com.disney.wdpro.httpclient.authentication.f fVar, com.disney.wdpro.commons.n nVar) {
        return (MAHeaderProvider) tk0.i.e(orionUiModule.provideMAHeaderProvider$orion_ui_release(fVar, nVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAHeaderProvider m210get() {
        return provideMAHeaderProvider$orion_ui_release(this.module, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get());
    }
}
