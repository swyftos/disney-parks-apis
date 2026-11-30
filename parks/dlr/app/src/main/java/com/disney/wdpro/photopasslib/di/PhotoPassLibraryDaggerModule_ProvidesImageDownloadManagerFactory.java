package com.disney.wdpro.photopasslib.di;

import android.content.Context;
import com.disney.wdpro.photopasslib.download.image.ImageDownloadManager;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvidesImageDownloadManagerFactory implements e<ImageDownloadManager> {
    private final j<Context> contextProvider;
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvidesImageDownloadManagerFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<Context> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.contextProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvidesImageDownloadManagerFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<Context> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvidesImageDownloadManagerFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static ImageDownloadManager providesImageDownloadManager(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, Context context) {
        return (ImageDownloadManager) i.e(photoPassLibraryDaggerModule.providesImageDownloadManager(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ImageDownloadManager m199get() {
        return providesImageDownloadManager(this.module, (Context) this.contextProvider.get());
    }
}
