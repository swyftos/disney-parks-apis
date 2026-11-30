package com.disney.wdpro.photopasslib.di;

import androidx.lifecycle.r1;
import com.disney.wdpro.photopasslib.ar_plus.entitlement.presentation.viewmodel.ARPlusEntitlementGatingViewModel;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvideARPlusEntitlementGatingViewModelFactory implements e<r1> {
    private final PhotoPassLibraryDaggerModule module;
    private final j<ARPlusEntitlementGatingViewModel> viewModelProvider;

    private PhotoPassLibraryDaggerModule_ProvideARPlusEntitlementGatingViewModelFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<ARPlusEntitlementGatingViewModel> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.viewModelProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvideARPlusEntitlementGatingViewModelFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<ARPlusEntitlementGatingViewModel> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvideARPlusEntitlementGatingViewModelFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static r1 provideARPlusEntitlementGatingViewModel(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, ARPlusEntitlementGatingViewModel aRPlusEntitlementGatingViewModel) {
        return (r1) i.e(photoPassLibraryDaggerModule.provideARPlusEntitlementGatingViewModel(aRPlusEntitlementGatingViewModel));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m138get() {
        return provideARPlusEntitlementGatingViewModel(this.module, (ARPlusEntitlementGatingViewModel) this.viewModelProvider.get());
    }
}
