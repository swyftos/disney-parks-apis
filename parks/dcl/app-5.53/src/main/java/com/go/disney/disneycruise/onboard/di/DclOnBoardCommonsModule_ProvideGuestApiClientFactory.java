package com.go.disney.disneycruise.onboard.di;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.config.ConfigBaseProxyImpl;
import com.go.disney.disneycruise.onboard.remote.GuestApiClient;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardCommonsModule_ProvideGuestApiClientFactory implements Factory<GuestApiClient> {
    private final Provider<ConfigBaseProxyImpl> configProxyProvider;
    private final Provider<GuestData> guestDataProvider;
    private final DclOnBoardCommonsModule module;
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;
    private final Provider<RemoteConfig> remoteConfigProvider;
    private final Provider<RetrofitHelper> retrofitHelperProvider;

    private DclOnBoardCommonsModule_ProvideGuestApiClientFactory(DclOnBoardCommonsModule module, Provider<RemoteConfig> remoteConfigProvider, Provider<GuestData> guestDataProvider, Provider<RetrofitHelper> retrofitHelperProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider, Provider<ConfigBaseProxyImpl> configProxyProvider) {
        this.module = module;
        this.remoteConfigProvider = remoteConfigProvider;
        this.guestDataProvider = guestDataProvider;
        this.retrofitHelperProvider = retrofitHelperProvider;
        this.parkAppConfigurationProvider = parkAppConfigurationProvider;
        this.configProxyProvider = configProxyProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GuestApiClient m1390get() {
        return provideGuestApiClient(this.module, (RemoteConfig) this.remoteConfigProvider.get(), (GuestData) this.guestDataProvider.get(), (RetrofitHelper) this.retrofitHelperProvider.get(), (ParkAppConfiguration) this.parkAppConfigurationProvider.get(), (ConfigBaseProxyImpl) this.configProxyProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideGuestApiClientFactory create(DclOnBoardCommonsModule module, Provider<RemoteConfig> remoteConfigProvider, Provider<GuestData> guestDataProvider, Provider<RetrofitHelper> retrofitHelperProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider, Provider<ConfigBaseProxyImpl> configProxyProvider) {
        return new DclOnBoardCommonsModule_ProvideGuestApiClientFactory(module, remoteConfigProvider, guestDataProvider, retrofitHelperProvider, parkAppConfigurationProvider, configProxyProvider);
    }

    public static GuestApiClient provideGuestApiClient(DclOnBoardCommonsModule instance, RemoteConfig remoteConfig, GuestData guestData, RetrofitHelper retrofitHelper, ParkAppConfiguration parkAppConfiguration, ConfigBaseProxyImpl configProxy) {
        return (GuestApiClient) Preconditions.checkNotNullFromProvides(instance.provideGuestApiClient(remoteConfig, guestData, retrofitHelper, parkAppConfiguration, configProxy));
    }
}
