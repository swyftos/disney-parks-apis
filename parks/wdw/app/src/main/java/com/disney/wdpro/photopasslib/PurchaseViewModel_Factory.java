package com.disney.wdpro.photopasslib;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.configuration.PhotoPassServicesConfig;
import com.disney.wdpro.photopass.services.dto.CBPurchaseScreenDocument;
import com.disney.wdpro.photopasslib.repository.LexVASManager;
import jm0.e;
import jm0.j;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes23.dex */
public final class PurchaseViewModel_Factory implements e<PurchaseViewModel> {
    private final j<CoroutineContext> coroutineContextLegacyProvider;
    private final j<LexVASManager> lexVasManagerProvider;
    private final j<AuthenticationManager> oauthManagerProvider;
    private final j<PhotoPassServicesConfig> photoPassServicesConfigProvider;
    private final j<CBPhotoPassDocumentRepository<CBPurchaseScreenDocument>> purchaseDocumentProvider;

    private PurchaseViewModel_Factory(j<CoroutineContext> jVar, j<LexVASManager> jVar2, j<AuthenticationManager> jVar3, j<CBPhotoPassDocumentRepository<CBPurchaseScreenDocument>> jVar4, j<PhotoPassServicesConfig> jVar5) {
        this.coroutineContextLegacyProvider = jVar;
        this.lexVasManagerProvider = jVar2;
        this.oauthManagerProvider = jVar3;
        this.purchaseDocumentProvider = jVar4;
        this.photoPassServicesConfigProvider = jVar5;
    }

    public static PurchaseViewModel_Factory create(j<CoroutineContext> jVar, j<LexVASManager> jVar2, j<AuthenticationManager> jVar3, j<CBPhotoPassDocumentRepository<CBPurchaseScreenDocument>> jVar4, j<PhotoPassServicesConfig> jVar5) {
        return new PurchaseViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static PurchaseViewModel newInstance(CoroutineContext coroutineContext, LexVASManager lexVASManager, AuthenticationManager authenticationManager, CBPhotoPassDocumentRepository<CBPurchaseScreenDocument> cBPhotoPassDocumentRepository, PhotoPassServicesConfig photoPassServicesConfig) {
        return new PurchaseViewModel(coroutineContext, lexVASManager, authenticationManager, cBPhotoPassDocumentRepository, photoPassServicesConfig);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PurchaseViewModel m0get() {
        return newInstance((CoroutineContext) this.coroutineContextLegacyProvider.get(), (LexVASManager) this.lexVasManagerProvider.get(), (AuthenticationManager) this.oauthManagerProvider.get(), (CBPhotoPassDocumentRepository) this.purchaseDocumentProvider.get(), (PhotoPassServicesConfig) this.photoPassServicesConfigProvider.get());
    }
}
