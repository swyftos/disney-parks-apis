package com.go.disney.disneycruise.onboard.settings;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class VirtualGuestServicesChatSettings_Factory implements Factory<VirtualGuestServicesChatSettings> {
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;
    private final Provider<RemoteConfig> remoteConfigProvider;

    private VirtualGuestServicesChatSettings_Factory(Provider<RemoteConfig> remoteConfigProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider) {
        this.remoteConfigProvider = remoteConfigProvider;
        this.parkAppConfigurationProvider = parkAppConfigurationProvider;
    }

    @Override // javax.inject.Provider
    public VirtualGuestServicesChatSettings get() {
        return newInstance(this.remoteConfigProvider.get(), this.parkAppConfigurationProvider.get());
    }

    public static VirtualGuestServicesChatSettings_Factory create(Provider<RemoteConfig> remoteConfigProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider) {
        return new VirtualGuestServicesChatSettings_Factory(remoteConfigProvider, parkAppConfigurationProvider);
    }

    public static VirtualGuestServicesChatSettings newInstance(RemoteConfig remoteConfig, ParkAppConfiguration parkAppConfiguration) {
        return new VirtualGuestServicesChatSettings(remoteConfig, parkAppConfiguration);
    }
}
