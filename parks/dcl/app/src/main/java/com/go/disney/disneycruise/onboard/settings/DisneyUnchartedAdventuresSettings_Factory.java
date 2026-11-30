package com.go.disney.disneycruise.onboard.settings;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DisneyUnchartedAdventuresSettings_Factory implements Factory<DisneyUnchartedAdventuresSettings> {
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;
    private final Provider<RemoteConfig> remoteConfigProvider;

    private DisneyUnchartedAdventuresSettings_Factory(Provider<RemoteConfig> remoteConfigProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider) {
        this.remoteConfigProvider = remoteConfigProvider;
        this.parkAppConfigurationProvider = parkAppConfigurationProvider;
    }

    @Override // javax.inject.Provider
    public DisneyUnchartedAdventuresSettings get() {
        return newInstance(this.remoteConfigProvider.get(), this.parkAppConfigurationProvider.get());
    }

    public static DisneyUnchartedAdventuresSettings_Factory create(Provider<RemoteConfig> remoteConfigProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider) {
        return new DisneyUnchartedAdventuresSettings_Factory(remoteConfigProvider, parkAppConfigurationProvider);
    }

    public static DisneyUnchartedAdventuresSettings newInstance(RemoteConfig remoteConfig, ParkAppConfiguration parkAppConfiguration) {
        return new DisneyUnchartedAdventuresSettings(remoteConfig, parkAppConfiguration);
    }
}
