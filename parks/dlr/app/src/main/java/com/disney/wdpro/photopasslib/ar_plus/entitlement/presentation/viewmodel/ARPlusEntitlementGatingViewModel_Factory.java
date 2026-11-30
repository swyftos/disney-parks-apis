package com.disney.wdpro.photopasslib.ar_plus.entitlement.presentation.viewmodel;

import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.dto.CBCameraScreenDocument;
import kotlin.coroutines.CoroutineContext;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ARPlusEntitlementGatingViewModel_Factory implements e<ARPlusEntitlementGatingViewModel> {
    private final j<CBPhotoPassDocumentRepository<CBCameraScreenDocument>> cbCameraScreenProvider;
    private final j<CoroutineContext> coroutineContextProvider;

    private ARPlusEntitlementGatingViewModel_Factory(j<CoroutineContext> jVar, j<CBPhotoPassDocumentRepository<CBCameraScreenDocument>> jVar2) {
        this.coroutineContextProvider = jVar;
        this.cbCameraScreenProvider = jVar2;
    }

    public static ARPlusEntitlementGatingViewModel_Factory create(j<CoroutineContext> jVar, j<CBPhotoPassDocumentRepository<CBCameraScreenDocument>> jVar2) {
        return new ARPlusEntitlementGatingViewModel_Factory(jVar, jVar2);
    }

    public static ARPlusEntitlementGatingViewModel newInstance(CoroutineContext coroutineContext, CBPhotoPassDocumentRepository<CBCameraScreenDocument> cBPhotoPassDocumentRepository) {
        return new ARPlusEntitlementGatingViewModel(coroutineContext, cBPhotoPassDocumentRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ARPlusEntitlementGatingViewModel m6get() {
        return newInstance((CoroutineContext) this.coroutineContextProvider.get(), (CBPhotoPassDocumentRepository) this.cbCameraScreenProvider.get());
    }
}
