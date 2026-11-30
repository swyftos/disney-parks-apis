package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.LocationInteractor;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.LocationInteractorImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes23.dex */
public final class PhotoPassLibraryDaggerModule_ProvidesLocationInteractorFactory implements e<LocationInteractor> {
    private final j<LocationInteractorImpl> locationInteractorProvider;
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvidesLocationInteractorFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<LocationInteractorImpl> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.locationInteractorProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvidesLocationInteractorFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<LocationInteractorImpl> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvidesLocationInteractorFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static LocationInteractor providesLocationInteractor(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, LocationInteractorImpl locationInteractorImpl) {
        return (LocationInteractor) i.e(photoPassLibraryDaggerModule.providesLocationInteractor(locationInteractorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocationInteractor m205get() {
        return providesLocationInteractor(this.module, (LocationInteractorImpl) this.locationInteractorProvider.get());
    }
}
