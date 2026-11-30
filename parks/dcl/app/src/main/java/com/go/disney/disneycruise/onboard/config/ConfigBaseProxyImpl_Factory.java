package com.go.disney.disneycruise.onboard.config;

import android.content.Context;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.go.disney.disneycruise.settings.RemoteGtmKeysRepeatingStore;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ConfigBaseProxyImpl_Factory implements Factory<ConfigBaseProxyImpl> {
    private final Provider<Context> contextProvider;
    private final Provider<GtmConfig> gtmConfigProvider;
    private final Provider<RemoteConfig> remoteConfigProvider;
    private final Provider<RemoteGtmKeysRepeatingStore> remoteGtmKeysRepeatingStoreProvider;

    private ConfigBaseProxyImpl_Factory(Provider<GtmConfig> gtmConfigProvider, Provider<RemoteConfig> remoteConfigProvider, Provider<Context> contextProvider, Provider<RemoteGtmKeysRepeatingStore> remoteGtmKeysRepeatingStoreProvider) {
        this.gtmConfigProvider = gtmConfigProvider;
        this.remoteConfigProvider = remoteConfigProvider;
        this.contextProvider = contextProvider;
        this.remoteGtmKeysRepeatingStoreProvider = remoteGtmKeysRepeatingStoreProvider;
    }

    @Override // javax.inject.Provider
    public ConfigBaseProxyImpl get() {
        return newInstance(this.gtmConfigProvider.get(), this.remoteConfigProvider.get(), this.contextProvider.get(), this.remoteGtmKeysRepeatingStoreProvider.get());
    }

    public static ConfigBaseProxyImpl_Factory create(Provider<GtmConfig> gtmConfigProvider, Provider<RemoteConfig> remoteConfigProvider, Provider<Context> contextProvider, Provider<RemoteGtmKeysRepeatingStore> remoteGtmKeysRepeatingStoreProvider) {
        return new ConfigBaseProxyImpl_Factory(gtmConfigProvider, remoteConfigProvider, contextProvider, remoteGtmKeysRepeatingStoreProvider);
    }

    public static ConfigBaseProxyImpl newInstance(GtmConfig gtmConfig, RemoteConfig remoteConfig, Context context, RemoteGtmKeysRepeatingStore remoteGtmKeysRepeatingStore) {
        return new ConfigBaseProxyImpl(gtmConfig, remoteConfig, context, remoteGtmKeysRepeatingStore);
    }
}
