package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.config.ConfigBaseProxy;
import com.go.disney.disneycruise.onboard.data.favorites.remote.FavoritesApiClient;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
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

    @Override // javax.inject.Provider
    public FavoritesApiClient get() {
        return provideFavoritesApiClient(this.module, this.retrofitHelperProvider.get(), this.remoteConfigProvider.get(), this.configBaseProxyProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideFavoritesApiClientFactory create(DclOnBoardCommonsModule module, Provider<RetrofitHelper> retrofitHelperProvider, Provider<RemoteConfig> remoteConfigProvider, Provider<ConfigBaseProxy> configBaseProxyProvider) {
        return new DclOnBoardCommonsModule_ProvideFavoritesApiClientFactory(module, retrofitHelperProvider, remoteConfigProvider, configBaseProxyProvider);
    }

    public static FavoritesApiClient provideFavoritesApiClient(DclOnBoardCommonsModule instance, RetrofitHelper retrofitHelper, RemoteConfig remoteConfig, ConfigBaseProxy configBaseProxy) {
        return (FavoritesApiClient) Preconditions.checkNotNullFromProvides(instance.provideFavoritesApiClient(retrofitHelper, remoteConfig, configBaseProxy));
    }
}
