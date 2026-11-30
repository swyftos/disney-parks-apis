package com.go.disney.disneycruise.onboard.data.config.remote;

import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.settings.GtmConfig;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ConfigApiClient_Factory implements Factory<ConfigApiClient> {
    private final Provider<GtmConfig> gtmConfigProvider;
    private final Provider<RetrofitHelper> retrofitHelperProvider;

    private ConfigApiClient_Factory(Provider<GtmConfig> gtmConfigProvider, Provider<RetrofitHelper> retrofitHelperProvider) {
        this.gtmConfigProvider = gtmConfigProvider;
        this.retrofitHelperProvider = retrofitHelperProvider;
    }

    @Override // javax.inject.Provider
    public ConfigApiClient get() {
        return newInstance(this.gtmConfigProvider.get(), this.retrofitHelperProvider.get());
    }

    public static ConfigApiClient_Factory create(Provider<GtmConfig> gtmConfigProvider, Provider<RetrofitHelper> retrofitHelperProvider) {
        return new ConfigApiClient_Factory(gtmConfigProvider, retrofitHelperProvider);
    }

    public static ConfigApiClient newInstance(GtmConfig gtmConfig, RetrofitHelper retrofitHelper) {
        return new ConfigApiClient(gtmConfig, retrofitHelper);
    }
}
