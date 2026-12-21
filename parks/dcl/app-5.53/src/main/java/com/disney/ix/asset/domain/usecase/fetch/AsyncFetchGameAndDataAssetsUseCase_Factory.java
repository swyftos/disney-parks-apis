package com.disney.ix.asset.domain.usecase.fetch;

import com.disney.ix.asset.domain.usecase.DeleteAssetsUseCase;
import com.disney.ix.asset.domain.usecase.IsValidAssetUseCase;
import com.disney.ix.asset.domain.usecase.ResolveActiveAssetPathUseCase;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class AsyncFetchGameAndDataAssetsUseCase_Factory implements Factory<AsyncFetchGameAndDataAssetsUseCase> {
    private final Provider<DeleteAssetsUseCase> deleteAssetsUseCaseProvider;
    private final Provider<FetchAllRequiredAssetsUseCase> fetchAllAssetsUseCaseProvider;
    private final Provider<GetAllMissingAssetVersionsUseCase> getAllMissingAssetVersionsUseCaseProvider;
    private final Provider<IsValidAssetUseCase> isValidAssetUseCaseProvider;
    private final Provider<ResolveActiveAssetPathUseCase> resolveActiveAssetPathUseCaseProvider;

    private AsyncFetchGameAndDataAssetsUseCase_Factory(Provider<DeleteAssetsUseCase> provider, Provider<GetAllMissingAssetVersionsUseCase> provider2, Provider<FetchAllRequiredAssetsUseCase> provider3, Provider<ResolveActiveAssetPathUseCase> provider4, Provider<IsValidAssetUseCase> provider5) {
        this.deleteAssetsUseCaseProvider = provider;
        this.getAllMissingAssetVersionsUseCaseProvider = provider2;
        this.fetchAllAssetsUseCaseProvider = provider3;
        this.resolveActiveAssetPathUseCaseProvider = provider4;
        this.isValidAssetUseCaseProvider = provider5;
    }

    @Override // javax.inject.Provider
    public AsyncFetchGameAndDataAssetsUseCase get() {
        return newInstance(this.deleteAssetsUseCaseProvider.get(), this.getAllMissingAssetVersionsUseCaseProvider.get(), this.fetchAllAssetsUseCaseProvider.get(), this.resolveActiveAssetPathUseCaseProvider.get(), this.isValidAssetUseCaseProvider.get());
    }

    public static AsyncFetchGameAndDataAssetsUseCase_Factory create(Provider<DeleteAssetsUseCase> provider, Provider<GetAllMissingAssetVersionsUseCase> provider2, Provider<FetchAllRequiredAssetsUseCase> provider3, Provider<ResolveActiveAssetPathUseCase> provider4, Provider<IsValidAssetUseCase> provider5) {
        return new AsyncFetchGameAndDataAssetsUseCase_Factory(provider, provider2, provider3, provider4, provider5);
    }

    public static AsyncFetchGameAndDataAssetsUseCase newInstance(DeleteAssetsUseCase deleteAssetsUseCase, GetAllMissingAssetVersionsUseCase getAllMissingAssetVersionsUseCase, FetchAllRequiredAssetsUseCase fetchAllRequiredAssetsUseCase, ResolveActiveAssetPathUseCase resolveActiveAssetPathUseCase, IsValidAssetUseCase isValidAssetUseCase) {
        return new AsyncFetchGameAndDataAssetsUseCase(deleteAssetsUseCase, getAllMissingAssetVersionsUseCase, fetchAllRequiredAssetsUseCase, resolveActiveAssetPathUseCase, isValidAssetUseCase);
    }
}
