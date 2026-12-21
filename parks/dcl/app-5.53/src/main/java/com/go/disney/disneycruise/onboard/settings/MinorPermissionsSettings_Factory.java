package com.go.disney.disneycruise.onboard.settings;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.settings.GtmConfig;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class MinorPermissionsSettings_Factory implements Factory<MinorPermissionsSettings> {
    private final Provider<GtmConfig> gtmConfigProvider;
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;
    private final Provider<RemoteConfig> remoteConfigProvider;

    private MinorPermissionsSettings_Factory(Provider<RemoteConfig> remoteConfigProvider, Provider<GtmConfig> gtmConfigProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider) {
        this.remoteConfigProvider = remoteConfigProvider;
        this.gtmConfigProvider = gtmConfigProvider;
        this.parkAppConfigurationProvider = parkAppConfigurationProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MinorPermissionsSettings m1630get() {
        return newInstance((RemoteConfig) this.remoteConfigProvider.get(), (GtmConfig) this.gtmConfigProvider.get(), (ParkAppConfiguration) this.parkAppConfigurationProvider.get());
    }

    public static MinorPermissionsSettings_Factory create(Provider<RemoteConfig> remoteConfigProvider, Provider<GtmConfig> gtmConfigProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider) {
        return new MinorPermissionsSettings_Factory(remoteConfigProvider, gtmConfigProvider, parkAppConfigurationProvider);
    }

    public static MinorPermissionsSettings newInstance(RemoteConfig remoteConfig, GtmConfig gtmConfig, ParkAppConfiguration parkAppConfiguration) {
        return new MinorPermissionsSettings(remoteConfig, gtmConfig, parkAppConfiguration);
    }
}
