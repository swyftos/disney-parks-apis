package com.disney.wdpro.ma.orion.ui.di;

import com.disney.wdpro.ma.orion.domain.repositories.common.OrionDestination;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionDestinationModule_ProvideOrionDestination$orion_ui_releaseFactory implements jm0.e<OrionDestination> {
    private final OrionDestinationModule module;
    private final jm0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;

    private OrionDestinationModule_ProvideOrionDestination$orion_ui_releaseFactory(OrionDestinationModule orionDestinationModule, jm0.j<com.disney.wdpro.commons.n> jVar) {
        this.module = orionDestinationModule;
        this.parkAppConfigurationProvider = jVar;
    }

    public static OrionDestinationModule_ProvideOrionDestination$orion_ui_releaseFactory create(OrionDestinationModule orionDestinationModule, jm0.j<com.disney.wdpro.commons.n> jVar) {
        return new OrionDestinationModule_ProvideOrionDestination$orion_ui_releaseFactory(orionDestinationModule, jVar);
    }

    public static OrionDestination provideOrionDestination$orion_ui_release(OrionDestinationModule orionDestinationModule, com.disney.wdpro.commons.n nVar) {
        return (OrionDestination) jm0.i.e(orionDestinationModule.provideOrionDestination$orion_ui_release(nVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionDestination m201get() {
        return provideOrionDestination$orion_ui_release(this.module, (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get());
    }
}
