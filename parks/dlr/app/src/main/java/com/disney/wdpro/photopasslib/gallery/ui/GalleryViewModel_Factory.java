package com.disney.wdpro.photopasslib.gallery.ui;

import android.content.SharedPreferences;
import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.configuration.PhotoPassServicesConfig;
import com.disney.wdpro.photopass.services.dto.CBPhotopassGalleryScreenDocument;
import com.disney.wdpro.photopasslib.activation.manager.EntitlementManager;
import com.disney.wdpro.photopasslib.gallery.business.PhotoPassGalleryInAppFiltering;
import com.disney.wdpro.photopasslib.gallery.manager.GalleryManager;
import com.disney.wdpro.photopasslib.vpw.manager.AttractionPreviewWallManager;
import com.google.gson.Gson;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class GalleryViewModel_Factory implements tk0.e<GalleryViewModel> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<AttractionPreviewWallManager> attractionPreviewWallManagerProvider;
    private final tk0.j<CoroutineContext> coroutineContextProvider;
    private final tk0.j<EntitlementManager> entitlementManagerProvider;
    private final tk0.j<PhotoPassGalleryInAppFiltering> galleryInAppFilteringProvider;
    private final tk0.j<GalleryManager> galleryManagerProvider;
    private final tk0.j<CBPhotoPassDocumentRepository<CBPhotopassGalleryScreenDocument>> galleryScreenDocumentProvider;
    private final tk0.j<Gson> gsonProvider;
    private final tk0.j<PhotoPassServicesConfig> servicesConfigProvider;
    private final tk0.j<SharedPreferences> sharedPrefsProvider;

    private GalleryViewModel_Factory(tk0.j<GalleryManager> jVar, tk0.j<PhotoPassGalleryInAppFiltering> jVar2, tk0.j<EntitlementManager> jVar3, tk0.j<AttractionPreviewWallManager> jVar4, tk0.j<PhotoPassServicesConfig> jVar5, tk0.j<CoroutineContext> jVar6, tk0.j<CBPhotoPassDocumentRepository<CBPhotopassGalleryScreenDocument>> jVar7, tk0.j<SharedPreferences> jVar8, tk0.j<Gson> jVar9, tk0.j<com.disney.wdpro.analytics.k> jVar10) {
        this.galleryManagerProvider = jVar;
        this.galleryInAppFilteringProvider = jVar2;
        this.entitlementManagerProvider = jVar3;
        this.attractionPreviewWallManagerProvider = jVar4;
        this.servicesConfigProvider = jVar5;
        this.coroutineContextProvider = jVar6;
        this.galleryScreenDocumentProvider = jVar7;
        this.sharedPrefsProvider = jVar8;
        this.gsonProvider = jVar9;
        this.analyticsHelperProvider = jVar10;
    }

    public static GalleryViewModel_Factory create(tk0.j<GalleryManager> jVar, tk0.j<PhotoPassGalleryInAppFiltering> jVar2, tk0.j<EntitlementManager> jVar3, tk0.j<AttractionPreviewWallManager> jVar4, tk0.j<PhotoPassServicesConfig> jVar5, tk0.j<CoroutineContext> jVar6, tk0.j<CBPhotoPassDocumentRepository<CBPhotopassGalleryScreenDocument>> jVar7, tk0.j<SharedPreferences> jVar8, tk0.j<Gson> jVar9, tk0.j<com.disney.wdpro.analytics.k> jVar10) {
        return new GalleryViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static GalleryViewModel newInstance(GalleryManager galleryManager, PhotoPassGalleryInAppFiltering photoPassGalleryInAppFiltering, EntitlementManager entitlementManager, AttractionPreviewWallManager attractionPreviewWallManager, PhotoPassServicesConfig photoPassServicesConfig, CoroutineContext coroutineContext, CBPhotoPassDocumentRepository<CBPhotopassGalleryScreenDocument> cBPhotoPassDocumentRepository, SharedPreferences sharedPreferences, Gson gson, com.disney.wdpro.analytics.k kVar) {
        return new GalleryViewModel(galleryManager, photoPassGalleryInAppFiltering, entitlementManager, attractionPreviewWallManager, photoPassServicesConfig, coroutineContext, cBPhotoPassDocumentRepository, sharedPreferences, gson, kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GalleryViewModel m308get() {
        return newInstance((GalleryManager) this.galleryManagerProvider.get(), (PhotoPassGalleryInAppFiltering) this.galleryInAppFilteringProvider.get(), (EntitlementManager) this.entitlementManagerProvider.get(), (AttractionPreviewWallManager) this.attractionPreviewWallManagerProvider.get(), (PhotoPassServicesConfig) this.servicesConfigProvider.get(), (CoroutineContext) this.coroutineContextProvider.get(), (CBPhotoPassDocumentRepository) this.galleryScreenDocumentProvider.get(), (SharedPreferences) this.sharedPrefsProvider.get(), (Gson) this.gsonProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
    }
}
