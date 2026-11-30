package com.go.disney.disneycruise.onboard.di;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.settings.MusterDrillSettings;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardCommonsModule_ProvideMusterDrillSettingsFactory implements Factory<MusterDrillSettings> {
    private final DclOnBoardCommonsModule module;
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;
    private final Provider<RemoteConfig> remoteConfigProvider;

    private DclOnBoardCommonsModule_ProvideMusterDrillSettingsFactory(DclOnBoardCommonsModule module, Provider<RemoteConfig> remoteConfigProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider) {
        this.module = module;
        this.remoteConfigProvider = remoteConfigProvider;
        this.parkAppConfigurationProvider = parkAppConfigurationProvider;
    }

    @Override // javax.inject.Provider
    public MusterDrillSettings get() {
        return provideMusterDrillSettings(this.module, this.remoteConfigProvider.get(), this.parkAppConfigurationProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideMusterDrillSettingsFactory create(DclOnBoardCommonsModule module, Provider<RemoteConfig> remoteConfigProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider) {
        return new DclOnBoardCommonsModule_ProvideMusterDrillSettingsFactory(module, remoteConfigProvider, parkAppConfigurationProvider);
    }

    public static MusterDrillSettings provideMusterDrillSettings(DclOnBoardCommonsModule instance, RemoteConfig remoteConfig, ParkAppConfiguration parkAppConfiguration) {
        return (MusterDrillSettings) Preconditions.checkNotNullFromProvides(instance.provideMusterDrillSettings(remoteConfig, parkAppConfiguration));
    }
}
