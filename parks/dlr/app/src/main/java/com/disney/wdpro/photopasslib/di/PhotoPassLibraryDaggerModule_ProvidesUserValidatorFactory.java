package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.UserValidator;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.UserValidatorImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvidesUserValidatorFactory implements e<UserValidator> {
    private final PhotoPassLibraryDaggerModule module;
    private final j<UserValidatorImpl> userValidatorProvider;

    private PhotoPassLibraryDaggerModule_ProvidesUserValidatorFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<UserValidatorImpl> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.userValidatorProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvidesUserValidatorFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<UserValidatorImpl> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvidesUserValidatorFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static UserValidator providesUserValidator(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, UserValidatorImpl userValidatorImpl) {
        return (UserValidator) i.e(photoPassLibraryDaggerModule.providesUserValidator(userValidatorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UserValidator m214get() {
        return providesUserValidator(this.module, (UserValidatorImpl) this.userValidatorProvider.get());
    }
}
