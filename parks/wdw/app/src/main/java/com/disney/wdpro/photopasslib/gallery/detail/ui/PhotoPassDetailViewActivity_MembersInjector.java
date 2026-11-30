package com.disney.wdpro.photopasslib.gallery.detail.ui;

import androidx.lifecycle.u1;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.photopasslib.PhotoPassConfig;
import com.disney.wdpro.photopasslib.config.PhotoPassSecretConfig;
import com.disney.wdpro.photopasslib.gallery.ui.GalleryDataHolder;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBannerHelper;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes23.dex */
public final class PhotoPassDetailViewActivity_MembersInjector implements im0.b<PhotoPassDetailViewActivity> {
    private final jm0.j<vm.a> adobeNotificationTrackingHelperProvider;
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<PhotoPassBannerHelper> bannerHelperProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<GalleryDataHolder> galleryDataHolderProvider;
    private final jm0.j<com.disney.wdpro.support.bottombar.i0> navigationBarStrategyProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<PhotoPassConfig> photoPassConfigProvider;
    private final jm0.j<PhotoPassSecretConfig> photoPassSecretConfigProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final jm0.j<com.disney.wdpro.commons.x> timeProvider;
    private final jm0.j<u1.c> viewModelFactoryProvider;

    private PhotoPassDetailViewActivity_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<AuthenticationManager> jVar2, jm0.j<com.disney.wdpro.aligator.c.b> jVar3, jm0.j<com.disney.wdpro.analytics.k> jVar4, jm0.j<com.disney.wdpro.analytics.o> jVar5, jm0.j<vm.a> jVar6, jm0.j<dagger.android.f<Object>> jVar7, jm0.j<Optional<dn.b>> jVar8, jm0.j<dn.c> jVar9, jm0.j<com.disney.wdpro.commons.settings.f> jVar10, jm0.j<com.disney.wdpro.commons.x> jVar11, jm0.j<com.disney.wdpro.support.bottombar.i0> jVar12, jm0.j<u1.c> jVar13, jm0.j<PhotoPassBannerHelper> jVar14, jm0.j<PhotoPassConfig> jVar15, jm0.j<GalleryDataHolder> jVar16, jm0.j<PhotoPassSecretConfig> jVar17) {
        this.busProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.navigationListenerProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
        this.crashHelperProvider = jVar5;
        this.adobeNotificationTrackingHelperProvider = jVar6;
        this.androidInjectorProvider = jVar7;
        this.screenReporterProvider = jVar8;
        this.screenReporterLifecycleObserverProvider = jVar9;
        this.secretConfigProvider = jVar10;
        this.timeProvider = jVar11;
        this.navigationBarStrategyProvider = jVar12;
        this.viewModelFactoryProvider = jVar13;
        this.bannerHelperProvider = jVar14;
        this.photoPassConfigProvider = jVar15;
        this.galleryDataHolderProvider = jVar16;
        this.photoPassSecretConfigProvider = jVar17;
    }

    public static im0.b<PhotoPassDetailViewActivity> create(jm0.j<StickyEventBus> jVar, jm0.j<AuthenticationManager> jVar2, jm0.j<com.disney.wdpro.aligator.c.b> jVar3, jm0.j<com.disney.wdpro.analytics.k> jVar4, jm0.j<com.disney.wdpro.analytics.o> jVar5, jm0.j<vm.a> jVar6, jm0.j<dagger.android.f<Object>> jVar7, jm0.j<Optional<dn.b>> jVar8, jm0.j<dn.c> jVar9, jm0.j<com.disney.wdpro.commons.settings.f> jVar10, jm0.j<com.disney.wdpro.commons.x> jVar11, jm0.j<com.disney.wdpro.support.bottombar.i0> jVar12, jm0.j<u1.c> jVar13, jm0.j<PhotoPassBannerHelper> jVar14, jm0.j<PhotoPassConfig> jVar15, jm0.j<GalleryDataHolder> jVar16, jm0.j<PhotoPassSecretConfig> jVar17) {
        return new PhotoPassDetailViewActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17);
    }

    public static void injectBannerHelper(PhotoPassDetailViewActivity photoPassDetailViewActivity, PhotoPassBannerHelper photoPassBannerHelper) {
        photoPassDetailViewActivity.bannerHelper = photoPassBannerHelper;
    }

    public static void injectGalleryDataHolder(PhotoPassDetailViewActivity photoPassDetailViewActivity, GalleryDataHolder galleryDataHolder) {
        photoPassDetailViewActivity.galleryDataHolder = galleryDataHolder;
    }

    public static void injectPhotoPassConfig(PhotoPassDetailViewActivity photoPassDetailViewActivity, PhotoPassConfig photoPassConfig) {
        photoPassDetailViewActivity.photoPassConfig = photoPassConfig;
    }

    public static void injectPhotoPassSecretConfig(PhotoPassDetailViewActivity photoPassDetailViewActivity, PhotoPassSecretConfig photoPassSecretConfig) {
        photoPassDetailViewActivity.photoPassSecretConfig = photoPassSecretConfig;
    }

    public static void injectViewModelFactory(PhotoPassDetailViewActivity photoPassDetailViewActivity, u1.c cVar) {
        photoPassDetailViewActivity.viewModelFactory = cVar;
    }

    public void injectMembers(PhotoPassDetailViewActivity photoPassDetailViewActivity) {
        com.disney.wdpro.commons.e.e(photoPassDetailViewActivity, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.e.d(photoPassDetailViewActivity, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.e.g(photoPassDetailViewActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.e.b(photoPassDetailViewActivity, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.e.f(photoPassDetailViewActivity, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.e.a(photoPassDetailViewActivity, (vm.a) this.adobeNotificationTrackingHelperProvider.get());
        com.disney.wdpro.commons.e.c(photoPassDetailViewActivity, (dagger.android.f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.e.h(photoPassDetailViewActivity, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.e.i(photoPassDetailViewActivity, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.e.j(photoPassDetailViewActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        com.disney.wdpro.support.activities.g.b(photoPassDetailViewActivity, (com.disney.wdpro.commons.x) this.timeProvider.get());
        com.disney.wdpro.support.activities.g.a(photoPassDetailViewActivity, (com.disney.wdpro.support.bottombar.i0) this.navigationBarStrategyProvider.get());
        injectViewModelFactory(photoPassDetailViewActivity, (u1.c) this.viewModelFactoryProvider.get());
        injectBannerHelper(photoPassDetailViewActivity, (PhotoPassBannerHelper) this.bannerHelperProvider.get());
        injectPhotoPassConfig(photoPassDetailViewActivity, (PhotoPassConfig) this.photoPassConfigProvider.get());
        injectGalleryDataHolder(photoPassDetailViewActivity, (GalleryDataHolder) this.galleryDataHolderProvider.get());
        injectPhotoPassSecretConfig(photoPassDetailViewActivity, (PhotoPassSecretConfig) this.photoPassSecretConfigProvider.get());
    }
}
