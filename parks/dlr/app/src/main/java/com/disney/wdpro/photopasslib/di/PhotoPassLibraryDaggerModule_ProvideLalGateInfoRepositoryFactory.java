package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.dto.CBGateInfoScreenDocument;
import com.disney.wdpro.photopasslib.cb.CBLalDAO;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvideLalGateInfoRepositoryFactory implements e<CBPhotoPassDocumentRepository<CBGateInfoScreenDocument>> {
    private final j<CBLalDAO> cbLalDAOProvider;
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvideLalGateInfoRepositoryFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<CBLalDAO> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.cbLalDAOProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvideLalGateInfoRepositoryFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<CBLalDAO> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvideLalGateInfoRepositoryFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static CBPhotoPassDocumentRepository<CBGateInfoScreenDocument> provideLalGateInfoRepository(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, CBLalDAO cBLalDAO) {
        return (CBPhotoPassDocumentRepository) i.e(photoPassLibraryDaggerModule.provideLalGateInfoRepository(cBLalDAO));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CBPhotoPassDocumentRepository<CBGateInfoScreenDocument> m154get() {
        return provideLalGateInfoRepository(this.module, (CBLalDAO) this.cbLalDAOProvider.get());
    }
}
