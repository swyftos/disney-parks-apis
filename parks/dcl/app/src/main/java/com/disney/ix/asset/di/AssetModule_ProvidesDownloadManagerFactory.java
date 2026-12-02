package com.disney.ix.asset.di;

import android.app.DownloadManager;
import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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
