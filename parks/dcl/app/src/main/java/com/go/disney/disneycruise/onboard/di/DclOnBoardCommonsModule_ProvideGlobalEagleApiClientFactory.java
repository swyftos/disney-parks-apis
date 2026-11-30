package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.data.globaleagle.remote.GlobalEagleApiClient;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.settings.GtmConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardCommonsModule_ProvideGlobalEagleApiClientFactory implements Factory<GlobalEagleApiClient> {
    private final Provider<GtmConfig> gtmConfigProvider;
    private final DclOnBoardCommonsModule module;
    private final Provider<RemoteConfig> remoteConfigProvider;
    private final Provider<RetrofitHelper> retrofitHelperProvider;

    private DclOnBoardCommonsModule_ProvideGlobalEagleApiClientFactory(DclOnBoardCommonsModule module, Provider<RetrofitHelper> retrofitHelperProvider, Provider<GtmConfig> gtmConfigProvider, Provider<RemoteConfig> remoteConfigProvider) {
        this.module = module;
        this.retrofitHelperProvider = retrofitHelperProvider;
        this.gtmConfigProvider = gtmConfigProvider;
        this.remoteConfigProvider = remoteConfigProvider;
    }

    @Override // javax.inject.Provider
    public GlobalEagleApiClient get() {
        return provideGlobalEagleApiClient(this.module, this.retrofitHelperProvider.get(), this.gtmConfigProvider.get(), this.remoteConfigProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideGlobalEagleApiClientFactory create(DclOnBoardCommonsModule module, Provider<RetrofitHelper> retrofitHelperProvider, Provider<GtmConfig> gtmConfigProvider, Provider<RemoteConfig> remoteConfigProvider) {
        return new DclOnBoardCommonsModule_ProvideGlobalEagleApiClientFactory(module, retrofitHelperProvider, gtmConfigProvider, remoteConfigProvider);
    }

    public static GlobalEagleApiClient provideGlobalEagleApiClient(DclOnBoardCommonsModule instance, RetrofitHelper retrofitHelper, GtmConfig gtmConfig, RemoteConfig remoteConfig) {
        return (GlobalEagleApiClient) Preconditions.checkNotNullFromProvides(instance.provideGlobalEagleApiClient(retrofitHelper, gtmConfig, remoteConfig));
    }
}
