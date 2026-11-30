package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation;

import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.dto.CBCameraScreenDocument;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ARPlusLocationServicesManager;
import kotlin.coroutines.CoroutineContext;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class LocationInteractorImpl_Factory implements e<LocationInteractorImpl> {
    private final j<ARPlusLocationServicesManager> arPlusLocationServicesManagerProvider;
    private final j<CBPhotoPassDocumentRepository<CBCameraScreenDocument>> cbCameraScreenProvider;
    private final j<CoroutineContext> coroutineContextProvider;
    private final j<UserInteractor> userInteractorProvider;

    private LocationInteractorImpl_Factory(j<CBPhotoPassDocumentRepository<CBCameraScreenDocument>> jVar, j<ARPlusLocationServicesManager> jVar2, j<CoroutineContext> jVar3, j<UserInteractor> jVar4) {
        this.cbCameraScreenProvider = jVar;
        this.arPlusLocationServicesManagerProvider = jVar2;
        this.coroutineContextProvider = jVar3;
        this.userInteractorProvider = jVar4;
    }

    public static LocationInteractorImpl_Factory create(j<CBPhotoPassDocumentRepository<CBCameraScreenDocument>> jVar, j<ARPlusLocationServicesManager> jVar2, j<CoroutineContext> jVar3, j<UserInteractor> jVar4) {
        return new LocationInteractorImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static LocationInteractorImpl newInstance(CBPhotoPassDocumentRepository<CBCameraScreenDocument> cBPhotoPassDocumentRepository, ARPlusLocationServicesManager aRPlusLocationServicesManager, CoroutineContext coroutineContext, UserInteractor userInteractor) {
        return new LocationInteractorImpl(cBPhotoPassDocumentRepository, aRPlusLocationServicesManager, coroutineContext, userInteractor);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocationInteractorImpl m13get() {
        return newInstance((CBPhotoPassDocumentRepository) this.cbCameraScreenProvider.get(), (ARPlusLocationServicesManager) this.arPlusLocationServicesManagerProvider.get(), (CoroutineContext) this.coroutineContextProvider.get(), (UserInteractor) this.userInteractorProvider.get());
    }
}
