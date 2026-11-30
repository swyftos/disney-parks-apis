package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.dto.CBLalMemoryPreviewScreenDocument;
import com.disney.wdpro.photopasslib.cb.CBLalDAO;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvideLalMemoryPreviewRepositoryFactory implements e<CBPhotoPassDocumentRepository<CBLalMemoryPreviewScreenDocument>> {
    private final j<CBLalDAO> cbLalDAOProvider;
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvideLalMemoryPreviewRepositoryFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<CBLalDAO> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.cbLalDAOProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvideLalMemoryPreviewRepositoryFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<CBLalDAO> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvideLalMemoryPreviewRepositoryFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static CBPhotoPassDocumentRepository<CBLalMemoryPreviewScreenDocument> provideLalMemoryPreviewRepository(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, CBLalDAO cBLalDAO) {
        return (CBPhotoPassDocumentRepository) i.e(photoPassLibraryDaggerModule.provideLalMemoryPreviewRepository(cBLalDAO));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CBPhotoPassDocumentRepository<CBLalMemoryPreviewScreenDocument> m157get() {
        return provideLalMemoryPreviewRepository(this.module, (CBLalDAO) this.cbLalDAOProvider.get());
    }
}
