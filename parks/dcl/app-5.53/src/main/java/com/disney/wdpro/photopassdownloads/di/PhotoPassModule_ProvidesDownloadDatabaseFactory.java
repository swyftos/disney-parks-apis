package com.disney.wdpro.photopassdownloads.di;

import android.content.Context;
import com.disney.wdpro.photopassdownloads.data.db.DownloadDatabase;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class PhotoPassModule_ProvidesDownloadDatabaseFactory implements Factory<DownloadDatabase> {
    private final Provider<Context> contextProvider;
    private final PhotoPassModule module;

    public PhotoPassModule_ProvidesDownloadDatabaseFactory(PhotoPassModule module, Provider<Context> contextProvider) {
        this.module = module;
        this.contextProvider = contextProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DownloadDatabase m9951get() {
        return providesDownloadDatabase(this.module, (Context) this.contextProvider.get());
    }

    public static PhotoPassModule_ProvidesDownloadDatabaseFactory create(PhotoPassModule module, Provider<Context> contextProvider) {
        return new PhotoPassModule_ProvidesDownloadDatabaseFactory(module, contextProvider);
    }

    public static DownloadDatabase providesDownloadDatabase(PhotoPassModule instance, Context context) {
        return (DownloadDatabase) Preconditions.checkNotNullFromProvides(instance.providesDownloadDatabase(context));
    }
}
