package com.go.disney.disneycruise.unity.api.onboard.assets;

import com.disney.ix.asset.AssetManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class OnBoardGetAssetFileRequestHandler_Factory implements Factory<OnBoardGetAssetFileRequestHandler> {
    private final Provider<AssetManager> assetManagerProvider;

    private OnBoardGetAssetFileRequestHandler_Factory(Provider<AssetManager> provider) {
        this.assetManagerProvider = provider;
    }

    @Override // javax.inject.Provider
    public OnBoardGetAssetFileRequestHandler get() {
        return newInstance(this.assetManagerProvider.get());
    }

    public static OnBoardGetAssetFileRequestHandler_Factory create(Provider<AssetManager> provider) {
        return new OnBoardGetAssetFileRequestHandler_Factory(provider);
    }

    public static OnBoardGetAssetFileRequestHandler newInstance(AssetManager assetManager) {
        return new OnBoardGetAssetFileRequestHandler(assetManager);
    }
}
