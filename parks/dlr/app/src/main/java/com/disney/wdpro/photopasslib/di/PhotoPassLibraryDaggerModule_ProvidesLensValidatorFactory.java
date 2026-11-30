package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.LensValidator;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.LensValidatorImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvidesLensValidatorFactory implements e<LensValidator> {
    private final j<LensValidatorImpl> lensValidatorProvider;
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvidesLensValidatorFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<LensValidatorImpl> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.lensValidatorProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvidesLensValidatorFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<LensValidatorImpl> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvidesLensValidatorFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static LensValidator providesLensValidator(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, LensValidatorImpl lensValidatorImpl) {
        return (LensValidator) i.e(photoPassLibraryDaggerModule.providesLensValidator(lensValidatorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LensValidator m201get() {
        return providesLensValidator(this.module, (LensValidatorImpl) this.lensValidatorProvider.get());
    }
}
