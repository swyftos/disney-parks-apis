package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.data.globaleagle.remote.GlobalEagleApiClient;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.settings.GtmConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GlobalEagleApiClient m1384get() {
        return provideGlobalEagleApiClient(this.module, (RetrofitHelper) this.retrofitHelperProvider.get(), (GtmConfig) this.gtmConfigProvider.get(), (RemoteConfig) this.remoteConfigProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideGlobalEagleApiClientFactory create(DclOnBoardCommonsModule module, Provider<RetrofitHelper> retrofitHelperProvider, Provider<GtmConfig> gtmConfigProvider, Provider<RemoteConfig> remoteConfigProvider) {
        return new DclOnBoardCommonsModule_ProvideGlobalEagleApiClientFactory(module, retrofitHelperProvider, gtmConfigProvider, remoteConfigProvider);
    }

    public static GlobalEagleApiClient provideGlobalEagleApiClient(DclOnBoardCommonsModule instance, RetrofitHelper retrofitHelper, GtmConfig gtmConfig, RemoteConfig remoteConfig) {
        return (GlobalEagleApiClient) Preconditions.checkNotNullFromProvides(instance.provideGlobalEagleApiClient(retrofitHelper, gtmConfig, remoteConfig));
    }
}
