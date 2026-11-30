package com.go.disney.disneycruise.onboard.di;

import android.app.DownloadManager;
import android.content.Context;
import com.disney.ix.asset.domain.service.AssetDownloadService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardCommonsModule_ProvideAssetDownloadServiceFactory implements Factory<AssetDownloadService> {
    private final Provider<Context> contextProvider;
    private final Provider<DownloadManager> downloadManagerProvider;
    private final DclOnBoardCommonsModule module;

    private DclOnBoardCommonsModule_ProvideAssetDownloadServiceFactory(DclOnBoardCommonsModule module, Provider<Context> contextProvider, Provider<DownloadManager> downloadManagerProvider) {
        this.module = module;
        this.contextProvider = contextProvider;
        this.downloadManagerProvider = downloadManagerProvider;
    }

    @Override // javax.inject.Provider
    public AssetDownloadService get() {
        return provideAssetDownloadService(this.module, this.contextProvider.get(), this.downloadManagerProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideAssetDownloadServiceFactory create(DclOnBoardCommonsModule module, Provider<Context> contextProvider, Provider<DownloadManager> downloadManagerProvider) {
        return new DclOnBoardCommonsModule_ProvideAssetDownloadServiceFactory(module, contextProvider, downloadManagerProvider);
    }

    public static AssetDownloadService provideAssetDownloadService(DclOnBoardCommonsModule instance, Context context, DownloadManager downloadManager) {
        return (AssetDownloadService) Preconditions.checkNotNullFromProvides(instance.provideAssetDownloadService(context, downloadManager));
    }
}
