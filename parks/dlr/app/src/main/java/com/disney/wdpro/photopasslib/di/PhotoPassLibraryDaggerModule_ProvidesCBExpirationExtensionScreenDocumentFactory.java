package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.dto.CBExpirationExtensionScreenDocument;
import com.disney.wdpro.photopasslib.cb.CBExpirationExtensionDAO;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvidesCBExpirationExtensionScreenDocumentFactory implements e<CBPhotoPassDocumentRepository<CBExpirationExtensionScreenDocument>> {
    private final j<CBExpirationExtensionDAO> cbExpirationExtensionDAOProvider;
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvidesCBExpirationExtensionScreenDocumentFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<CBExpirationExtensionDAO> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.cbExpirationExtensionDAOProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvidesCBExpirationExtensionScreenDocumentFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<CBExpirationExtensionDAO> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvidesCBExpirationExtensionScreenDocumentFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static CBPhotoPassDocumentRepository<CBExpirationExtensionScreenDocument> providesCBExpirationExtensionScreenDocument(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, CBExpirationExtensionDAO cBExpirationExtensionDAO) {
        return (CBPhotoPassDocumentRepository) i.e(photoPassLibraryDaggerModule.providesCBExpirationExtensionScreenDocument(cBExpirationExtensionDAO));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CBPhotoPassDocumentRepository<CBExpirationExtensionScreenDocument> m186get() {
        return providesCBExpirationExtensionScreenDocument(this.module, (CBExpirationExtensionDAO) this.cbExpirationExtensionDAOProvider.get());
    }
}
