package com.disney.ix.asset.domain.usecase;

import com.disney.ix.asset.domain.usecase.fetch.AwaitFetchGameAssetByNameUseCase;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class GetGameAssetByNameUseCase_Factory implements Factory<GetGameAssetByNameUseCase> {
    private final Provider<AssetExistsUseCase> assetExistsUseCaseProvider;
    private final Provider<AwaitFetchGameAssetByNameUseCase> awaitFetchGameAssetByNameUseCaseProvider;
    private final Provider<ResolveActiveAssetPathUseCase> resolveActivePathUseCaseProvider;

    private GetGameAssetByNameUseCase_Factory(Provider<AwaitFetchGameAssetByNameUseCase> provider, Provider<AssetExistsUseCase> provider2, Provider<ResolveActiveAssetPathUseCase> provider3) {
        this.awaitFetchGameAssetByNameUseCaseProvider = provider;
        this.assetExistsUseCaseProvider = provider2;
        this.resolveActivePathUseCaseProvider = provider3;
    }

    @Override // javax.inject.Provider
    public GetGameAssetByNameUseCase get() {
        return newInstance(this.awaitFetchGameAssetByNameUseCaseProvider.get(), this.assetExistsUseCaseProvider.get(), this.resolveActivePathUseCaseProvider.get());
    }

    public static GetGameAssetByNameUseCase_Factory create(Provider<AwaitFetchGameAssetByNameUseCase> provider, Provider<AssetExistsUseCase> provider2, Provider<ResolveActiveAssetPathUseCase> provider3) {
        return new GetGameAssetByNameUseCase_Factory(provider, provider2, provider3);
    }

    public static GetGameAssetByNameUseCase newInstance(AwaitFetchGameAssetByNameUseCase awaitFetchGameAssetByNameUseCase, AssetExistsUseCase assetExistsUseCase, ResolveActiveAssetPathUseCase resolveActiveAssetPathUseCase) {
        return new GetGameAssetByNameUseCase(awaitFetchGameAssetByNameUseCase, assetExistsUseCase, resolveActiveAssetPathUseCase);
    }
}
