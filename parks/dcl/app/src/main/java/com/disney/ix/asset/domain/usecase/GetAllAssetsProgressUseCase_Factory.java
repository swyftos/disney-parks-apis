package com.disney.ix.asset.domain.usecase;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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
