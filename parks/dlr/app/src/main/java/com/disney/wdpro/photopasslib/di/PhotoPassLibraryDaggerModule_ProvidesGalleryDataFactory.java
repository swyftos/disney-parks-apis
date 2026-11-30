package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.gallery.ui.GalleryDataHolder;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvidesGalleryDataFactory implements e<GalleryDataHolder> {
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvidesGalleryDataFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule) {
        this.module = photoPassLibraryDaggerModule;
    }

    public static PhotoPassLibraryDaggerModule_ProvidesGalleryDataFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule) {
        return new PhotoPassLibraryDaggerModule_ProvidesGalleryDataFactory(photoPassLibraryDaggerModule);
    }

    public static GalleryDataHolder providesGalleryData(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule) {
        return (GalleryDataHolder) i.e(photoPassLibraryDaggerModule.providesGalleryData());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GalleryDataHolder m196get() {
        return providesGalleryData(this.module);
    }
}
