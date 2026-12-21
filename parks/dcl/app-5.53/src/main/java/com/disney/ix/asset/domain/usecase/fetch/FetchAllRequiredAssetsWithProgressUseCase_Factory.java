package com.disney.ix.asset.domain.usecase.fetch;

import com.disney.ix.asset.domain.usecase.GetAllAssetsProgressUseCase;
import com.disney.ix.asset.domain.usecase.ResolveActiveAssetPathUseCase;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class FetchAllRequiredAssetsWithProgressUseCase_Factory implements Factory<FetchAllRequiredAssetsWithProgressUseCase> {
    private final Provider<FetchAllRequiredAssetsUseCase> fetchAllRequiredAssetsUseCaseProvider;
    private final Provider<GetAllAssetsProgressUseCase> getAllAssetProgressUseCaseProvider;
    private final Provider<GetAllMissingAssetVersionsUseCase> getAllMissingAssetVersionsUseCaseProvider;
    private final Provider<ResolveActiveAssetPathUseCase> resolveActiveAssetPathUseCaseProvider;

    private FetchAllRequiredAssetsWithProgressUseCase_Factory(Provider<FetchAllRequiredAssetsUseCase> provider, Provider<GetAllMissingAssetVersionsUseCase> provider2, Provider<GetAllAssetsProgressUseCase> provider3, Provider<ResolveActiveAssetPathUseCase> provider4) {
        this.fetchAllRequiredAssetsUseCaseProvider = provider;
        this.getAllMissingAssetVersionsUseCaseProvider = provider2;
        this.getAllAssetProgressUseCaseProvider = provider3;
        this.resolveActiveAssetPathUseCaseProvider = provider4;
    }

    @Override // javax.inject.Provider
    public FetchAllRequiredAssetsWithProgressUseCase get() {
        return newInstance(this.fetchAllRequiredAssetsUseCaseProvider.get(), this.getAllMissingAssetVersionsUseCaseProvider.get(), this.getAllAssetProgressUseCaseProvider.get(), this.resolveActiveAssetPathUseCaseProvider.get());
    }

    public static FetchAllRequiredAssetsWithProgressUseCase_Factory create(Provider<FetchAllRequiredAssetsUseCase> provider, Provider<GetAllMissingAssetVersionsUseCase> provider2, Provider<GetAllAssetsProgressUseCase> provider3, Provider<ResolveActiveAssetPathUseCase> provider4) {
        return new FetchAllRequiredAssetsWithProgressUseCase_Factory(provider, provider2, provider3, provider4);
    }

    public static FetchAllRequiredAssetsWithProgressUseCase newInstance(FetchAllRequiredAssetsUseCase fetchAllRequiredAssetsUseCase, GetAllMissingAssetVersionsUseCase getAllMissingAssetVersionsUseCase, GetAllAssetsProgressUseCase getAllAssetsProgressUseCase, ResolveActiveAssetPathUseCase resolveActiveAssetPathUseCase) {
        return new FetchAllRequiredAssetsWithProgressUseCase(fetchAllRequiredAssetsUseCase, getAllMissingAssetVersionsUseCase, getAllAssetsProgressUseCase, resolveActiveAssetPathUseCase);
    }
}
