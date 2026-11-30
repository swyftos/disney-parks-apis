package com.go.disney.disneycruise.chat.feature.guestmessaging.di;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.feature.guestmessaging.data.PreferenceCenterRepository;
import com.go.disney.disneycruise.chat.feature.guestmessaging.data.local.PreferenceCenterLocalDataSource;
import com.go.disney.disneycruise.chat.feature.guestmessaging.data.remote.PreferenceCenterRemoteDataSource;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardGuestMessagingModule_ProvidePreferenceCenterRepositoryFactory implements Factory<PreferenceCenterRepository> {
    private final Provider<GuestData> guestDataProvider;
    private final DclOnBoardGuestMessagingModule module;
    private final Provider<NetworkConnectionHelper> networkConnectionHelperProvider;
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;
    private final Provider<PreferenceCenterLocalDataSource> preferenceCenterLocalDataSourceProvider;
    private final Provider<PreferenceCenterRemoteDataSource> preferenceCenterRemoteDataSourceProvider;
    private final Provider<RemoteConfig> remoteConfigProvider;

    private DclOnBoardGuestMessagingModule_ProvidePreferenceCenterRepositoryFactory(DclOnBoardGuestMessagingModule module, Provider<PreferenceCenterLocalDataSource> preferenceCenterLocalDataSourceProvider, Provider<NetworkConnectionHelper> networkConnectionHelperProvider, Provider<PreferenceCenterRemoteDataSource> preferenceCenterRemoteDataSourceProvider, Provider<RemoteConfig> remoteConfigProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider, Provider<GuestData> guestDataProvider) {
        this.module = module;
        this.preferenceCenterLocalDataSourceProvider = preferenceCenterLocalDataSourceProvider;
        this.networkConnectionHelperProvider = networkConnectionHelperProvider;
        this.preferenceCenterRemoteDataSourceProvider = preferenceCenterRemoteDataSourceProvider;
        this.remoteConfigProvider = remoteConfigProvider;
        this.parkAppConfigurationProvider = parkAppConfigurationProvider;
        this.guestDataProvider = guestDataProvider;
    }

    @Override // javax.inject.Provider
    public PreferenceCenterRepository get() {
        return providePreferenceCenterRepository(this.module, this.preferenceCenterLocalDataSourceProvider.get(), this.networkConnectionHelperProvider.get(), this.preferenceCenterRemoteDataSourceProvider.get(), this.remoteConfigProvider.get(), this.parkAppConfigurationProvider.get(), this.guestDataProvider.get());
    }

    public static DclOnBoardGuestMessagingModule_ProvidePreferenceCenterRepositoryFactory create(DclOnBoardGuestMessagingModule module, Provider<PreferenceCenterLocalDataSource> preferenceCenterLocalDataSourceProvider, Provider<NetworkConnectionHelper> networkConnectionHelperProvider, Provider<PreferenceCenterRemoteDataSource> preferenceCenterRemoteDataSourceProvider, Provider<RemoteConfig> remoteConfigProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider, Provider<GuestData> guestDataProvider) {
        return new DclOnBoardGuestMessagingModule_ProvidePreferenceCenterRepositoryFactory(module, preferenceCenterLocalDataSourceProvider, networkConnectionHelperProvider, preferenceCenterRemoteDataSourceProvider, remoteConfigProvider, parkAppConfigurationProvider, guestDataProvider);
    }

    public static PreferenceCenterRepository providePreferenceCenterRepository(DclOnBoardGuestMessagingModule instance, PreferenceCenterLocalDataSource preferenceCenterLocalDataSource, NetworkConnectionHelper networkConnectionHelper, PreferenceCenterRemoteDataSource preferenceCenterRemoteDataSource, RemoteConfig remoteConfig, ParkAppConfiguration parkAppConfiguration, GuestData guestData) {
        return (PreferenceCenterRepository) Preconditions.checkNotNullFromProvides(instance.providePreferenceCenterRepository(preferenceCenterLocalDataSource, networkConnectionHelper, preferenceCenterRemoteDataSource, remoteConfig, parkAppConfiguration, guestData));
    }
}
