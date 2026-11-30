package com.disney.wdpro.photopasslib.gallery.detail.ui;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.configuration.PhotoPassServicesConfig;
import com.disney.wdpro.photopass.services.dto.CBPhotopassGalleryScreenDocument;
import com.disney.wdpro.photopasslib.activation.manager.EntitlementManager;
import com.disney.wdpro.photopasslib.gallery.manager.GalleryManager;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class DetailActivityViewModel_Factory implements tk0.e<DetailActivityViewModel> {
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<CoroutineContext> coroutineContextProvider;
    private final tk0.j<EntitlementManager> entitlementManagerProvider;
    private final tk0.j<GalleryManager> galleryManagerProvider;
    private final tk0.j<CBPhotoPassDocumentRepository<CBPhotopassGalleryScreenDocument>> galleryScreenDocumentProvider;
    private final tk0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final tk0.j<PhotoPassServicesConfig> servicesConfigProvider;

    private DetailActivityViewModel_Factory(tk0.j<GalleryManager> jVar, tk0.j<EntitlementManager> jVar2, tk0.j<PhotoPassServicesConfig> jVar3, tk0.j<CoroutineContext> jVar4, tk0.j<RemoteConfiguration> jVar5, tk0.j<com.disney.wdpro.commons.utils.a> jVar6, tk0.j<CBPhotoPassDocumentRepository<CBPhotopassGalleryScreenDocument>> jVar7) {
        this.galleryManagerProvider = jVar;
        this.entitlementManagerProvider = jVar2;
        this.servicesConfigProvider = jVar3;
        this.coroutineContextProvider = jVar4;
        this.remoteConfigurationProvider = jVar5;
        this.appVersionUtilsProvider = jVar6;
        this.galleryScreenDocumentProvider = jVar7;
    }

    public static DetailActivityViewModel_Factory create(tk0.j<GalleryManager> jVar, tk0.j<EntitlementManager> jVar2, tk0.j<PhotoPassServicesConfig> jVar3, tk0.j<CoroutineContext> jVar4, tk0.j<RemoteConfiguration> jVar5, tk0.j<com.disney.wdpro.commons.utils.a> jVar6, tk0.j<CBPhotoPassDocumentRepository<CBPhotopassGalleryScreenDocument>> jVar7) {
        return new DetailActivityViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static DetailActivityViewModel newInstance(GalleryManager galleryManager, EntitlementManager entitlementManager, PhotoPassServicesConfig photoPassServicesConfig, CoroutineContext coroutineContext, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, CBPhotoPassDocumentRepository<CBPhotopassGalleryScreenDocument> cBPhotoPassDocumentRepository) {
        return new DetailActivityViewModel(galleryManager, entitlementManager, photoPassServicesConfig, coroutineContext, remoteConfiguration, aVar, cBPhotoPassDocumentRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DetailActivityViewModel m225get() {
        return newInstance((GalleryManager) this.galleryManagerProvider.get(), (EntitlementManager) this.entitlementManagerProvider.get(), (PhotoPassServicesConfig) this.servicesConfigProvider.get(), (CoroutineContext) this.coroutineContextProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (CBPhotoPassDocumentRepository) this.galleryScreenDocumentProvider.get());
    }
}
