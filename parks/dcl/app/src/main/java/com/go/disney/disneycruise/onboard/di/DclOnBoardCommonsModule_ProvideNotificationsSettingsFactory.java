package com.go.disney.disneycruise.onboard.di;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.settings.NotificationsSettings;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardCommonsModule_ProvideNotificationsSettingsFactory implements Factory<NotificationsSettings> {
    private final DclOnBoardCommonsModule module;
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;
    private final Provider<RemoteConfig> remoteConfigProvider;

    private DclOnBoardCommonsModule_ProvideNotificationsSettingsFactory(DclOnBoardCommonsModule module, Provider<RemoteConfig> remoteConfigProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider) {
        this.module = module;
        this.remoteConfigProvider = remoteConfigProvider;
        this.parkAppConfigurationProvider = parkAppConfigurationProvider;
    }

    @Override // javax.inject.Provider
    public NotificationsSettings get() {
        return provideNotificationsSettings(this.module, this.remoteConfigProvider.get(), this.parkAppConfigurationProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideNotificationsSettingsFactory create(DclOnBoardCommonsModule module, Provider<RemoteConfig> remoteConfigProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider) {
        return new DclOnBoardCommonsModule_ProvideNotificationsSettingsFactory(module, remoteConfigProvider, parkAppConfigurationProvider);
    }

    public static NotificationsSettings provideNotificationsSettings(DclOnBoardCommonsModule instance, RemoteConfig remoteConfig, ParkAppConfiguration parkAppConfiguration) {
        return (NotificationsSettings) Preconditions.checkNotNullFromProvides(instance.provideNotificationsSettings(remoteConfig, parkAppConfiguration));
    }
}
