package com.disney.wdpro.photopasslib.activation.manager;

import com.disney.wdpro.photopass.services.apiclient.EntitlementApiClient;
import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.dto.CBActivationDocument;
import com.disney.wdpro.photopasslib.gallery.ui.GalleryDataHolder;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class EntitlementManagerImpl_Factory implements e<EntitlementManagerImpl> {
    private final j<CBPhotoPassDocumentRepository<CBActivationDocument>> activationDocumentProvider;
    private final j<EntitlementApiClient> entitlementApiClientProvider;
    private final j<GalleryDataHolder> galleryDataHolderProvider;

    private EntitlementManagerImpl_Factory(j<EntitlementApiClient> jVar, j<GalleryDataHolder> jVar2, j<CBPhotoPassDocumentRepository<CBActivationDocument>> jVar3) {
        this.entitlementApiClientProvider = jVar;
        this.galleryDataHolderProvider = jVar2;
        this.activationDocumentProvider = jVar3;
    }

    public static EntitlementManagerImpl_Factory create(j<EntitlementApiClient> jVar, j<GalleryDataHolder> jVar2, j<CBPhotoPassDocumentRepository<CBActivationDocument>> jVar3) {
        return new EntitlementManagerImpl_Factory(jVar, jVar2, jVar3);
    }

    public static EntitlementManagerImpl newInstance(EntitlementApiClient entitlementApiClient, GalleryDataHolder galleryDataHolder, CBPhotoPassDocumentRepository<CBActivationDocument> cBPhotoPassDocumentRepository) {
        return new EntitlementManagerImpl(entitlementApiClient, galleryDataHolder, cBPhotoPassDocumentRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EntitlementManagerImpl m1get() {
        return newInstance((EntitlementApiClient) this.entitlementApiClientProvider.get(), (GalleryDataHolder) this.galleryDataHolderProvider.get(), (CBPhotoPassDocumentRepository) this.activationDocumentProvider.get());
    }
}
