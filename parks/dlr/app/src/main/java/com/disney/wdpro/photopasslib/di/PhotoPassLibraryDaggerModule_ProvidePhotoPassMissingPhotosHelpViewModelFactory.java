package com.disney.wdpro.photopasslib.di;

import androidx.lifecycle.r1;
import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.dto.CBPhotopassGalleryScreenDocument;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvidePhotoPassMissingPhotosHelpViewModelFactory implements e<r1> {
    private final j<CBPhotoPassDocumentRepository<CBPhotopassGalleryScreenDocument>> cbPhotopassGalleryRepositoryProvider;
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvidePhotoPassMissingPhotosHelpViewModelFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<CBPhotoPassDocumentRepository<CBPhotopassGalleryScreenDocument>> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.cbPhotopassGalleryRepositoryProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvidePhotoPassMissingPhotosHelpViewModelFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<CBPhotoPassDocumentRepository<CBPhotopassGalleryScreenDocument>> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvidePhotoPassMissingPhotosHelpViewModelFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static r1 providePhotoPassMissingPhotosHelpViewModel(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, CBPhotoPassDocumentRepository<CBPhotopassGalleryScreenDocument> cBPhotoPassDocumentRepository) {
        return (r1) i.e(photoPassLibraryDaggerModule.providePhotoPassMissingPhotosHelpViewModel(cBPhotoPassDocumentRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m164get() {
        return providePhotoPassMissingPhotosHelpViewModel(this.module, (CBPhotoPassDocumentRepository) this.cbPhotopassGalleryRepositoryProvider.get());
    }
}
