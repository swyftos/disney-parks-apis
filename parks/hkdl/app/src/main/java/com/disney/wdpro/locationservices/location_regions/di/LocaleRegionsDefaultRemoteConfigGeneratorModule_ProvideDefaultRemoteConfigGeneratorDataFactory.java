package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.default_remote_config.DefaultRemoteConfigHolderProvider;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.default_remote_config.default_config_generator.DefaultRemoteConfigGeneratorData;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.default_remote_config.default_config_generator.DefaultRemoteConfigGeneratorDataMapper;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocaleRegionsDefaultRemoteConfigGeneratorModule_ProvideDefaultRemoteConfigGeneratorDataFactory implements e<DefaultRemoteConfigGeneratorData> {
    private final j<DefaultRemoteConfigHolderProvider> holderProvider;
    private final j<DefaultRemoteConfigGeneratorDataMapper> mapperProvider;
    private final LocaleRegionsDefaultRemoteConfigGeneratorModule module;

    private LocaleRegionsDefaultRemoteConfigGeneratorModule_ProvideDefaultRemoteConfigGeneratorDataFactory(LocaleRegionsDefaultRemoteConfigGeneratorModule localeRegionsDefaultRemoteConfigGeneratorModule, j<DefaultRemoteConfigHolderProvider> jVar, j<DefaultRemoteConfigGeneratorDataMapper> jVar2) {
        this.module = localeRegionsDefaultRemoteConfigGeneratorModule;
        this.holderProvider = jVar;
        this.mapperProvider = jVar2;
    }

    public static LocaleRegionsDefaultRemoteConfigGeneratorModule_ProvideDefaultRemoteConfigGeneratorDataFactory create(LocaleRegionsDefaultRemoteConfigGeneratorModule localeRegionsDefaultRemoteConfigGeneratorModule, j<DefaultRemoteConfigHolderProvider> jVar, j<DefaultRemoteConfigGeneratorDataMapper> jVar2) {
        return new LocaleRegionsDefaultRemoteConfigGeneratorModule_ProvideDefaultRemoteConfigGeneratorDataFactory(localeRegionsDefaultRemoteConfigGeneratorModule, jVar, jVar2);
    }

    public static DefaultRemoteConfigGeneratorData provideDefaultRemoteConfigGeneratorData(LocaleRegionsDefaultRemoteConfigGeneratorModule localeRegionsDefaultRemoteConfigGeneratorModule, DefaultRemoteConfigHolderProvider defaultRemoteConfigHolderProvider, DefaultRemoteConfigGeneratorDataMapper defaultRemoteConfigGeneratorDataMapper) {
        return (DefaultRemoteConfigGeneratorData) i.e(localeRegionsDefaultRemoteConfigGeneratorModule.provideDefaultRemoteConfigGeneratorData(defaultRemoteConfigHolderProvider, defaultRemoteConfigGeneratorDataMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DefaultRemoteConfigGeneratorData m381get() {
        return provideDefaultRemoteConfigGeneratorData(this.module, (DefaultRemoteConfigHolderProvider) this.holderProvider.get(), (DefaultRemoteConfigGeneratorDataMapper) this.mapperProvider.get());
    }
}
