package com.go.disney.disneycruise.onboard.settings;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class VirtualGuestServicesChatSettings_Factory implements Factory<VirtualGuestServicesChatSettings> {
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;
    private final Provider<RemoteConfig> remoteConfigProvider;

    private VirtualGuestServicesChatSettings_Factory(Provider<RemoteConfig> remoteConfigProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider) {
        this.remoteConfigProvider = remoteConfigProvider;
        this.parkAppConfigurationProvider = parkAppConfigurationProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VirtualGuestServicesChatSettings m1633get() {
        return newInstance((RemoteConfig) this.remoteConfigProvider.get(), (ParkAppConfiguration) this.parkAppConfigurationProvider.get());
    }

    public static VirtualGuestServicesChatSettings_Factory create(Provider<RemoteConfig> remoteConfigProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider) {
        return new VirtualGuestServicesChatSettings_Factory(remoteConfigProvider, parkAppConfigurationProvider);
    }

    public static VirtualGuestServicesChatSettings newInstance(RemoteConfig remoteConfig, ParkAppConfiguration parkAppConfiguration) {
        return new VirtualGuestServicesChatSettings(remoteConfig, parkAppConfiguration);
    }
}
