package com.disney.wdpro.photopasslib.di;

import androidx.lifecycle.r1;
import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.dto.CBActivationDocument;
import com.disney.wdpro.photopasslib.activation.manager.EntitlementManager;
import kotlin.coroutines.CoroutineContext;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvideActivationViewModelFactory implements e<r1> {
    private final j<CBPhotoPassDocumentRepository<CBActivationDocument>> activationDocumentProvider;
    private final j<CoroutineContext> coroutineContextProvider;
    private final j<EntitlementManager> entitlementManagerProvider;
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvideActivationViewModelFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<EntitlementManager> jVar, j<CBPhotoPassDocumentRepository<CBActivationDocument>> jVar2, j<CoroutineContext> jVar3) {
        this.module = photoPassLibraryDaggerModule;
        this.entitlementManagerProvider = jVar;
        this.activationDocumentProvider = jVar2;
        this.coroutineContextProvider = jVar3;
    }

    public static PhotoPassLibraryDaggerModule_ProvideActivationViewModelFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<EntitlementManager> jVar, j<CBPhotoPassDocumentRepository<CBActivationDocument>> jVar2, j<CoroutineContext> jVar3) {
        return new PhotoPassLibraryDaggerModule_ProvideActivationViewModelFactory(photoPassLibraryDaggerModule, jVar, jVar2, jVar3);
    }

    public static r1 provideActivationViewModel(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, EntitlementManager entitlementManager, CBPhotoPassDocumentRepository<CBActivationDocument> cBPhotoPassDocumentRepository, CoroutineContext coroutineContext) {
        return (r1) i.e(photoPassLibraryDaggerModule.provideActivationViewModel(entitlementManager, cBPhotoPassDocumentRepository, coroutineContext));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m139get() {
        return provideActivationViewModel(this.module, (EntitlementManager) this.entitlementManagerProvider.get(), (CBPhotoPassDocumentRepository) this.activationDocumentProvider.get(), (CoroutineContext) this.coroutineContextProvider.get());
    }
}
