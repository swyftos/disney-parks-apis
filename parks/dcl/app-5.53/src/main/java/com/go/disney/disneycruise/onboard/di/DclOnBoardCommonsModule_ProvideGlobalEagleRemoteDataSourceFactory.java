package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.onboard.data.globaleagle.remote.GlobalEagleApiClient;
import com.go.disney.disneycruise.onboard.data.globaleagle.remote.GlobalEagleRemoteDataSource;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardCommonsModule_ProvideGlobalEagleRemoteDataSourceFactory implements Factory<GlobalEagleRemoteDataSource> {
    private final Provider<GlobalEagleApiClient> globalEagleApiClientProvider;
    private final DclOnBoardCommonsModule module;

    private DclOnBoardCommonsModule_ProvideGlobalEagleRemoteDataSourceFactory(DclOnBoardCommonsModule module, Provider<GlobalEagleApiClient> globalEagleApiClientProvider) {
        this.module = module;
        this.globalEagleApiClientProvider = globalEagleApiClientProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GlobalEagleRemoteDataSource m1386get() {
        return provideGlobalEagleRemoteDataSource(this.module, (GlobalEagleApiClient) this.globalEagleApiClientProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideGlobalEagleRemoteDataSourceFactory create(DclOnBoardCommonsModule module, Provider<GlobalEagleApiClient> globalEagleApiClientProvider) {
        return new DclOnBoardCommonsModule_ProvideGlobalEagleRemoteDataSourceFactory(module, globalEagleApiClientProvider);
    }

    public static GlobalEagleRemoteDataSource provideGlobalEagleRemoteDataSource(DclOnBoardCommonsModule instance, GlobalEagleApiClient globalEagleApiClient) {
        return (GlobalEagleRemoteDataSource) Preconditions.checkNotNullFromProvides(instance.provideGlobalEagleRemoteDataSource(globalEagleApiClient));
    }
}
