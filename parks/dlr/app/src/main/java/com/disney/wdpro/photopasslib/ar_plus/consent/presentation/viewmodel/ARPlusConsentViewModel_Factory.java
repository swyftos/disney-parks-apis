package com.disney.wdpro.photopasslib.ar_plus.consent.presentation.viewmodel;

import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.dto.arplus.CBARPlusConsentScreenDocument;
import com.disney.wdpro.photopasslib.ar_plus.consent.presentation.data.repository.ARPlusBipaConsentManager;
import kotlin.coroutines.CoroutineContext;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ARPlusConsentViewModel_Factory implements e<ARPlusConsentViewModel> {
    private final j<CBPhotoPassDocumentRepository<CBARPlusConsentScreenDocument>> cbConsentScreenProvider;
    private final j<ARPlusBipaConsentManager> consentManagerProvider;
    private final j<CoroutineContext> coroutineContextProvider;

    private ARPlusConsentViewModel_Factory(j<CoroutineContext> jVar, j<ARPlusBipaConsentManager> jVar2, j<CBPhotoPassDocumentRepository<CBARPlusConsentScreenDocument>> jVar3) {
        this.coroutineContextProvider = jVar;
        this.consentManagerProvider = jVar2;
        this.cbConsentScreenProvider = jVar3;
    }

    public static ARPlusConsentViewModel_Factory create(j<CoroutineContext> jVar, j<ARPlusBipaConsentManager> jVar2, j<CBPhotoPassDocumentRepository<CBARPlusConsentScreenDocument>> jVar3) {
        return new ARPlusConsentViewModel_Factory(jVar, jVar2, jVar3);
    }

    public static ARPlusConsentViewModel newInstance(CoroutineContext coroutineContext, ARPlusBipaConsentManager aRPlusBipaConsentManager, CBPhotoPassDocumentRepository<CBARPlusConsentScreenDocument> cBPhotoPassDocumentRepository) {
        return new ARPlusConsentViewModel(coroutineContext, aRPlusBipaConsentManager, cBPhotoPassDocumentRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ARPlusConsentViewModel m5get() {
        return newInstance((CoroutineContext) this.coroutineContextProvider.get(), (ARPlusBipaConsentManager) this.consentManagerProvider.get(), (CBPhotoPassDocumentRepository) this.cbConsentScreenProvider.get());
    }
}
