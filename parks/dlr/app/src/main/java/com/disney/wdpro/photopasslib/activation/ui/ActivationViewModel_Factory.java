package com.disney.wdpro.photopasslib.activation.ui;

import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.dto.CBActivationDocument;
import com.disney.wdpro.photopasslib.activation.manager.EntitlementManager;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ActivationViewModel_Factory implements tk0.e<ActivationViewModel> {
    private final tk0.j<CBPhotoPassDocumentRepository<CBActivationDocument>> activationDocumentProvider;
    private final tk0.j<CoroutineContext> coroutineContextProvider;
    private final tk0.j<EntitlementManager> entitlementManagerProvider;

    private ActivationViewModel_Factory(tk0.j<EntitlementManager> jVar, tk0.j<CBPhotoPassDocumentRepository<CBActivationDocument>> jVar2, tk0.j<CoroutineContext> jVar3) {
        this.entitlementManagerProvider = jVar;
        this.activationDocumentProvider = jVar2;
        this.coroutineContextProvider = jVar3;
    }

    public static ActivationViewModel_Factory create(tk0.j<EntitlementManager> jVar, tk0.j<CBPhotoPassDocumentRepository<CBActivationDocument>> jVar2, tk0.j<CoroutineContext> jVar3) {
        return new ActivationViewModel_Factory(jVar, jVar2, jVar3);
    }

    public static ActivationViewModel newInstance(EntitlementManager entitlementManager, CBPhotoPassDocumentRepository<CBActivationDocument> cBPhotoPassDocumentRepository, CoroutineContext coroutineContext) {
        return new ActivationViewModel(entitlementManager, cBPhotoPassDocumentRepository, coroutineContext);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ActivationViewModel m2get() {
        return newInstance((EntitlementManager) this.entitlementManagerProvider.get(), (CBPhotoPassDocumentRepository) this.activationDocumentProvider.get(), (CoroutineContext) this.coroutineContextProvider.get());
    }
}
