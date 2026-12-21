package com.disney.ix.asset.domain.usecase.fetch;

import com.disney.ix.asset.domain.usecase.IsValidAssetUseCase;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class FetchAllRequiredAssetsUseCase_Factory implements Factory<FetchAllRequiredAssetsUseCase> {
    private final Provider<AsyncFetchAssetUseCase> fetchAssetUseCaseProvider;
    private final Provider<IsValidAssetUseCase> isValidAssetUseCaseProvider;

    private FetchAllRequiredAssetsUseCase_Factory(Provider<AsyncFetchAssetUseCase> provider, Provider<IsValidAssetUseCase> provider2) {
        this.fetchAssetUseCaseProvider = provider;
        this.isValidAssetUseCaseProvider = provider2;
    }

    @Override // javax.inject.Provider
    public FetchAllRequiredAssetsUseCase get() {
        return newInstance(this.fetchAssetUseCaseProvider.get(), this.isValidAssetUseCaseProvider.get());
    }

    public static FetchAllRequiredAssetsUseCase_Factory create(Provider<AsyncFetchAssetUseCase> provider, Provider<IsValidAssetUseCase> provider2) {
        return new FetchAllRequiredAssetsUseCase_Factory(provider, provider2);
    }

    public static FetchAllRequiredAssetsUseCase newInstance(AsyncFetchAssetUseCase asyncFetchAssetUseCase, IsValidAssetUseCase isValidAssetUseCase) {
        return new FetchAllRequiredAssetsUseCase(asyncFetchAssetUseCase, isValidAssetUseCase);
    }
}
