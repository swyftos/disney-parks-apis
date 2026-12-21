package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.data.config.remote.ConfigApiClient;
import com.go.disney.disneycruise.settings.GtmConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardCommonsModule_ProvideConfigApiClientFactory implements Factory<ConfigApiClient> {
    private final Provider<GtmConfig> gtmConfigProvider;
    private final DclOnBoardCommonsModule module;
    private final Provider<RetrofitHelper> retrofitHelperProvider;

    private DclOnBoardCommonsModule_ProvideConfigApiClientFactory(DclOnBoardCommonsModule module, Provider<GtmConfig> gtmConfigProvider, Provider<RetrofitHelper> retrofitHelperProvider) {
        this.module = module;
        this.gtmConfigProvider = gtmConfigProvider;
        this.retrofitHelperProvider = retrofitHelperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ConfigApiClient m1374get() {
        return provideConfigApiClient(this.module, (GtmConfig) this.gtmConfigProvider.get(), (RetrofitHelper) this.retrofitHelperProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideConfigApiClientFactory create(DclOnBoardCommonsModule module, Provider<GtmConfig> gtmConfigProvider, Provider<RetrofitHelper> retrofitHelperProvider) {
        return new DclOnBoardCommonsModule_ProvideConfigApiClientFactory(module, gtmConfigProvider, retrofitHelperProvider);
    }

    public static ConfigApiClient provideConfigApiClient(DclOnBoardCommonsModule instance, GtmConfig gtmConfig, RetrofitHelper retrofitHelper) {
        return (ConfigApiClient) Preconditions.checkNotNullFromProvides(instance.provideConfigApiClient(gtmConfig, retrofitHelper));
    }
}
