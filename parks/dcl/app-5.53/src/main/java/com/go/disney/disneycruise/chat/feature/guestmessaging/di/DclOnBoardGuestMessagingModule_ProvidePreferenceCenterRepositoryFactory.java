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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PreferenceCenterRepository m729get() {
        return providePreferenceCenterRepository(this.module, (PreferenceCenterLocalDataSource) this.preferenceCenterLocalDataSourceProvider.get(), (NetworkConnectionHelper) this.networkConnectionHelperProvider.get(), (PreferenceCenterRemoteDataSource) this.preferenceCenterRemoteDataSourceProvider.get(), (RemoteConfig) this.remoteConfigProvider.get(), (ParkAppConfiguration) this.parkAppConfigurationProvider.get(), (GuestData) this.guestDataProvider.get());
    }

    public static DclOnBoardGuestMessagingModule_ProvidePreferenceCenterRepositoryFactory create(DclOnBoardGuestMessagingModule module, Provider<PreferenceCenterLocalDataSource> preferenceCenterLocalDataSourceProvider, Provider<NetworkConnectionHelper> networkConnectionHelperProvider, Provider<PreferenceCenterRemoteDataSource> preferenceCenterRemoteDataSourceProvider, Provider<RemoteConfig> remoteConfigProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider, Provider<GuestData> guestDataProvider) {
        return new DclOnBoardGuestMessagingModule_ProvidePreferenceCenterRepositoryFactory(module, preferenceCenterLocalDataSourceProvider, networkConnectionHelperProvider, preferenceCenterRemoteDataSourceProvider, remoteConfigProvider, parkAppConfigurationProvider, guestDataProvider);
    }

    public static PreferenceCenterRepository providePreferenceCenterRepository(DclOnBoardGuestMessagingModule instance, PreferenceCenterLocalDataSource preferenceCenterLocalDataSource, NetworkConnectionHelper networkConnectionHelper, PreferenceCenterRemoteDataSource preferenceCenterRemoteDataSource, RemoteConfig remoteConfig, ParkAppConfiguration parkAppConfiguration, GuestData guestData) {
        return (PreferenceCenterRepository) Preconditions.checkNotNullFromProvides(instance.providePreferenceCenterRepository(preferenceCenterLocalDataSource, networkConnectionHelper, preferenceCenterRemoteDataSource, remoteConfig, parkAppConfiguration, guestData));
    }
}
