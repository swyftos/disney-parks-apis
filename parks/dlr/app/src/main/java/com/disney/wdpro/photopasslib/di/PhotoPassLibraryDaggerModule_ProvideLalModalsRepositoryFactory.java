package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.dto.CBLalModalsDocument;
import com.disney.wdpro.photopasslib.cb.CBLalDAO;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvideLalModalsRepositoryFactory implements e<CBPhotoPassDocumentRepository<CBLalModalsDocument>> {
    private final j<CBLalDAO> cbLalDAOProvider;
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvideLalModalsRepositoryFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<CBLalDAO> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.cbLalDAOProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvideLalModalsRepositoryFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<CBLalDAO> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvideLalModalsRepositoryFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static CBPhotoPassDocumentRepository<CBLalModalsDocument> provideLalModalsRepository(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, CBLalDAO cBLalDAO) {
        return (CBPhotoPassDocumentRepository) i.e(photoPassLibraryDaggerModule.provideLalModalsRepository(cBLalDAO));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CBPhotoPassDocumentRepository<CBLalModalsDocument> m158get() {
        return provideLalModalsRepository(this.module, (CBLalDAO) this.cbLalDAOProvider.get());
    }
}
