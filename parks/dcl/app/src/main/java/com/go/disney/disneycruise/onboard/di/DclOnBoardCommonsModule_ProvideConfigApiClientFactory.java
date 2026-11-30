package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.data.config.remote.ConfigApiClient;
import com.go.disney.disneycruise.settings.GtmConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardCommonsModule_ProvideConfigApiClientFactory implements Factory<ConfigApiClient> {
    private final Provider<GtmConfig> gtmConfigProvider;
    private final DclOnBoardCommonsModule module;
    private final Provider<RetrofitHelper> retrofitHelperProvider;

    private DclOnBoardCommonsModule_ProvideConfigApiClientFactory(DclOnBoardCommonsModule module, Provider<GtmConfig> gtmConfigProvider, Provider<RetrofitHelper> retrofitHelperProvider) {
        this.module = module;
        this.gtmConfigProvider = gtmConfigProvider;
        this.retrofitHelperProvider = retrofitHelperProvider;
    }

    @Override // javax.inject.Provider
    public ConfigApiClient get() {
        return provideConfigApiClient(this.module, this.gtmConfigProvider.get(), this.retrofitHelperProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideConfigApiClientFactory create(DclOnBoardCommonsModule module, Provider<GtmConfig> gtmConfigProvider, Provider<RetrofitHelper> retrofitHelperProvider) {
        return new DclOnBoardCommonsModule_ProvideConfigApiClientFactory(module, gtmConfigProvider, retrofitHelperProvider);
    }

    public static ConfigApiClient provideConfigApiClient(DclOnBoardCommonsModule instance, GtmConfig gtmConfig, RetrofitHelper retrofitHelper) {
        return (ConfigApiClient) Preconditions.checkNotNullFromProvides(instance.provideConfigApiClient(gtmConfig, retrofitHelper));
    }
}
