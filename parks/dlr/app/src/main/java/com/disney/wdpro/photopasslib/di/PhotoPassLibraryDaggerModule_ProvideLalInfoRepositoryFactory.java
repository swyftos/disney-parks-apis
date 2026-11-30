package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.dto.CBInfoScreenDocument;
import com.disney.wdpro.photopasslib.cb.CBLalDAO;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvideLalInfoRepositoryFactory implements e<CBPhotoPassDocumentRepository<CBInfoScreenDocument>> {
    private final j<CBLalDAO> cbLalDAOProvider;
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvideLalInfoRepositoryFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<CBLalDAO> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.cbLalDAOProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvideLalInfoRepositoryFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<CBLalDAO> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvideLalInfoRepositoryFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static CBPhotoPassDocumentRepository<CBInfoScreenDocument> provideLalInfoRepository(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, CBLalDAO cBLalDAO) {
        return (CBPhotoPassDocumentRepository) i.e(photoPassLibraryDaggerModule.provideLalInfoRepository(cBLalDAO));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CBPhotoPassDocumentRepository<CBInfoScreenDocument> m155get() {
        return provideLalInfoRepository(this.module, (CBLalDAO) this.cbLalDAOProvider.get());
    }
}
