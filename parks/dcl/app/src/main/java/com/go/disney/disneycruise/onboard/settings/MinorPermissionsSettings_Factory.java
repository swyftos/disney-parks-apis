package com.go.disney.disneycruise.onboard.settings;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.settings.GtmConfig;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class MinorPermissionsSettings_Factory implements Factory<MinorPermissionsSettings> {
    private final Provider<GtmConfig> gtmConfigProvider;
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;
    private final Provider<RemoteConfig> remoteConfigProvider;

    private MinorPermissionsSettings_Factory(Provider<RemoteConfig> remoteConfigProvider, Provider<GtmConfig> gtmConfigProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider) {
        this.remoteConfigProvider = remoteConfigProvider;
        this.gtmConfigProvider = gtmConfigProvider;
        this.parkAppConfigurationProvider = parkAppConfigurationProvider;
    }

    @Override // javax.inject.Provider
    public MinorPermissionsSettings get() {
        return newInstance(this.remoteConfigProvider.get(), this.gtmConfigProvider.get(), this.parkAppConfigurationProvider.get());
    }

    public static MinorPermissionsSettings_Factory create(Provider<RemoteConfig> remoteConfigProvider, Provider<GtmConfig> gtmConfigProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider) {
        return new MinorPermissionsSettings_Factory(remoteConfigProvider, gtmConfigProvider, parkAppConfigurationProvider);
    }

    public static MinorPermissionsSettings newInstance(RemoteConfig remoteConfig, GtmConfig gtmConfig, ParkAppConfiguration parkAppConfiguration) {
        return new MinorPermissionsSettings(remoteConfig, gtmConfig, parkAppConfiguration);
    }
}
