package com.disney.ix.asset.domain.usecase.fetch;

import com.disney.ix.asset.domain.repository.GameAssetsRepository;
import com.disney.ix.asset.domain.usecase.ResolveActiveAssetPathUseCase;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class AwaitFetchGameAssetByNameUseCase_Factory implements Factory<AwaitFetchGameAssetByNameUseCase> {
    private final Provider<AwaitFetchAssetUseCase> fetchAssetUseCaseProvider;
    private final Provider<GameAssetsRepository> gameAssetsRepositoryProvider;
    private final Provider<ResolveActiveAssetPathUseCase> resolveActiveAssetPathUseCaseProvider;

    private AwaitFetchGameAssetByNameUseCase_Factory(Provider<GameAssetsRepository> provider, Provider<ResolveActiveAssetPathUseCase> provider2, Provider<AwaitFetchAssetUseCase> provider3) {
        this.gameAssetsRepositoryProvider = provider;
        this.resolveActiveAssetPathUseCaseProvider = provider2;
        this.fetchAssetUseCaseProvider = provider3;
    }

    @Override // javax.inject.Provider
    public AwaitFetchGameAssetByNameUseCase get() {
        return newInstance(this.gameAssetsRepositoryProvider.get(), this.resolveActiveAssetPathUseCaseProvider.get(), this.fetchAssetUseCaseProvider.get());
    }

    public static AwaitFetchGameAssetByNameUseCase_Factory create(Provider<GameAssetsRepository> provider, Provider<ResolveActiveAssetPathUseCase> provider2, Provider<AwaitFetchAssetUseCase> provider3) {
        return new AwaitFetchGameAssetByNameUseCase_Factory(provider, provider2, provider3);
    }

    public static AwaitFetchGameAssetByNameUseCase newInstance(GameAssetsRepository gameAssetsRepository, ResolveActiveAssetPathUseCase resolveActiveAssetPathUseCase, AwaitFetchAssetUseCase awaitFetchAssetUseCase) {
        return new AwaitFetchGameAssetByNameUseCase(gameAssetsRepository, resolveActiveAssetPathUseCase, awaitFetchAssetUseCase);
    }
}
