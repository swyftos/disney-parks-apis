package com.go.disney.disneycruise.onboard.settings;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class MoreAlertSettings_Factory implements Factory<MoreAlertSettings> {
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;
    private final Provider<RemoteConfig> remoteConfigProvider;

    private MoreAlertSettings_Factory(Provider<RemoteConfig> remoteConfigProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider) {
        this.remoteConfigProvider = remoteConfigProvider;
        this.parkAppConfigurationProvider = parkAppConfigurationProvider;
    }

    @Override // javax.inject.Provider
    public MoreAlertSettings get() {
        return newInstance(this.remoteConfigProvider.get(), this.parkAppConfigurationProvider.get());
    }

    public static MoreAlertSettings_Factory create(Provider<RemoteConfig> remoteConfigProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider) {
        return new MoreAlertSettings_Factory(remoteConfigProvider, parkAppConfigurationProvider);
    }

    public static MoreAlertSettings newInstance(RemoteConfig remoteConfig, ParkAppConfiguration parkAppConfiguration) {
        return new MoreAlertSettings(remoteConfig, parkAppConfiguration);
    }
}
