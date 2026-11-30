package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.UserInteractor;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.UserInteractorImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvidesUserInteractorFactory implements e<UserInteractor> {
    private final PhotoPassLibraryDaggerModule module;
    private final j<UserInteractorImpl> userInteractorProvider;

    private PhotoPassLibraryDaggerModule_ProvidesUserInteractorFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<UserInteractorImpl> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.userInteractorProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvidesUserInteractorFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<UserInteractorImpl> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvidesUserInteractorFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static UserInteractor providesUserInteractor(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, UserInteractorImpl userInteractorImpl) {
        return (UserInteractor) i.e(photoPassLibraryDaggerModule.providesUserInteractor(userInteractorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UserInteractor m213get() {
        return providesUserInteractor(this.module, (UserInteractorImpl) this.userInteractorProvider.get());
    }
}
