package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.onboard.data.globaleagle.remote.GlobalEagleApiClient;
import com.go.disney.disneycruise.onboard.data.globaleagle.remote.GlobalEagleRemoteDataSource;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardCommonsModule_ProvideGlobalEagleRemoteDataSourceFactory implements Factory<GlobalEagleRemoteDataSource> {
    private final Provider<GlobalEagleApiClient> globalEagleApiClientProvider;
    private final DclOnBoardCommonsModule module;

    private DclOnBoardCommonsModule_ProvideGlobalEagleRemoteDataSourceFactory(DclOnBoardCommonsModule module, Provider<GlobalEagleApiClient> globalEagleApiClientProvider) {
        this.module = module;
        this.globalEagleApiClientProvider = globalEagleApiClientProvider;
    }

    @Override // javax.inject.Provider
    public GlobalEagleRemoteDataSource get() {
        return provideGlobalEagleRemoteDataSource(this.module, this.globalEagleApiClientProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideGlobalEagleRemoteDataSourceFactory create(DclOnBoardCommonsModule module, Provider<GlobalEagleApiClient> globalEagleApiClientProvider) {
        return new DclOnBoardCommonsModule_ProvideGlobalEagleRemoteDataSourceFactory(module, globalEagleApiClientProvider);
    }

    public static GlobalEagleRemoteDataSource provideGlobalEagleRemoteDataSource(DclOnBoardCommonsModule instance, GlobalEagleApiClient globalEagleApiClient) {
        return (GlobalEagleRemoteDataSource) Preconditions.checkNotNullFromProvides(instance.provideGlobalEagleRemoteDataSource(globalEagleApiClient));
    }
}
