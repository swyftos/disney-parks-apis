package com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.data.remote;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.config.ConfigBaseProxy;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class PlayRemoteConfigApiClient_Factory implements Factory<PlayRemoteConfigApiClient> {
    private final Provider<ConfigBaseProxy> configBaseProxyProvider;
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;
    private final Provider<RemoteConfig> remoteConfigProvider;
    private final Provider<RetrofitHelper> retrofitHelperProvider;

    private PlayRemoteConfigApiClient_Factory(Provider<RetrofitHelper> retrofitHelperProvider, Provider<RemoteConfig> remoteConfigProvider, Provider<ConfigBaseProxy> configBaseProxyProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider) {
        this.retrofitHelperProvider = retrofitHelperProvider;
        this.remoteConfigProvider = remoteConfigProvider;
        this.configBaseProxyProvider = configBaseProxyProvider;
        this.parkAppConfigurationProvider = parkAppConfigurationProvider;
    }

    @Override // javax.inject.Provider
    public PlayRemoteConfigApiClient get() {
        return newInstance(this.retrofitHelperProvider.get(), this.remoteConfigProvider.get(), this.configBaseProxyProvider.get(), this.parkAppConfigurationProvider.get());
    }

    public static PlayRemoteConfigApiClient_Factory create(Provider<RetrofitHelper> retrofitHelperProvider, Provider<RemoteConfig> remoteConfigProvider, Provider<ConfigBaseProxy> configBaseProxyProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider) {
        return new PlayRemoteConfigApiClient_Factory(retrofitHelperProvider, remoteConfigProvider, configBaseProxyProvider, parkAppConfigurationProvider);
    }

    public static PlayRemoteConfigApiClient newInstance(RetrofitHelper retrofitHelper, RemoteConfig remoteConfig, ConfigBaseProxy configBaseProxy, ParkAppConfiguration parkAppConfiguration) {
        return new PlayRemoteConfigApiClient(retrofitHelper, remoteConfig, configBaseProxy, parkAppConfiguration);
    }
}
