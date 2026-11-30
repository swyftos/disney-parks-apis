package com.go.disney.disneycruise.chat.feature.guestmessaging.di;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.feature.guestmessaging.data.remote.PreferenceCenterApiClient;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.config.ConfigBaseProxy;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardGuestMessagingModule_ProvidePreferenceCenterApiClientFactory implements Factory<PreferenceCenterApiClient> {
    private final Provider<ConfigBaseProxy> configBaseProxyProvider;
    private final Provider<GuestData> guestDataProvider;
    private final DclOnBoardGuestMessagingModule module;
    private final Provider<RemoteConfig> remoteConfigProvider;
    private final Provider<RetrofitHelper> retrofitHelperProvider;

    private DclOnBoardGuestMessagingModule_ProvidePreferenceCenterApiClientFactory(DclOnBoardGuestMessagingModule module, Provider<RemoteConfig> remoteConfigProvider, Provider<ConfigBaseProxy> configBaseProxyProvider, Provider<GuestData> guestDataProvider, Provider<RetrofitHelper> retrofitHelperProvider) {
        this.module = module;
        this.remoteConfigProvider = remoteConfigProvider;
        this.configBaseProxyProvider = configBaseProxyProvider;
        this.guestDataProvider = guestDataProvider;
        this.retrofitHelperProvider = retrofitHelperProvider;
    }

    @Override // javax.inject.Provider
    public PreferenceCenterApiClient get() {
        return providePreferenceCenterApiClient(this.module, this.remoteConfigProvider.get(), this.configBaseProxyProvider.get(), this.guestDataProvider.get(), this.retrofitHelperProvider.get());
    }

    public static DclOnBoardGuestMessagingModule_ProvidePreferenceCenterApiClientFactory create(DclOnBoardGuestMessagingModule module, Provider<RemoteConfig> remoteConfigProvider, Provider<ConfigBaseProxy> configBaseProxyProvider, Provider<GuestData> guestDataProvider, Provider<RetrofitHelper> retrofitHelperProvider) {
        return new DclOnBoardGuestMessagingModule_ProvidePreferenceCenterApiClientFactory(module, remoteConfigProvider, configBaseProxyProvider, guestDataProvider, retrofitHelperProvider);
    }

    public static PreferenceCenterApiClient providePreferenceCenterApiClient(DclOnBoardGuestMessagingModule instance, RemoteConfig remoteConfig, ConfigBaseProxy configBaseProxy, GuestData guestData, RetrofitHelper retrofitHelper) {
        return (PreferenceCenterApiClient) Preconditions.checkNotNullFromProvides(instance.providePreferenceCenterApiClient(remoteConfig, configBaseProxy, guestData, retrofitHelper));
    }
}
