package com.disney.wdpro.photopasslib.di;

import android.content.Context;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBannerHelper;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes23.dex */
public final class PhotoPassLibraryDaggerModule_ProvidesErrorBannerFactory implements e<PhotoPassBannerHelper> {
    private final j<Context> contextProvider;
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvidesErrorBannerFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<Context> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.contextProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvidesErrorBannerFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<Context> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvidesErrorBannerFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static PhotoPassBannerHelper providesErrorBanner(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, Context context) {
        return (PhotoPassBannerHelper) i.e(photoPassLibraryDaggerModule.providesErrorBanner(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PhotoPassBannerHelper m192get() {
        return providesErrorBanner(this.module, (Context) this.contextProvider.get());
    }
}
