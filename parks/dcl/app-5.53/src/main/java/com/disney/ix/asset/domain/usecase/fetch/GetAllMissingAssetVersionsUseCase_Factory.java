package com.disney.ix.asset.domain.usecase.fetch;

import com.disney.ix.asset.domain.repository.GameAssetsRepository;
import com.disney.ix.asset.domain.usecase.IsValidAssetUseCase;
import com.disney.ix.asset.domain.usecase.ResolveActiveAssetPathUseCase;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class GetAllMissingAssetVersionsUseCase_Factory implements Factory<GetAllMissingAssetVersionsUseCase> {
    private final Provider<GameAssetsRepository> gameAssetsRepositoryProvider;
    private final Provider<IsValidAssetUseCase> isValidAssetUseCaseProvider;
    private final Provider<ResolveActiveAssetPathUseCase> resolveActiveAssetPathUseCaseProvider;

    private GetAllMissingAssetVersionsUseCase_Factory(Provider<GameAssetsRepository> provider, Provider<ResolveActiveAssetPathUseCase> provider2, Provider<IsValidAssetUseCase> provider3) {
        this.gameAssetsRepositoryProvider = provider;
        this.resolveActiveAssetPathUseCaseProvider = provider2;
        this.isValidAssetUseCaseProvider = provider3;
    }

    @Override // javax.inject.Provider
    public GetAllMissingAssetVersionsUseCase get() {
        return newInstance(this.gameAssetsRepositoryProvider.get(), this.resolveActiveAssetPathUseCaseProvider.get(), this.isValidAssetUseCaseProvider.get());
    }

    public static GetAllMissingAssetVersionsUseCase_Factory create(Provider<GameAssetsRepository> provider, Provider<ResolveActiveAssetPathUseCase> provider2, Provider<IsValidAssetUseCase> provider3) {
        return new GetAllMissingAssetVersionsUseCase_Factory(provider, provider2, provider3);
    }

    public static GetAllMissingAssetVersionsUseCase newInstance(GameAssetsRepository gameAssetsRepository, ResolveActiveAssetPathUseCase resolveActiveAssetPathUseCase, IsValidAssetUseCase isValidAssetUseCase) {
        return new GetAllMissingAssetVersionsUseCase(gameAssetsRepository, resolveActiveAssetPathUseCase, isValidAssetUseCase);
    }
}
