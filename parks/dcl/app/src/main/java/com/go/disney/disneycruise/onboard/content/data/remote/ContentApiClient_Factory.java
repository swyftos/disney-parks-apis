package com.go.disney.disneycruise.onboard.content.data.remote;

import com.go.disney.disneycruise.network.NetworkPreferences;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.config.ConfigBaseProxy;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.settings.GtmConfig;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ContentApiClient_Factory implements Factory<ContentApiClient> {
    private final Provider<ConfigBaseProxy> configBaseProxyProvider;
    private final Provider<GtmConfig> gtmConfigProvider;
    private final Provider<NetworkPreferences> networkPreferencesProvider;
    private final Provider<RemoteConfig> remoteConfigProvider;
    private final Provider<RetrofitHelper> retrofitHelperProvider;

    private ContentApiClient_Factory(Provider<GtmConfig> gtmConfigProvider, Provider<RemoteConfig> remoteConfigProvider, Provider<ConfigBaseProxy> configBaseProxyProvider, Provider<RetrofitHelper> retrofitHelperProvider, Provider<NetworkPreferences> networkPreferencesProvider) {
        this.gtmConfigProvider = gtmConfigProvider;
        this.remoteConfigProvider = remoteConfigProvider;
        this.configBaseProxyProvider = configBaseProxyProvider;
        this.retrofitHelperProvider = retrofitHelperProvider;
        this.networkPreferencesProvider = networkPreferencesProvider;
    }

    @Override // javax.inject.Provider
    public ContentApiClient get() {
        return newInstance(this.gtmConfigProvider.get(), this.remoteConfigProvider.get(), this.configBaseProxyProvider.get(), this.retrofitHelperProvider.get(), this.networkPreferencesProvider.get());
    }

    public static ContentApiClient_Factory create(Provider<GtmConfig> gtmConfigProvider, Provider<RemoteConfig> remoteConfigProvider, Provider<ConfigBaseProxy> configBaseProxyProvider, Provider<RetrofitHelper> retrofitHelperProvider, Provider<NetworkPreferences> networkPreferencesProvider) {
        return new ContentApiClient_Factory(gtmConfigProvider, remoteConfigProvider, configBaseProxyProvider, retrofitHelperProvider, networkPreferencesProvider);
    }

    public static ContentApiClient newInstance(GtmConfig gtmConfig, RemoteConfig remoteConfig, ConfigBaseProxy configBaseProxy, RetrofitHelper retrofitHelper, NetworkPreferences networkPreferences) {
        return new ContentApiClient(gtmConfig, remoteConfig, configBaseProxy, retrofitHelper, networkPreferences);
    }
}
