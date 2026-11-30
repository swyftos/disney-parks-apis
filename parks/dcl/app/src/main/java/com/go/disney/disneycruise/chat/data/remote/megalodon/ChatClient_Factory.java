package com.go.disney.disneycruise.chat.data.remote.megalodon;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.config.ConfigBaseProxy;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ChatClient_Factory implements Factory<ChatClient> {
    private final Provider<ConfigBaseProxy> configBaseProxyProvider;
    private final Provider<GuestData> guestDataProvider;
    private final Provider<RemoteConfig> remoteConfigProvider;
    private final Provider<RetrofitHelper> retrofitHelperProvider;

    private ChatClient_Factory(Provider<RemoteConfig> remoteConfigProvider, Provider<ConfigBaseProxy> configBaseProxyProvider, Provider<RetrofitHelper> retrofitHelperProvider, Provider<GuestData> guestDataProvider) {
        this.remoteConfigProvider = remoteConfigProvider;
        this.configBaseProxyProvider = configBaseProxyProvider;
        this.retrofitHelperProvider = retrofitHelperProvider;
        this.guestDataProvider = guestDataProvider;
    }

    @Override // javax.inject.Provider
    public ChatClient get() {
        return newInstance(this.remoteConfigProvider.get(), this.configBaseProxyProvider.get(), this.retrofitHelperProvider.get(), this.guestDataProvider.get());
    }

    public static ChatClient_Factory create(Provider<RemoteConfig> remoteConfigProvider, Provider<ConfigBaseProxy> configBaseProxyProvider, Provider<RetrofitHelper> retrofitHelperProvider, Provider<GuestData> guestDataProvider) {
        return new ChatClient_Factory(remoteConfigProvider, configBaseProxyProvider, retrofitHelperProvider, guestDataProvider);
    }

    public static ChatClient newInstance(RemoteConfig remoteConfig, ConfigBaseProxy configBaseProxy, RetrofitHelper retrofitHelper, GuestData guestData) {
        return new ChatClient(remoteConfig, configBaseProxy, retrofitHelper, guestData);
    }
}
