package com.go.disney.disneycruise.onboard.di;

import com.disney.ix.asset.AssetManager;
import com.disney.ix.asset.domain.provider.PathProvider;
import com.disney.ix.asset.domain.usecase.DeleteAssetsUseCase;
import com.disney.ix.asset.domain.usecase.GetDataAssetByNameUseCase;
import com.disney.ix.asset.domain.usecase.GetGameAssetByNameUseCase;
import com.disney.ix.asset.domain.usecase.fetch.AsyncFetchGameAndDataAssetsUseCase;
import com.disney.ix.asset.domain.usecase.fetch.FetchAllRequiredAssetsWithProgressUseCase;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardCommonsModule_ProvideAssetManagerFactory implements Factory<AssetManager> {
    private final Provider<DeleteAssetsUseCase> deleteAssetUseCaseProvider;
    private final Provider<FetchAllRequiredAssetsWithProgressUseCase> fetchAllRequiredAssetsWithProgressUseCaseProvider;
    private final Provider<AsyncFetchGameAndDataAssetsUseCase> fetchGameAssetsUseCaseProvider;
    private final Provider<GetDataAssetByNameUseCase> getDataAssetByNameUseCaseProvider;
    private final Provider<GetGameAssetByNameUseCase> getGameAssetByNameUseCaseProvider;
    private final DclOnBoardCommonsModule module;
    private final Provider<PathProvider> providerProvider;

    private DclOnBoardCommonsModule_ProvideAssetManagerFactory(DclOnBoardCommonsModule module, Provider<AsyncFetchGameAndDataAssetsUseCase> fetchGameAssetsUseCaseProvider, Provider<FetchAllRequiredAssetsWithProgressUseCase> fetchAllRequiredAssetsWithProgressUseCaseProvider, Provider<GetGameAssetByNameUseCase> getGameAssetByNameUseCaseProvider, Provider<GetDataAssetByNameUseCase> getDataAssetByNameUseCaseProvider, Provider<DeleteAssetsUseCase> deleteAssetUseCaseProvider, Provider<PathProvider> providerProvider) {
        this.module = module;
        this.fetchGameAssetsUseCaseProvider = fetchGameAssetsUseCaseProvider;
        this.fetchAllRequiredAssetsWithProgressUseCaseProvider = fetchAllRequiredAssetsWithProgressUseCaseProvider;
        this.getGameAssetByNameUseCaseProvider = getGameAssetByNameUseCaseProvider;
        this.getDataAssetByNameUseCaseProvider = getDataAssetByNameUseCaseProvider;
        this.deleteAssetUseCaseProvider = deleteAssetUseCaseProvider;
        this.providerProvider = providerProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AssetManager m1372get() {
        return provideAssetManager(this.module, (AsyncFetchGameAndDataAssetsUseCase) this.fetchGameAssetsUseCaseProvider.get(), (FetchAllRequiredAssetsWithProgressUseCase) this.fetchAllRequiredAssetsWithProgressUseCaseProvider.get(), (GetGameAssetByNameUseCase) this.getGameAssetByNameUseCaseProvider.get(), (GetDataAssetByNameUseCase) this.getDataAssetByNameUseCaseProvider.get(), (DeleteAssetsUseCase) this.deleteAssetUseCaseProvider.get(), (PathProvider) this.providerProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideAssetManagerFactory create(DclOnBoardCommonsModule module, Provider<AsyncFetchGameAndDataAssetsUseCase> fetchGameAssetsUseCaseProvider, Provider<FetchAllRequiredAssetsWithProgressUseCase> fetchAllRequiredAssetsWithProgressUseCaseProvider, Provider<GetGameAssetByNameUseCase> getGameAssetByNameUseCaseProvider, Provider<GetDataAssetByNameUseCase> getDataAssetByNameUseCaseProvider, Provider<DeleteAssetsUseCase> deleteAssetUseCaseProvider, Provider<PathProvider> providerProvider) {
        return new DclOnBoardCommonsModule_ProvideAssetManagerFactory(module, fetchGameAssetsUseCaseProvider, fetchAllRequiredAssetsWithProgressUseCaseProvider, getGameAssetByNameUseCaseProvider, getDataAssetByNameUseCaseProvider, deleteAssetUseCaseProvider, providerProvider);
    }

    public static AssetManager provideAssetManager(DclOnBoardCommonsModule instance, AsyncFetchGameAndDataAssetsUseCase fetchGameAssetsUseCase, FetchAllRequiredAssetsWithProgressUseCase fetchAllRequiredAssetsWithProgressUseCase, GetGameAssetByNameUseCase getGameAssetByNameUseCase, GetDataAssetByNameUseCase getDataAssetByNameUseCase, DeleteAssetsUseCase deleteAssetUseCase, PathProvider provider) {
        return (AssetManager) Preconditions.checkNotNullFromProvides(instance.provideAssetManager(fetchGameAssetsUseCase, fetchAllRequiredAssetsWithProgressUseCase, getGameAssetByNameUseCase, getDataAssetByNameUseCase, deleteAssetUseCase, provider));
    }
}
