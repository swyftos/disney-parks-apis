package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.config.ConfigBaseProxy;
import com.go.disney.disneycruise.onboard.data.favorites.remote.FavoritesApiClient;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardCommonsModule_ProvideFavoritesApiClientFactory implements Factory<FavoritesApiClient> {
    private final Provider<ConfigBaseProxy> configBaseProxyProvider;
    private final DclOnBoardCommonsModule module;
    private final Provider<RemoteConfig> remoteConfigProvider;
    private final Provider<RetrofitHelper> retrofitHelperProvider;

    private DclOnBoardCommonsModule_ProvideFavoritesApiClientFactory(DclOnBoardCommonsModule module, Provider<RetrofitHelper> retrofitHelperProvider, Provider<RemoteConfig> remoteConfigProvider, Provider<ConfigBaseProxy> configBaseProxyProvider) {
        this.module = module;
        this.retrofitHelperProvider = retrofitHelperProvider;
        this.remoteConfigProvider = remoteConfigProvider;
        this.configBaseProxyProvider = configBaseProxyProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FavoritesApiClient m1381get() {
        return provideFavoritesApiClient(this.module, (RetrofitHelper) this.retrofitHelperProvider.get(), (RemoteConfig) this.remoteConfigProvider.get(), (ConfigBaseProxy) this.configBaseProxyProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideFavoritesApiClientFactory create(DclOnBoardCommonsModule module, Provider<RetrofitHelper> retrofitHelperProvider, Provider<RemoteConfig> remoteConfigProvider, Provider<ConfigBaseProxy> configBaseProxyProvider) {
        return new DclOnBoardCommonsModule_ProvideFavoritesApiClientFactory(module, retrofitHelperProvider, remoteConfigProvider, configBaseProxyProvider);
    }

    public static FavoritesApiClient provideFavoritesApiClient(DclOnBoardCommonsModule instance, RetrofitHelper retrofitHelper, RemoteConfig remoteConfig, ConfigBaseProxy configBaseProxy) {
        return (FavoritesApiClient) Preconditions.checkNotNullFromProvides(instance.provideFavoritesApiClient(retrofitHelper, remoteConfig, configBaseProxy));
    }
}
