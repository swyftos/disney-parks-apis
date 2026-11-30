package com.go.disney.disneycruise.onboard.di;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.settings.VirtualGuestServicesChatSettings;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardCommonsModule_ProvideVirtualGuestServicesChatSettingsFactory implements Factory<VirtualGuestServicesChatSettings> {
    private final DclOnBoardCommonsModule module;
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;
    private final Provider<RemoteConfig> remoteConfigProvider;

    private DclOnBoardCommonsModule_ProvideVirtualGuestServicesChatSettingsFactory(DclOnBoardCommonsModule module, Provider<RemoteConfig> remoteConfigProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider) {
        this.module = module;
        this.remoteConfigProvider = remoteConfigProvider;
        this.parkAppConfigurationProvider = parkAppConfigurationProvider;
    }

    @Override // javax.inject.Provider
    public VirtualGuestServicesChatSettings get() {
        return provideVirtualGuestServicesChatSettings(this.module, this.remoteConfigProvider.get(), this.parkAppConfigurationProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideVirtualGuestServicesChatSettingsFactory create(DclOnBoardCommonsModule module, Provider<RemoteConfig> remoteConfigProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider) {
        return new DclOnBoardCommonsModule_ProvideVirtualGuestServicesChatSettingsFactory(module, remoteConfigProvider, parkAppConfigurationProvider);
    }

    public static VirtualGuestServicesChatSettings provideVirtualGuestServicesChatSettings(DclOnBoardCommonsModule instance, RemoteConfig remoteConfig, ParkAppConfiguration parkAppConfiguration) {
        return (VirtualGuestServicesChatSettings) Preconditions.checkNotNullFromProvides(instance.provideVirtualGuestServicesChatSettings(remoteConfig, parkAppConfiguration));
    }
}
