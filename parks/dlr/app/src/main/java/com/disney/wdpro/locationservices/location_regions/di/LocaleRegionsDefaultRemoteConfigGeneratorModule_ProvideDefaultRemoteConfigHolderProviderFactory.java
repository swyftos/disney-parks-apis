package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.commons.DeviceInfo;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.default_remote_config.DefaultRemoteConfigHolderProvider;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class LocaleRegionsDefaultRemoteConfigGeneratorModule_ProvideDefaultRemoteConfigHolderProviderFactory implements e<DefaultRemoteConfigHolderProvider> {
    private final j<DeviceInfo> deviceInfoProvider;
    private final LocaleRegionsDefaultRemoteConfigGeneratorModule module;

    private LocaleRegionsDefaultRemoteConfigGeneratorModule_ProvideDefaultRemoteConfigHolderProviderFactory(LocaleRegionsDefaultRemoteConfigGeneratorModule localeRegionsDefaultRemoteConfigGeneratorModule, j<DeviceInfo> jVar) {
        this.module = localeRegionsDefaultRemoteConfigGeneratorModule;
        this.deviceInfoProvider = jVar;
    }

    public static LocaleRegionsDefaultRemoteConfigGeneratorModule_ProvideDefaultRemoteConfigHolderProviderFactory create(LocaleRegionsDefaultRemoteConfigGeneratorModule localeRegionsDefaultRemoteConfigGeneratorModule, j<DeviceInfo> jVar) {
        return new LocaleRegionsDefaultRemoteConfigGeneratorModule_ProvideDefaultRemoteConfigHolderProviderFactory(localeRegionsDefaultRemoteConfigGeneratorModule, jVar);
    }

    public static DefaultRemoteConfigHolderProvider provideDefaultRemoteConfigHolderProvider(LocaleRegionsDefaultRemoteConfigGeneratorModule localeRegionsDefaultRemoteConfigGeneratorModule, DeviceInfo deviceInfo) {
        return (DefaultRemoteConfigHolderProvider) i.e(localeRegionsDefaultRemoteConfigGeneratorModule.provideDefaultRemoteConfigHolderProvider(deviceInfo));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DefaultRemoteConfigHolderProvider m122get() {
        return provideDefaultRemoteConfigHolderProvider(this.module, (DeviceInfo) this.deviceInfoProvider.get());
    }
}
