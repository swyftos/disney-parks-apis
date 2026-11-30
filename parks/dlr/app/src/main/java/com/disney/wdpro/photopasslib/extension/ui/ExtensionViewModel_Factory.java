package com.disney.wdpro.photopasslib.extension.ui;

import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.dto.CBExpirationExtensionScreenDocument;
import com.disney.wdpro.photopasslib.extension.manager.ExtensionManager;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ExtensionViewModel_Factory implements tk0.e<ExtensionViewModel> {
    private final tk0.j<CoroutineContext> coroutineCtxProvider;
    private final tk0.j<ExtensionManager> extensionManagerProvider;
    private final tk0.j<CBPhotoPassDocumentRepository<CBExpirationExtensionScreenDocument>> extensionScreenDocumentProvider;

    private ExtensionViewModel_Factory(tk0.j<CBPhotoPassDocumentRepository<CBExpirationExtensionScreenDocument>> jVar, tk0.j<ExtensionManager> jVar2, tk0.j<CoroutineContext> jVar3) {
        this.extensionScreenDocumentProvider = jVar;
        this.extensionManagerProvider = jVar2;
        this.coroutineCtxProvider = jVar3;
    }

    public static ExtensionViewModel_Factory create(tk0.j<CBPhotoPassDocumentRepository<CBExpirationExtensionScreenDocument>> jVar, tk0.j<ExtensionManager> jVar2, tk0.j<CoroutineContext> jVar3) {
        return new ExtensionViewModel_Factory(jVar, jVar2, jVar3);
    }

    public static ExtensionViewModel newInstance(CBPhotoPassDocumentRepository<CBExpirationExtensionScreenDocument> cBPhotoPassDocumentRepository, ExtensionManager extensionManager, CoroutineContext coroutineContext) {
        return new ExtensionViewModel(cBPhotoPassDocumentRepository, extensionManager, coroutineContext);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ExtensionViewModel m219get() {
        return newInstance((CBPhotoPassDocumentRepository) this.extensionScreenDocumentProvider.get(), (ExtensionManager) this.extensionManagerProvider.get(), (CoroutineContext) this.coroutineCtxProvider.get());
    }
}
