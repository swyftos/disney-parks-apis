package com.disney.wdpro.photopass_plus.di;

import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.dto.CBPhotopassProductsScreen;
import com.disney.wdpro.photopass_plus.cb.CBPhotopassCommerceDAO;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class PhotoPassCommerceLibraryDaggerModule_ProvidePhotoPassCommerceRepositoryFactory implements e<CBPhotoPassDocumentRepository<CBPhotopassProductsScreen>> {
    private final j<CBPhotopassCommerceDAO> cbPhotopassCommerceDAOProvider;
    private final PhotoPassCommerceLibraryDaggerModule module;

    private PhotoPassCommerceLibraryDaggerModule_ProvidePhotoPassCommerceRepositoryFactory(PhotoPassCommerceLibraryDaggerModule photoPassCommerceLibraryDaggerModule, j<CBPhotopassCommerceDAO> jVar) {
        this.module = photoPassCommerceLibraryDaggerModule;
        this.cbPhotopassCommerceDAOProvider = jVar;
    }

    public static PhotoPassCommerceLibraryDaggerModule_ProvidePhotoPassCommerceRepositoryFactory create(PhotoPassCommerceLibraryDaggerModule photoPassCommerceLibraryDaggerModule, j<CBPhotopassCommerceDAO> jVar) {
        return new PhotoPassCommerceLibraryDaggerModule_ProvidePhotoPassCommerceRepositoryFactory(photoPassCommerceLibraryDaggerModule, jVar);
    }

    public static CBPhotoPassDocumentRepository<CBPhotopassProductsScreen> providePhotoPassCommerceRepository(PhotoPassCommerceLibraryDaggerModule photoPassCommerceLibraryDaggerModule, CBPhotopassCommerceDAO cBPhotopassCommerceDAO) {
        return (CBPhotoPassDocumentRepository) i.e(photoPassCommerceLibraryDaggerModule.providePhotoPassCommerceRepository(cBPhotopassCommerceDAO));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CBPhotoPassDocumentRepository<CBPhotopassProductsScreen> m32get() {
        return providePhotoPassCommerceRepository(this.module, (CBPhotopassCommerceDAO) this.cbPhotopassCommerceDAOProvider.get());
    }
}
