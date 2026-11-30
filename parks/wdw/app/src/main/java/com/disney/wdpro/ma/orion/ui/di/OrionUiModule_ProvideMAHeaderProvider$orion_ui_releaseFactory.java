package com.disney.wdpro.ma.orion.ui.di;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.services.di.MAHeaderProvider;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionUiModule_ProvideMAHeaderProvider$orion_ui_releaseFactory implements jm0.e<MAHeaderProvider> {
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final OrionUiModule module;
    private final jm0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;

    private OrionUiModule_ProvideMAHeaderProvider$orion_ui_releaseFactory(OrionUiModule orionUiModule, jm0.j<AuthenticationManager> jVar, jm0.j<com.disney.wdpro.commons.n> jVar2) {
        this.module = orionUiModule;
        this.authenticationManagerProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
    }

    public static OrionUiModule_ProvideMAHeaderProvider$orion_ui_releaseFactory create(OrionUiModule orionUiModule, jm0.j<AuthenticationManager> jVar, jm0.j<com.disney.wdpro.commons.n> jVar2) {
        return new OrionUiModule_ProvideMAHeaderProvider$orion_ui_releaseFactory(orionUiModule, jVar, jVar2);
    }

    public static MAHeaderProvider provideMAHeaderProvider$orion_ui_release(OrionUiModule orionUiModule, AuthenticationManager authenticationManager, com.disney.wdpro.commons.n nVar) {
        return (MAHeaderProvider) jm0.i.e(orionUiModule.provideMAHeaderProvider$orion_ui_release(authenticationManager, nVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAHeaderProvider m210get() {
        return provideMAHeaderProvider$orion_ui_release(this.module, (AuthenticationManager) this.authenticationManagerProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get());
    }
}
