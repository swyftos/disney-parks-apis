package com.disney.ix.asset.domain.usecase;

import com.disney.ix.asset.domain.service.AssetDownloadService;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class GetAssetProgressUseCase_Factory implements Factory<GetAssetProgressUseCase> {
    private final Provider<AssetDownloadService> downloadServiceProvider;

    private GetAssetProgressUseCase_Factory(Provider<AssetDownloadService> provider) {
        this.downloadServiceProvider = provider;
    }

    @Override // javax.inject.Provider
    public GetAssetProgressUseCase get() {
        return newInstance(this.downloadServiceProvider.get());
    }

    public static GetAssetProgressUseCase_Factory create(Provider<AssetDownloadService> provider) {
        return new GetAssetProgressUseCase_Factory(provider);
    }

    public static GetAssetProgressUseCase newInstance(AssetDownloadService assetDownloadService) {
        return new GetAssetProgressUseCase(assetDownloadService);
    }
}
