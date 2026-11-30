package com.disney.wdpro.photopasslib.gallery.ui.missingphotos;

import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.dto.CBPhotopassGalleryScreenDocument;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassMissingPhotosHelpViewModel_Factory implements e<PhotoPassMissingPhotosHelpViewModel> {
    private final j<CBPhotoPassDocumentRepository<CBPhotopassGalleryScreenDocument>> galleryMissingScreenDocumentProvider;

    private PhotoPassMissingPhotosHelpViewModel_Factory(j<CBPhotoPassDocumentRepository<CBPhotopassGalleryScreenDocument>> jVar) {
        this.galleryMissingScreenDocumentProvider = jVar;
    }

    public static PhotoPassMissingPhotosHelpViewModel_Factory create(j<CBPhotoPassDocumentRepository<CBPhotopassGalleryScreenDocument>> jVar) {
        return new PhotoPassMissingPhotosHelpViewModel_Factory(jVar);
    }

    public static PhotoPassMissingPhotosHelpViewModel newInstance(CBPhotoPassDocumentRepository<CBPhotopassGalleryScreenDocument> cBPhotoPassDocumentRepository) {
        return new PhotoPassMissingPhotosHelpViewModel(cBPhotoPassDocumentRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PhotoPassMissingPhotosHelpViewModel m397get() {
        return newInstance((CBPhotoPassDocumentRepository) this.galleryMissingScreenDocumentProvider.get());
    }
}
