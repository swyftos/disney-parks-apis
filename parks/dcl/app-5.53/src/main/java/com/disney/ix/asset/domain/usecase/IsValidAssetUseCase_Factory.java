package com.disney.ix.asset.domain.usecase;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class IsValidAssetUseCase_Factory implements Factory<IsValidAssetUseCase> {
    private final Provider<AssetExistsUseCase> assetExistsUseCaseProvider;

    private IsValidAssetUseCase_Factory(Provider<AssetExistsUseCase> provider) {
        this.assetExistsUseCaseProvider = provider;
    }

    @Override // javax.inject.Provider
    public IsValidAssetUseCase get() {
        return newInstance(this.assetExistsUseCaseProvider.get());
    }

    public static IsValidAssetUseCase_Factory create(Provider<AssetExistsUseCase> provider) {
        return new IsValidAssetUseCase_Factory(provider);
    }

    public static IsValidAssetUseCase newInstance(AssetExistsUseCase assetExistsUseCase) {
        return new IsValidAssetUseCase(assetExistsUseCase);
    }
}
