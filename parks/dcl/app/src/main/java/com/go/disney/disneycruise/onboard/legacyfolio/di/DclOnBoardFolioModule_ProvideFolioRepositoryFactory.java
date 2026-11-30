package com.go.disney.disneycruise.onboard.legacyfolio.di;

import com.go.disney.disneycruise.cache.CacheControl;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.legacyfolio.data.FolioRepository;
import com.go.disney.disneycruise.onboard.legacyfolio.data.remote.FolioApiClient;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardFolioModule_ProvideFolioRepositoryFactory implements Factory<FolioRepository> {
    private final Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider;
    private final Provider<CacheControl> cacheControlProvider;
    private final Provider<FolioApiClient> folioApiClientProvider;
    private final DclOnBoardFolioModule module;
    private final Provider<RemoteConfig> remoteConfigProvider;

    private DclOnBoardFolioModule_ProvideFolioRepositoryFactory(DclOnBoardFolioModule module, Provider<RemoteConfig> remoteConfigProvider, Provider<CacheControl> cacheControlProvider, Provider<FolioApiClient> folioApiClientProvider, Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider) {
        this.module = module;
        this.remoteConfigProvider = remoteConfigProvider;
        this.cacheControlProvider = cacheControlProvider;
        this.folioApiClientProvider = folioApiClientProvider;
        this.assemblyServiceApiClientProvider = assemblyServiceApiClientProvider;
    }

    @Override // javax.inject.Provider
    public FolioRepository get() {
        return provideFolioRepository(this.module, this.remoteConfigProvider.get(), this.cacheControlProvider.get(), this.folioApiClientProvider.get(), this.assemblyServiceApiClientProvider.get());
    }

    public static DclOnBoardFolioModule_ProvideFolioRepositoryFactory create(DclOnBoardFolioModule module, Provider<RemoteConfig> remoteConfigProvider, Provider<CacheControl> cacheControlProvider, Provider<FolioApiClient> folioApiClientProvider, Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider) {
        return new DclOnBoardFolioModule_ProvideFolioRepositoryFactory(module, remoteConfigProvider, cacheControlProvider, folioApiClientProvider, assemblyServiceApiClientProvider);
    }

    public static FolioRepository provideFolioRepository(DclOnBoardFolioModule instance, RemoteConfig remoteConfig, CacheControl cacheControl, FolioApiClient folioApiClient, AssemblyServiceApiClient assemblyServiceApiClient) {
        return (FolioRepository) Preconditions.checkNotNullFromProvides(instance.provideFolioRepository(remoteConfig, cacheControl, folioApiClient, assemblyServiceApiClient));
    }
}
