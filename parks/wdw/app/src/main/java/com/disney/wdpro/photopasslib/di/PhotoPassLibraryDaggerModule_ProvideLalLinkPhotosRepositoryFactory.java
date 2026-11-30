package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.dto.CBLinkPhotosScreenDocument;
import com.disney.wdpro.photopasslib.cb.CBLalDAO;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes23.dex */
public final class PhotoPassLibraryDaggerModule_ProvideLalLinkPhotosRepositoryFactory implements e<CBPhotoPassDocumentRepository<CBLinkPhotosScreenDocument>> {
    private final j<CBLalDAO> cbLalDAOProvider;
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvideLalLinkPhotosRepositoryFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<CBLalDAO> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.cbLalDAOProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvideLalLinkPhotosRepositoryFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<CBLalDAO> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvideLalLinkPhotosRepositoryFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static CBPhotoPassDocumentRepository<CBLinkPhotosScreenDocument> provideLalLinkPhotosRepository(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, CBLalDAO cBLalDAO) {
        return (CBPhotoPassDocumentRepository) i.e(photoPassLibraryDaggerModule.provideLalLinkPhotosRepository(cBLalDAO));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CBPhotoPassDocumentRepository<CBLinkPhotosScreenDocument> m156get() {
        return provideLalLinkPhotosRepository(this.module, (CBLalDAO) this.cbLalDAOProvider.get());
    }
}
