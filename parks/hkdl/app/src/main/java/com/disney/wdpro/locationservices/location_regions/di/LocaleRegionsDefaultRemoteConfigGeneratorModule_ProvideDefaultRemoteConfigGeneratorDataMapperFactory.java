package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.default_remote_config.default_config_generator.DefaultRemoteConfigGeneratorDataMapper;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocaleRegionsDefaultRemoteConfigGeneratorModule_ProvideDefaultRemoteConfigGeneratorDataMapperFactory implements e<DefaultRemoteConfigGeneratorDataMapper> {
    private final LocaleRegionsDefaultRemoteConfigGeneratorModule module;

    private LocaleRegionsDefaultRemoteConfigGeneratorModule_ProvideDefaultRemoteConfigGeneratorDataMapperFactory(LocaleRegionsDefaultRemoteConfigGeneratorModule localeRegionsDefaultRemoteConfigGeneratorModule) {
        this.module = localeRegionsDefaultRemoteConfigGeneratorModule;
    }

    public static LocaleRegionsDefaultRemoteConfigGeneratorModule_ProvideDefaultRemoteConfigGeneratorDataMapperFactory create(LocaleRegionsDefaultRemoteConfigGeneratorModule localeRegionsDefaultRemoteConfigGeneratorModule) {
        return new LocaleRegionsDefaultRemoteConfigGeneratorModule_ProvideDefaultRemoteConfigGeneratorDataMapperFactory(localeRegionsDefaultRemoteConfigGeneratorModule);
    }

    public static DefaultRemoteConfigGeneratorDataMapper provideDefaultRemoteConfigGeneratorDataMapper(LocaleRegionsDefaultRemoteConfigGeneratorModule localeRegionsDefaultRemoteConfigGeneratorModule) {
        return (DefaultRemoteConfigGeneratorDataMapper) i.e(localeRegionsDefaultRemoteConfigGeneratorModule.provideDefaultRemoteConfigGeneratorDataMapper());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DefaultRemoteConfigGeneratorDataMapper m382get() {
        return provideDefaultRemoteConfigGeneratorDataMapper(this.module);
    }
}
