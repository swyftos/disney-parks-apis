package com.disney.wdpro.photopasslib.di;

import androidx.lifecycle.r1;
import com.disney.wdpro.photopasslib.ar_plus.consent.presentation.viewmodel.ARPlusConsentViewModel;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvideARPlusConsentViewModelFactory implements e<r1> {
    private final j<ARPlusConsentViewModel> arPlusConsentViewModelProvider;
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvideARPlusConsentViewModelFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<ARPlusConsentViewModel> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.arPlusConsentViewModelProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvideARPlusConsentViewModelFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<ARPlusConsentViewModel> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvideARPlusConsentViewModelFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static r1 provideARPlusConsentViewModel(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, ARPlusConsentViewModel aRPlusConsentViewModel) {
        return (r1) i.e(photoPassLibraryDaggerModule.provideARPlusConsentViewModel(aRPlusConsentViewModel));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m137get() {
        return provideARPlusConsentViewModel(this.module, (ARPlusConsentViewModel) this.arPlusConsentViewModelProvider.get());
    }
}
