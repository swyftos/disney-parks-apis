package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.ui.dashboard.PhotoPassDashboardManager;
import com.disney.wdpro.photopasslib.ui.dashboard.PhotoPassDashboardManagerImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvidesPhotoPassDashboardManagerFactory implements e<PhotoPassDashboardManager> {
    private final PhotoPassLibraryDaggerModule module;
    private final j<PhotoPassDashboardManagerImpl> photoPassDashboardManagerProvider;

    private PhotoPassLibraryDaggerModule_ProvidesPhotoPassDashboardManagerFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<PhotoPassDashboardManagerImpl> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.photoPassDashboardManagerProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvidesPhotoPassDashboardManagerFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<PhotoPassDashboardManagerImpl> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvidesPhotoPassDashboardManagerFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static PhotoPassDashboardManager providesPhotoPassDashboardManager(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, PhotoPassDashboardManagerImpl photoPassDashboardManagerImpl) {
        return (PhotoPassDashboardManager) i.e(photoPassLibraryDaggerModule.providesPhotoPassDashboardManager(photoPassDashboardManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PhotoPassDashboardManager m206get() {
        return providesPhotoPassDashboardManager(this.module, (PhotoPassDashboardManagerImpl) this.photoPassDashboardManagerProvider.get());
    }
}
