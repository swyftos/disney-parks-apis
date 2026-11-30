package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository;

import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.dto.CBCameraScreenDocument;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ARPlusLensInfoManagerImpl_Factory implements e<ARPlusLensInfoManagerImpl> {
    private final j<CBPhotoPassDocumentRepository<CBCameraScreenDocument>> cbCameraScreenProvider;

    private ARPlusLensInfoManagerImpl_Factory(j<CBPhotoPassDocumentRepository<CBCameraScreenDocument>> jVar) {
        this.cbCameraScreenProvider = jVar;
    }

    public static ARPlusLensInfoManagerImpl_Factory create(j<CBPhotoPassDocumentRepository<CBCameraScreenDocument>> jVar) {
        return new ARPlusLensInfoManagerImpl_Factory(jVar);
    }

    public static ARPlusLensInfoManagerImpl newInstance(CBPhotoPassDocumentRepository<CBCameraScreenDocument> cBPhotoPassDocumentRepository) {
        return new ARPlusLensInfoManagerImpl(cBPhotoPassDocumentRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ARPlusLensInfoManagerImpl m11get() {
        return newInstance((CBPhotoPassDocumentRepository) this.cbCameraScreenProvider.get());
    }
}
