package com.disney.ix.asset.domain.usecase;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class GetAllAssetsProgressUseCase_Factory implements Factory<GetAllAssetsProgressUseCase> {
    private final Provider<GetAssetProgressUseCase> getAssetProgressUseCaseProvider;

    private GetAllAssetsProgressUseCase_Factory(Provider<GetAssetProgressUseCase> provider) {
        this.getAssetProgressUseCaseProvider = provider;
    }

    @Override // javax.inject.Provider
    public GetAllAssetsProgressUseCase get() {
        return newInstance(this.getAssetProgressUseCaseProvider.get());
    }

    public static GetAllAssetsProgressUseCase_Factory create(Provider<GetAssetProgressUseCase> provider) {
        return new GetAllAssetsProgressUseCase_Factory(provider);
    }

    public static GetAllAssetsProgressUseCase newInstance(GetAssetProgressUseCase getAssetProgressUseCase) {
        return new GetAllAssetsProgressUseCase(getAssetProgressUseCase);
    }
}
