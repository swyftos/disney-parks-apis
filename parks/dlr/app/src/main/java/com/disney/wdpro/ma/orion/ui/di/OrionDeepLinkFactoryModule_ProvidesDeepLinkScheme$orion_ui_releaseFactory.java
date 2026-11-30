package com.disney.wdpro.ma.orion.ui.di;

import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionDeepLinkFactoryModule_ProvidesDeepLinkScheme$orion_ui_releaseFactory implements tk0.e<OrionDeepLinkFactoryModule.PamDeepLinkScheme> {
    private final OrionDeepLinkFactoryModule module;
    private final tk0.j<MAParkAppConfiguration> parkAppConfigurationProvider;

    private OrionDeepLinkFactoryModule_ProvidesDeepLinkScheme$orion_ui_releaseFactory(OrionDeepLinkFactoryModule orionDeepLinkFactoryModule, tk0.j<MAParkAppConfiguration> jVar) {
        this.module = orionDeepLinkFactoryModule;
        this.parkAppConfigurationProvider = jVar;
    }

    public static OrionDeepLinkFactoryModule_ProvidesDeepLinkScheme$orion_ui_releaseFactory create(OrionDeepLinkFactoryModule orionDeepLinkFactoryModule, tk0.j<MAParkAppConfiguration> jVar) {
        return new OrionDeepLinkFactoryModule_ProvidesDeepLinkScheme$orion_ui_releaseFactory(orionDeepLinkFactoryModule, jVar);
    }

    public static OrionDeepLinkFactoryModule.PamDeepLinkScheme providesDeepLinkScheme$orion_ui_release(OrionDeepLinkFactoryModule orionDeepLinkFactoryModule, MAParkAppConfiguration mAParkAppConfiguration) {
        return (OrionDeepLinkFactoryModule.PamDeepLinkScheme) tk0.i.e(orionDeepLinkFactoryModule.providesDeepLinkScheme$orion_ui_release(mAParkAppConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionDeepLinkFactoryModule.PamDeepLinkScheme m198get() {
        return providesDeepLinkScheme$orion_ui_release(this.module, (MAParkAppConfiguration) this.parkAppConfigurationProvider.get());
    }
}
