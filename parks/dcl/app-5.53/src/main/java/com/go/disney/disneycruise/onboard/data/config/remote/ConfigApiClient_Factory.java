package com.go.disney.disneycruise.onboard.data.config.remote;

import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.settings.GtmConfig;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ConfigApiClient_Factory implements Factory<ConfigApiClient> {
    private final Provider<GtmConfig> gtmConfigProvider;
    private final Provider<RetrofitHelper> retrofitHelperProvider;

    private ConfigApiClient_Factory(Provider<GtmConfig> gtmConfigProvider, Provider<RetrofitHelper> retrofitHelperProvider) {
        this.gtmConfigProvider = gtmConfigProvider;
        this.retrofitHelperProvider = retrofitHelperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ConfigApiClient m1341get() {
        return newInstance((GtmConfig) this.gtmConfigProvider.get(), (RetrofitHelper) this.retrofitHelperProvider.get());
    }

    public static ConfigApiClient_Factory create(Provider<GtmConfig> gtmConfigProvider, Provider<RetrofitHelper> retrofitHelperProvider) {
        return new ConfigApiClient_Factory(gtmConfigProvider, retrofitHelperProvider);
    }

    public static ConfigApiClient newInstance(GtmConfig gtmConfig, RetrofitHelper retrofitHelper) {
        return new ConfigApiClient(gtmConfig, retrofitHelper);
    }
}
