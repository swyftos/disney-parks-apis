package com.go.disney.disneycruise.chat.feature.guestmessaging.di;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.feature.guestmessaging.data.remote.PreferenceCenterApiClient;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.config.ConfigBaseProxy;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PreferenceCenterApiClient m726get() {
        return providePreferenceCenterApiClient(this.module, (RemoteConfig) this.remoteConfigProvider.get(), (ConfigBaseProxy) this.configBaseProxyProvider.get(), (GuestData) this.guestDataProvider.get(), (RetrofitHelper) this.retrofitHelperProvider.get());
    }

    public static DclOnBoardGuestMessagingModule_ProvidePreferenceCenterApiClientFactory create(DclOnBoardGuestMessagingModule module, Provider<RemoteConfig> remoteConfigProvider, Provider<ConfigBaseProxy> configBaseProxyProvider, Provider<GuestData> guestDataProvider, Provider<RetrofitHelper> retrofitHelperProvider) {
        return new DclOnBoardGuestMessagingModule_ProvidePreferenceCenterApiClientFactory(module, remoteConfigProvider, configBaseProxyProvider, guestDataProvider, retrofitHelperProvider);
    }

    public static PreferenceCenterApiClient providePreferenceCenterApiClient(DclOnBoardGuestMessagingModule instance, RemoteConfig remoteConfig, ConfigBaseProxy configBaseProxy, GuestData guestData, RetrofitHelper retrofitHelper) {
        return (PreferenceCenterApiClient) Preconditions.checkNotNullFromProvides(instance.providePreferenceCenterApiClient(remoteConfig, configBaseProxy, guestData, retrofitHelper));
    }
}
