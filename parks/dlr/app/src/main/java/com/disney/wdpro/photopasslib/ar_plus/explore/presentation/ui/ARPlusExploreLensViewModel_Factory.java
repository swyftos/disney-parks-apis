package com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui;

import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.dto.CBCameraScreenDocument;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.UserInteractor;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ARPlusExploreLensViewModel_Factory implements tk0.e<ARPlusExploreLensViewModel> {
    private final j<com.disney.wdpro.httpclient.authentication.f> authManagerProvider;
    private final j<CBPhotoPassDocumentRepository<CBCameraScreenDocument>> cbCameraScreenProvider;
    private final j<UserInteractor> userInteractorProvider;

    private ARPlusExploreLensViewModel_Factory(j<CBPhotoPassDocumentRepository<CBCameraScreenDocument>> jVar, j<UserInteractor> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3) {
        this.cbCameraScreenProvider = jVar;
        this.userInteractorProvider = jVar2;
        this.authManagerProvider = jVar3;
    }

    public static ARPlusExploreLensViewModel_Factory create(j<CBPhotoPassDocumentRepository<CBCameraScreenDocument>> jVar, j<UserInteractor> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3) {
        return new ARPlusExploreLensViewModel_Factory(jVar, jVar2, jVar3);
    }

    public static ARPlusExploreLensViewModel newInstance(CBPhotoPassDocumentRepository<CBCameraScreenDocument> cBPhotoPassDocumentRepository, UserInteractor userInteractor, com.disney.wdpro.httpclient.authentication.f fVar) {
        return new ARPlusExploreLensViewModel(cBPhotoPassDocumentRepository, userInteractor, fVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ARPlusExploreLensViewModel m7get() {
        return newInstance((CBPhotoPassDocumentRepository) this.cbCameraScreenProvider.get(), (UserInteractor) this.userInteractorProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authManagerProvider.get());
    }
}
