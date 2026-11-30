package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.linking.PhotopassLinkingValidator;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes23.dex */
public final class PhotoPassLibraryDaggerModule_ProvideResortValidatorFactory implements e<y80.d> {
    private final PhotoPassLibraryDaggerModule module;
    private final j<PhotopassLinkingValidator> photopassLinkingValidatorProvider;

    private PhotoPassLibraryDaggerModule_ProvideResortValidatorFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<PhotopassLinkingValidator> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.photopassLinkingValidatorProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvideResortValidatorFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<PhotopassLinkingValidator> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvideResortValidatorFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static y80.d provideResortValidator(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, PhotopassLinkingValidator photopassLinkingValidator) {
        return (y80.d) i.e(photoPassLibraryDaggerModule.provideResortValidator(photopassLinkingValidator));
    }

    public y80.d get() {
        return provideResortValidator(this.module, (PhotopassLinkingValidator) this.photopassLinkingValidatorProvider.get());
    }
}
