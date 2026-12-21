package com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.data.remote;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.config.ConfigBaseProxy;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PlayRemoteConfigApiClient m1454get() {
        return newInstance((RetrofitHelper) this.retrofitHelperProvider.get(), (RemoteConfig) this.remoteConfigProvider.get(), (ConfigBaseProxy) this.configBaseProxyProvider.get(), (ParkAppConfiguration) this.parkAppConfigurationProvider.get());
    }

    public static PlayRemoteConfigApiClient_Factory create(Provider<RetrofitHelper> retrofitHelperProvider, Provider<RemoteConfig> remoteConfigProvider, Provider<ConfigBaseProxy> configBaseProxyProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider) {
        return new PlayRemoteConfigApiClient_Factory(retrofitHelperProvider, remoteConfigProvider, configBaseProxyProvider, parkAppConfigurationProvider);
    }

    public static PlayRemoteConfigApiClient newInstance(RetrofitHelper retrofitHelper, RemoteConfig remoteConfig, ConfigBaseProxy configBaseProxy, ParkAppConfiguration parkAppConfiguration) {
        return new PlayRemoteConfigApiClient(retrofitHelper, remoteConfig, configBaseProxy, parkAppConfiguration);
    }
}
