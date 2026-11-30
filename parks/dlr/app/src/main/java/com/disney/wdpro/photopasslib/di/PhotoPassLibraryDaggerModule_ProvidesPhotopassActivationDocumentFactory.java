package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.dto.CBActivationDocument;
import com.disney.wdpro.photopasslib.cb.CBPhotopassDAO;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvidesPhotopassActivationDocumentFactory implements e<CBPhotoPassDocumentRepository<CBActivationDocument>> {
    private final j<CBPhotopassDAO> cbPhotopassDAOProvider;
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvidesPhotopassActivationDocumentFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<CBPhotopassDAO> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.cbPhotopassDAOProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvidesPhotopassActivationDocumentFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<CBPhotopassDAO> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvidesPhotopassActivationDocumentFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static CBPhotoPassDocumentRepository<CBActivationDocument> providesPhotopassActivationDocument(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, CBPhotopassDAO cBPhotopassDAO) {
        return (CBPhotoPassDocumentRepository) i.e(photoPassLibraryDaggerModule.providesPhotopassActivationDocument(cBPhotopassDAO));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CBPhotoPassDocumentRepository<CBActivationDocument> m208get() {
        return providesPhotopassActivationDocument(this.module, (CBPhotopassDAO) this.cbPhotopassDAOProvider.get());
    }
}
