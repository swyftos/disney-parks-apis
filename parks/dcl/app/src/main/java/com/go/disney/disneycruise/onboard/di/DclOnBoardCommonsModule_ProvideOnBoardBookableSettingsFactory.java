package com.go.disney.disneycruise.onboard.di;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.settings.OnBoardBookableSettings;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardCommonsModule_ProvideOnBoardBookableSettingsFactory implements Factory<OnBoardBookableSettings> {
    private final DclOnBoardCommonsModule module;
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;
    private final Provider<RemoteConfig> remoteConfigProvider;

    private DclOnBoardCommonsModule_ProvideOnBoardBookableSettingsFactory(DclOnBoardCommonsModule module, Provider<RemoteConfig> remoteConfigProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider) {
        this.module = module;
        this.remoteConfigProvider = remoteConfigProvider;
        this.parkAppConfigurationProvider = parkAppConfigurationProvider;
    }

    @Override // javax.inject.Provider
    public OnBoardBookableSettings get() {
        return provideOnBoardBookableSettings(this.module, this.remoteConfigProvider.get(), this.parkAppConfigurationProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideOnBoardBookableSettingsFactory create(DclOnBoardCommonsModule module, Provider<RemoteConfig> remoteConfigProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider) {
        return new DclOnBoardCommonsModule_ProvideOnBoardBookableSettingsFactory(module, remoteConfigProvider, parkAppConfigurationProvider);
    }

    public static OnBoardBookableSettings provideOnBoardBookableSettings(DclOnBoardCommonsModule instance, RemoteConfig remoteConfig, ParkAppConfiguration parkAppConfiguration) {
        return (OnBoardBookableSettings) Preconditions.checkNotNullFromProvides(instance.provideOnBoardBookableSettings(remoteConfig, parkAppConfiguration));
    }
}
