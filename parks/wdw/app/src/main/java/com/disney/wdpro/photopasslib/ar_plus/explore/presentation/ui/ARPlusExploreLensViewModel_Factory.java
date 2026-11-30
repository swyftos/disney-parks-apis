package com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.dto.CBCameraScreenDocument;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.UserInteractor;
import jm0.j;

/* JADX INFO: loaded from: classes23.dex */
public final class ARPlusExploreLensViewModel_Factory implements jm0.e<ARPlusExploreLensViewModel> {
    private final j<AuthenticationManager> authManagerProvider;
    private final j<CBPhotoPassDocumentRepository<CBCameraScreenDocument>> cbCameraScreenProvider;
    private final j<UserInteractor> userInteractorProvider;

    private ARPlusExploreLensViewModel_Factory(j<CBPhotoPassDocumentRepository<CBCameraScreenDocument>> jVar, j<UserInteractor> jVar2, j<AuthenticationManager> jVar3) {
        this.cbCameraScreenProvider = jVar;
        this.userInteractorProvider = jVar2;
        this.authManagerProvider = jVar3;
    }

    public static ARPlusExploreLensViewModel_Factory create(j<CBPhotoPassDocumentRepository<CBCameraScreenDocument>> jVar, j<UserInteractor> jVar2, j<AuthenticationManager> jVar3) {
        return new ARPlusExploreLensViewModel_Factory(jVar, jVar2, jVar3);
    }

    public static ARPlusExploreLensViewModel newInstance(CBPhotoPassDocumentRepository<CBCameraScreenDocument> cBPhotoPassDocumentRepository, UserInteractor userInteractor, AuthenticationManager authenticationManager) {
        return new ARPlusExploreLensViewModel(cBPhotoPassDocumentRepository, userInteractor, authenticationManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ARPlusExploreLensViewModel m7get() {
        return newInstance((CBPhotoPassDocumentRepository) this.cbCameraScreenProvider.get(), (UserInteractor) this.userInteractorProvider.get(), (AuthenticationManager) this.authManagerProvider.get());
    }
}
