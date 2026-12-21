package com.disney.ix.asset.di;

import android.app.DownloadManager;
import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class AssetModule_ProvidesDownloadManagerFactory implements Factory<DownloadManager> {
    private final Provider<Context> contextProvider;
    private final AssetModule module;

    private AssetModule_ProvidesDownloadManagerFactory(AssetModule assetModule, Provider<Context> provider) {
        this.module = assetModule;
        this.contextProvider = provider;
    }

    @Override // javax.inject.Provider
    public DownloadManager get() {
        return providesDownloadManager(this.module, this.contextProvider.get());
    }

    public static AssetModule_ProvidesDownloadManagerFactory create(AssetModule assetModule, Provider<Context> provider) {
        return new AssetModule_ProvidesDownloadManagerFactory(assetModule, provider);
    }

    public static DownloadManager providesDownloadManager(AssetModule assetModule, Context context) {
        return (DownloadManager) Preconditions.checkNotNullFromProvides(assetModule.providesDownloadManager(context));
    }
}
