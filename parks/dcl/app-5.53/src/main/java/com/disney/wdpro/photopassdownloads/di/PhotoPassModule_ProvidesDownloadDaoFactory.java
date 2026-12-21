package com.disney.wdpro.photopassdownloads.di;

import com.disney.wdpro.photopassdownloads.data.db.DownloadDao;
import com.disney.wdpro.photopassdownloads.data.db.DownloadDatabase;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class PhotoPassModule_ProvidesDownloadDaoFactory implements Factory<DownloadDao> {
    private final Provider<DownloadDatabase> downloadDatabaseProvider;
    private final PhotoPassModule module;

    public PhotoPassModule_ProvidesDownloadDaoFactory(PhotoPassModule module, Provider<DownloadDatabase> downloadDatabaseProvider) {
        this.module = module;
        this.downloadDatabaseProvider = downloadDatabaseProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DownloadDao m9950get() {
        return providesDownloadDao(this.module, (DownloadDatabase) this.downloadDatabaseProvider.get());
    }

    public static PhotoPassModule_ProvidesDownloadDaoFactory create(PhotoPassModule module, Provider<DownloadDatabase> downloadDatabaseProvider) {
        return new PhotoPassModule_ProvidesDownloadDaoFactory(module, downloadDatabaseProvider);
    }

    public static DownloadDao providesDownloadDao(PhotoPassModule instance, DownloadDatabase downloadDatabase) {
        return (DownloadDao) Preconditions.checkNotNullFromProvides(instance.providesDownloadDao(downloadDatabase));
    }
}
