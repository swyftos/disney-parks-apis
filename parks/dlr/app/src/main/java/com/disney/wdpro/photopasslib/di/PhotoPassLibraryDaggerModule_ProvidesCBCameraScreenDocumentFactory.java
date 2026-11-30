package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.dto.CBCameraScreenDocument;
import com.disney.wdpro.photopasslib.cb.CBARPlusDAO;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvidesCBCameraScreenDocumentFactory implements e<CBPhotoPassDocumentRepository<CBCameraScreenDocument>> {
    private final j<CBARPlusDAO> cbARPlusDAOProvider;
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvidesCBCameraScreenDocumentFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<CBARPlusDAO> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.cbARPlusDAOProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvidesCBCameraScreenDocumentFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<CBARPlusDAO> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvidesCBCameraScreenDocumentFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static CBPhotoPassDocumentRepository<CBCameraScreenDocument> providesCBCameraScreenDocument(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, CBARPlusDAO cBARPlusDAO) {
        return (CBPhotoPassDocumentRepository) i.e(photoPassLibraryDaggerModule.providesCBCameraScreenDocument(cBARPlusDAO));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CBPhotoPassDocumentRepository<CBCameraScreenDocument> m184get() {
        return providesCBCameraScreenDocument(this.module, (CBARPlusDAO) this.cbARPlusDAOProvider.get());
    }
}
