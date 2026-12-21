package com.disney.ix.asset.domain.usecase.fetch;

import com.disney.ix.asset.domain.service.AssetDownloadService;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class AwaitFetchAssetUseCase_Factory implements Factory<AwaitFetchAssetUseCase> {
    private final Provider<AssetDownloadService> assetDownloadServiceProvider;

    private AwaitFetchAssetUseCase_Factory(Provider<AssetDownloadService> provider) {
        this.assetDownloadServiceProvider = provider;
    }

    @Override // javax.inject.Provider
    public AwaitFetchAssetUseCase get() {
        return newInstance(this.assetDownloadServiceProvider.get());
    }

    public static AwaitFetchAssetUseCase_Factory create(Provider<AssetDownloadService> provider) {
        return new AwaitFetchAssetUseCase_Factory(provider);
    }

    public static AwaitFetchAssetUseCase newInstance(AssetDownloadService assetDownloadService) {
        return new AwaitFetchAssetUseCase(assetDownloadService);
    }
}
