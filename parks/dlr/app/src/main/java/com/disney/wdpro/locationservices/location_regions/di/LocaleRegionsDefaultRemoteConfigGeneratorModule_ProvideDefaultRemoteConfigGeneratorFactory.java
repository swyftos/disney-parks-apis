package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.default_remote_config.DefaultRemoteConfigHolderProvider;
import com.disney.wdpro.locationservices.location_regions.services.client.remote_config.default_config_generator.DefaultRemoteConfigGeneratorServices;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class LocaleRegionsDefaultRemoteConfigGeneratorModule_ProvideDefaultRemoteConfigGeneratorFactory implements e<DefaultRemoteConfigGeneratorServices> {
    private final j<DefaultRemoteConfigHolderProvider> holderProvider;
    private final LocaleRegionsDefaultRemoteConfigGeneratorModule module;

    private LocaleRegionsDefaultRemoteConfigGeneratorModule_ProvideDefaultRemoteConfigGeneratorFactory(LocaleRegionsDefaultRemoteConfigGeneratorModule localeRegionsDefaultRemoteConfigGeneratorModule, j<DefaultRemoteConfigHolderProvider> jVar) {
        this.module = localeRegionsDefaultRemoteConfigGeneratorModule;
        this.holderProvider = jVar;
    }

    public static LocaleRegionsDefaultRemoteConfigGeneratorModule_ProvideDefaultRemoteConfigGeneratorFactory create(LocaleRegionsDefaultRemoteConfigGeneratorModule localeRegionsDefaultRemoteConfigGeneratorModule, j<DefaultRemoteConfigHolderProvider> jVar) {
        return new LocaleRegionsDefaultRemoteConfigGeneratorModule_ProvideDefaultRemoteConfigGeneratorFactory(localeRegionsDefaultRemoteConfigGeneratorModule, jVar);
    }

    public static DefaultRemoteConfigGeneratorServices provideDefaultRemoteConfigGenerator(LocaleRegionsDefaultRemoteConfigGeneratorModule localeRegionsDefaultRemoteConfigGeneratorModule, DefaultRemoteConfigHolderProvider defaultRemoteConfigHolderProvider) {
        return (DefaultRemoteConfigGeneratorServices) i.e(localeRegionsDefaultRemoteConfigGeneratorModule.provideDefaultRemoteConfigGenerator(defaultRemoteConfigHolderProvider));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DefaultRemoteConfigGeneratorServices m121get() {
        return provideDefaultRemoteConfigGenerator(this.module, (DefaultRemoteConfigHolderProvider) this.holderProvider.get());
    }
}
