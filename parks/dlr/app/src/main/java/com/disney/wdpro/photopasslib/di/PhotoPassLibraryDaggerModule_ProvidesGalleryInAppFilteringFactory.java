package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.gallery.business.PhotoPassGalleryInAppFiltering;
import com.disney.wdpro.photopasslib.gallery.manager.GalleryManagerImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvidesGalleryInAppFilteringFactory implements e<PhotoPassGalleryInAppFiltering> {
    private final j<GalleryManagerImpl> galleryManagerProvider;
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvidesGalleryInAppFilteringFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<GalleryManagerImpl> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.galleryManagerProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvidesGalleryInAppFilteringFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<GalleryManagerImpl> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvidesGalleryInAppFilteringFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static PhotoPassGalleryInAppFiltering providesGalleryInAppFiltering(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, GalleryManagerImpl galleryManagerImpl) {
        return (PhotoPassGalleryInAppFiltering) i.e(photoPassLibraryDaggerModule.providesGalleryInAppFiltering(galleryManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PhotoPassGalleryInAppFiltering m197get() {
        return providesGalleryInAppFiltering(this.module, (GalleryManagerImpl) this.galleryManagerProvider.get());
    }
}
