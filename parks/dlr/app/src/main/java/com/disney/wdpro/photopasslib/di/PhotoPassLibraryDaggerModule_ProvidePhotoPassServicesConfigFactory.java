package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopass.services.configuration.PhotoPassServicesConfig;
import com.disney.wdpro.photopasslib.PhotoPassConfig;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvidePhotoPassServicesConfigFactory implements e<PhotoPassServicesConfig> {
    private final PhotoPassLibraryDaggerModule module;
    private final j<PhotoPassConfig> photoPassConfigProvider;

    private PhotoPassLibraryDaggerModule_ProvidePhotoPassServicesConfigFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<PhotoPassConfig> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.photoPassConfigProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvidePhotoPassServicesConfigFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<PhotoPassConfig> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvidePhotoPassServicesConfigFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static PhotoPassServicesConfig providePhotoPassServicesConfig(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, PhotoPassConfig photoPassConfig) {
        return (PhotoPassServicesConfig) i.e(photoPassLibraryDaggerModule.providePhotoPassServicesConfig(photoPassConfig));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PhotoPassServicesConfig m165get() {
        return providePhotoPassServicesConfig(this.module, (PhotoPassConfig) this.photoPassConfigProvider.get());
    }
}
