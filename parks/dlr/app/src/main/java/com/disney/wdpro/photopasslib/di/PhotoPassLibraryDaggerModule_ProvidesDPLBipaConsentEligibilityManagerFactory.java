package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.ar_plus.consent.presentation.data.repository.DPLBipaConsentEligibilityManager;
import com.disney.wdpro.photopasslib.ar_plus.consent.presentation.data.repository.DPLBipaConsentEligibilityManagerImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvidesDPLBipaConsentEligibilityManagerFactory implements e<DPLBipaConsentEligibilityManager> {
    private final j<DPLBipaConsentEligibilityManagerImpl> dplBipaConsentEligibilityManagerImplProvider;
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvidesDPLBipaConsentEligibilityManagerFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<DPLBipaConsentEligibilityManagerImpl> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.dplBipaConsentEligibilityManagerImplProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvidesDPLBipaConsentEligibilityManagerFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<DPLBipaConsentEligibilityManagerImpl> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvidesDPLBipaConsentEligibilityManagerFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static DPLBipaConsentEligibilityManager providesDPLBipaConsentEligibilityManager(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, DPLBipaConsentEligibilityManagerImpl dPLBipaConsentEligibilityManagerImpl) {
        return (DPLBipaConsentEligibilityManager) i.e(photoPassLibraryDaggerModule.providesDPLBipaConsentEligibilityManager(dPLBipaConsentEligibilityManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DPLBipaConsentEligibilityManager m187get() {
        return providesDPLBipaConsentEligibilityManager(this.module, (DPLBipaConsentEligibilityManagerImpl) this.dplBipaConsentEligibilityManagerImplProvider.get());
    }
}
