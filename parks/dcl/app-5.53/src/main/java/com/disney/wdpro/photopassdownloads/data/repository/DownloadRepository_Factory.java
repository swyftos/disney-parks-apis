package com.disney.wdpro.photopassdownloads.data.repository;

import com.disney.wdpro.photopassdownloads.data.MediaRepository;
import com.disney.wdpro.photopassdownloads.data.datasource.DownloadStatusDataSource;
import com.disney.wdpro.photopassdownloads.data.db.DownloadDao;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class DownloadRepository_Factory implements Factory<DownloadRepository> {
    private final Provider<DownloadDao> downloadDaoProvider;
    private final Provider<MediaRepository> mediaStoreProvider;
    private final Provider<DownloadStatusDataSource> statusDataSourceProvider;

    public DownloadRepository_Factory(Provider<DownloadDao> downloadDaoProvider, Provider<MediaRepository> mediaStoreProvider, Provider<DownloadStatusDataSource> statusDataSourceProvider) {
        this.downloadDaoProvider = downloadDaoProvider;
        this.mediaStoreProvider = mediaStoreProvider;
        this.statusDataSourceProvider = statusDataSourceProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DownloadRepository m9948get() {
        return newInstance((DownloadDao) this.downloadDaoProvider.get(), (MediaRepository) this.mediaStoreProvider.get(), (DownloadStatusDataSource) this.statusDataSourceProvider.get());
    }

    public static DownloadRepository_Factory create(Provider<DownloadDao> downloadDaoProvider, Provider<MediaRepository> mediaStoreProvider, Provider<DownloadStatusDataSource> statusDataSourceProvider) {
        return new DownloadRepository_Factory(downloadDaoProvider, mediaStoreProvider, statusDataSourceProvider);
    }

    public static DownloadRepository newInstance(DownloadDao downloadDao, MediaRepository mediaStore, DownloadStatusDataSource statusDataSource) {
        return new DownloadRepository(downloadDao, mediaStore, statusDataSource);
    }
}
