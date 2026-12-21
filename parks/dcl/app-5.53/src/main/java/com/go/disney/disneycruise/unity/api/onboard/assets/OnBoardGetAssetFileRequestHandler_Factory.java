package com.go.disney.disneycruise.unity.api.onboard.assets;

import com.disney.ix.asset.AssetManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class OnBoardGetAssetFileRequestHandler_Factory implements Factory<OnBoardGetAssetFileRequestHandler> {
    private final Provider<AssetManager> assetManagerProvider;

    private OnBoardGetAssetFileRequestHandler_Factory(Provider<AssetManager> provider) {
        this.assetManagerProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OnBoardGetAssetFileRequestHandler m1668get() {
        return newInstance((AssetManager) this.assetManagerProvider.get());
    }

    public static OnBoardGetAssetFileRequestHandler_Factory create(Provider<AssetManager> provider) {
        return new OnBoardGetAssetFileRequestHandler_Factory(provider);
    }

    public static OnBoardGetAssetFileRequestHandler newInstance(AssetManager assetManager) {
        return new OnBoardGetAssetFileRequestHandler(assetManager);
    }
}
