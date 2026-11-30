package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.linking.PhotopassLinkingValidator;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvideResortValidatorFactory implements e<y70.d> {
    private final PhotoPassLibraryDaggerModule module;
    private final j<PhotopassLinkingValidator> photopassLinkingValidatorProvider;

    private PhotoPassLibraryDaggerModule_ProvideResortValidatorFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<PhotopassLinkingValidator> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.photopassLinkingValidatorProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvideResortValidatorFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<PhotopassLinkingValidator> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvideResortValidatorFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static y70.d provideResortValidator(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, PhotopassLinkingValidator photopassLinkingValidator) {
        return (y70.d) i.e(photoPassLibraryDaggerModule.provideResortValidator(photopassLinkingValidator));
    }

    public y70.d get() {
        return provideResortValidator(this.module, (PhotopassLinkingValidator) this.photopassLinkingValidatorProvider.get());
    }
}
