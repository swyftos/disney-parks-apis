package com.disney.wdpro.photopasslib.di;

import androidx.lifecycle.r1;
import com.disney.wdpro.photopasslib.PurchaseViewModel;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvidePurchaseViewModelFactory implements e<r1> {
    private final PhotoPassLibraryDaggerModule module;
    private final j<PurchaseViewModel> purchaseViewModelProvider;

    private PhotoPassLibraryDaggerModule_ProvidePurchaseViewModelFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<PurchaseViewModel> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.purchaseViewModelProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvidePurchaseViewModelFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<PurchaseViewModel> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvidePurchaseViewModelFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static r1 providePurchaseViewModel(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, PurchaseViewModel purchaseViewModel) {
        return (r1) i.e(photoPassLibraryDaggerModule.providePurchaseViewModel(purchaseViewModel));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m170get() {
        return providePurchaseViewModel(this.module, (PurchaseViewModel) this.purchaseViewModelProvider.get());
    }
}
