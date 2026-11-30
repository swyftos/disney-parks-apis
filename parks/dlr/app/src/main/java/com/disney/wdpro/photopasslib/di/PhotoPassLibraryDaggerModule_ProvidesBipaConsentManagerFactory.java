package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.ar_plus.consent.presentation.data.repository.ARPlusBipaConsentManager;
import com.disney.wdpro.photopasslib.ar_plus.consent.presentation.data.repository.ARPlusBipaConsentManagerImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvidesBipaConsentManagerFactory implements e<ARPlusBipaConsentManager> {
    private final j<ARPlusBipaConsentManagerImpl> arPlusBipaConsentManagerProvider;
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvidesBipaConsentManagerFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<ARPlusBipaConsentManagerImpl> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.arPlusBipaConsentManagerProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvidesBipaConsentManagerFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<ARPlusBipaConsentManagerImpl> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvidesBipaConsentManagerFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static ARPlusBipaConsentManager providesBipaConsentManager(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, ARPlusBipaConsentManagerImpl aRPlusBipaConsentManagerImpl) {
        return (ARPlusBipaConsentManager) i.e(photoPassLibraryDaggerModule.providesBipaConsentManager(aRPlusBipaConsentManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ARPlusBipaConsentManager m183get() {
        return providesBipaConsentManager(this.module, (ARPlusBipaConsentManagerImpl) this.arPlusBipaConsentManagerProvider.get());
    }
}
