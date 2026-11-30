package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopass.services.configuration.PhotoPassEnvironment;
import com.disney.wdpro.photopass.services.configuration.PhotoPassURLProvider;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvidePhotoPassURLFactory implements e<PhotoPassURLProvider> {
    private final PhotoPassLibraryDaggerModule module;
    private final j<PhotoPassEnvironment> photoPassEnvironmentProvider;

    private PhotoPassLibraryDaggerModule_ProvidePhotoPassURLFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<PhotoPassEnvironment> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.photoPassEnvironmentProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvidePhotoPassURLFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<PhotoPassEnvironment> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvidePhotoPassURLFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static PhotoPassURLProvider providePhotoPassURL(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, PhotoPassEnvironment photoPassEnvironment) {
        return (PhotoPassURLProvider) i.e(photoPassLibraryDaggerModule.providePhotoPassURL(photoPassEnvironment));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PhotoPassURLProvider m166get() {
        return providePhotoPassURL(this.module, (PhotoPassEnvironment) this.photoPassEnvironmentProvider.get());
    }
}
