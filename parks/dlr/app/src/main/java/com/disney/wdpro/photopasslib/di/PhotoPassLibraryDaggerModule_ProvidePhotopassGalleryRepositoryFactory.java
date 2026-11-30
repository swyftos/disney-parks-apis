package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.dto.CBPhotopassGalleryScreenDocument;
import com.disney.wdpro.photopasslib.cb.CBPhotopassDAO;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvidePhotopassGalleryRepositoryFactory implements e<CBPhotoPassDocumentRepository<CBPhotopassGalleryScreenDocument>> {
    private final j<CBPhotopassDAO> cbPhotopassDAOProvider;
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvidePhotopassGalleryRepositoryFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<CBPhotopassDAO> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.cbPhotopassDAOProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvidePhotopassGalleryRepositoryFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<CBPhotopassDAO> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvidePhotopassGalleryRepositoryFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static CBPhotoPassDocumentRepository<CBPhotopassGalleryScreenDocument> providePhotopassGalleryRepository(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, CBPhotopassDAO cBPhotopassDAO) {
        return (CBPhotoPassDocumentRepository) i.e(photoPassLibraryDaggerModule.providePhotopassGalleryRepository(cBPhotopassDAO));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CBPhotoPassDocumentRepository<CBPhotopassGalleryScreenDocument> m168get() {
        return providePhotopassGalleryRepository(this.module, (CBPhotopassDAO) this.cbPhotopassDAOProvider.get());
    }
}
