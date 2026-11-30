package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.dto.arplus.CBARPlusConsentScreenDocument;
import com.disney.wdpro.photopasslib.cb.CBARPlusDAO;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvidesCBConsentScreenDocumentFactory implements e<CBPhotoPassDocumentRepository<CBARPlusConsentScreenDocument>> {
    private final j<CBARPlusDAO> cbARPlusDAOProvider;
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvidesCBConsentScreenDocumentFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<CBARPlusDAO> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.cbARPlusDAOProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvidesCBConsentScreenDocumentFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<CBARPlusDAO> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvidesCBConsentScreenDocumentFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static CBPhotoPassDocumentRepository<CBARPlusConsentScreenDocument> providesCBConsentScreenDocument(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, CBARPlusDAO cBARPlusDAO) {
        return (CBPhotoPassDocumentRepository) i.e(photoPassLibraryDaggerModule.providesCBConsentScreenDocument(cBARPlusDAO));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CBPhotoPassDocumentRepository<CBARPlusConsentScreenDocument> m185get() {
        return providesCBConsentScreenDocument(this.module, (CBARPlusDAO) this.cbARPlusDAOProvider.get());
    }
}
