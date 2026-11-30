package com.disney.wdpro.photopasslib.di;

import android.content.SharedPreferences;
import androidx.lifecycle.r1;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.configuration.PhotoPassServicesConfig;
import com.disney.wdpro.photopass.services.dto.CBPhotopassGalleryScreenDocument;
import com.disney.wdpro.photopasslib.activation.manager.EntitlementManager;
import com.disney.wdpro.photopasslib.gallery.business.PhotoPassGalleryInAppFiltering;
import com.disney.wdpro.photopasslib.gallery.manager.GalleryManager;
import com.disney.wdpro.photopasslib.vpw.manager.AttractionPreviewWallManager;
import com.google.gson.Gson;
import kotlin.coroutines.CoroutineContext;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvideGalleryViewModelFactory implements e<r1> {
    private final j<k> analyticsHelperProvider;
    private final j<AttractionPreviewWallManager> attractionPreviewWallManagerProvider;
    private final j<CBPhotoPassDocumentRepository<CBPhotopassGalleryScreenDocument>> cbPhotopassGalleryRepositoryProvider;
    private final j<CoroutineContext> coroutineContextProvider;
    private final j<EntitlementManager> entitlementManagerProvider;
    private final j<PhotoPassGalleryInAppFiltering> galleryInAppFilteringProvider;
    private final j<GalleryManager> galleryManagerProvider;
    private final j<Gson> gsonProvider;
    private final PhotoPassLibraryDaggerModule module;
    private final j<PhotoPassServicesConfig> servicesConfigProvider;
    private final j<SharedPreferences> sharedPreferencesProvider;

    private PhotoPassLibraryDaggerModule_ProvideGalleryViewModelFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<GalleryManager> jVar, j<PhotoPassGalleryInAppFiltering> jVar2, j<EntitlementManager> jVar3, j<AttractionPreviewWallManager> jVar4, j<PhotoPassServicesConfig> jVar5, j<CoroutineContext> jVar6, j<CBPhotoPassDocumentRepository<CBPhotopassGalleryScreenDocument>> jVar7, j<SharedPreferences> jVar8, j<Gson> jVar9, j<k> jVar10) {
        this.module = photoPassLibraryDaggerModule;
        this.galleryManagerProvider = jVar;
        this.galleryInAppFilteringProvider = jVar2;
        this.entitlementManagerProvider = jVar3;
        this.attractionPreviewWallManagerProvider = jVar4;
        this.servicesConfigProvider = jVar5;
        this.coroutineContextProvider = jVar6;
        this.cbPhotopassGalleryRepositoryProvider = jVar7;
        this.sharedPreferencesProvider = jVar8;
        this.gsonProvider = jVar9;
        this.analyticsHelperProvider = jVar10;
    }

    public static PhotoPassLibraryDaggerModule_ProvideGalleryViewModelFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<GalleryManager> jVar, j<PhotoPassGalleryInAppFiltering> jVar2, j<EntitlementManager> jVar3, j<AttractionPreviewWallManager> jVar4, j<PhotoPassServicesConfig> jVar5, j<CoroutineContext> jVar6, j<CBPhotoPassDocumentRepository<CBPhotopassGalleryScreenDocument>> jVar7, j<SharedPreferences> jVar8, j<Gson> jVar9, j<k> jVar10) {
        return new PhotoPassLibraryDaggerModule_ProvideGalleryViewModelFactory(photoPassLibraryDaggerModule, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static r1 provideGalleryViewModel(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, GalleryManager galleryManager, PhotoPassGalleryInAppFiltering photoPassGalleryInAppFiltering, EntitlementManager entitlementManager, AttractionPreviewWallManager attractionPreviewWallManager, PhotoPassServicesConfig photoPassServicesConfig, CoroutineContext coroutineContext, CBPhotoPassDocumentRepository<CBPhotopassGalleryScreenDocument> cBPhotoPassDocumentRepository, SharedPreferences sharedPreferences, Gson gson, k kVar) {
        return (r1) i.e(photoPassLibraryDaggerModule.provideGalleryViewModel(galleryManager, photoPassGalleryInAppFiltering, entitlementManager, attractionPreviewWallManager, photoPassServicesConfig, coroutineContext, cBPhotoPassDocumentRepository, sharedPreferences, gson, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m150get() {
        return provideGalleryViewModel(this.module, (GalleryManager) this.galleryManagerProvider.get(), (PhotoPassGalleryInAppFiltering) this.galleryInAppFilteringProvider.get(), (EntitlementManager) this.entitlementManagerProvider.get(), (AttractionPreviewWallManager) this.attractionPreviewWallManagerProvider.get(), (PhotoPassServicesConfig) this.servicesConfigProvider.get(), (CoroutineContext) this.coroutineContextProvider.get(), (CBPhotoPassDocumentRepository) this.cbPhotopassGalleryRepositoryProvider.get(), (SharedPreferences) this.sharedPreferencesProvider.get(), (Gson) this.gsonProvider.get(), (k) this.analyticsHelperProvider.get());
    }
}
