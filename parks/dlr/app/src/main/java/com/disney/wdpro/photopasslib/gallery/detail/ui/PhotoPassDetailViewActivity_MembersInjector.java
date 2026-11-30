package com.disney.wdpro.photopasslib.gallery.detail.ui;

import androidx.lifecycle.u1;
import com.disney.wdpro.photopasslib.PhotoPassConfig;
import com.disney.wdpro.photopasslib.config.PhotoPassSecretConfig;
import com.disney.wdpro.photopasslib.gallery.ui.GalleryDataHolder;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBannerHelper;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassDetailViewActivity_MembersInjector implements sk0.b<PhotoPassDetailViewActivity> {
    private final tk0.j<cm.a> adobeNotificationTrackingHelperProvider;
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<PhotoPassBannerHelper> bannerHelperProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<GalleryDataHolder> galleryDataHolderProvider;
    private final tk0.j<com.disney.wdpro.support.bottombar.i0> navigationBarStrategyProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<PhotoPassConfig> photoPassConfigProvider;
    private final tk0.j<PhotoPassSecretConfig> photoPassSecretConfigProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final tk0.j<com.disney.wdpro.commons.x> timeProvider;
    private final tk0.j<u1.c> viewModelFactoryProvider;

    private PhotoPassDetailViewActivity_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<com.disney.wdpro.aligator.c.b> jVar3, tk0.j<com.disney.wdpro.analytics.k> jVar4, tk0.j<com.disney.wdpro.analytics.o> jVar5, tk0.j<cm.a> jVar6, tk0.j<dagger.android.f<Object>> jVar7, tk0.j<Optional<km.b>> jVar8, tk0.j<km.c> jVar9, tk0.j<com.disney.wdpro.commons.settings.f> jVar10, tk0.j<com.disney.wdpro.commons.x> jVar11, tk0.j<com.disney.wdpro.support.bottombar.i0> jVar12, tk0.j<u1.c> jVar13, tk0.j<PhotoPassBannerHelper> jVar14, tk0.j<PhotoPassConfig> jVar15, tk0.j<GalleryDataHolder> jVar16, tk0.j<PhotoPassSecretConfig> jVar17) {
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

    public static sk0.b<PhotoPassDetailViewActivity> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<com.disney.wdpro.aligator.c.b> jVar3, tk0.j<com.disney.wdpro.analytics.k> jVar4, tk0.j<com.disney.wdpro.analytics.o> jVar5, tk0.j<cm.a> jVar6, tk0.j<dagger.android.f<Object>> jVar7, tk0.j<Optional<km.b>> jVar8, tk0.j<km.c> jVar9, tk0.j<com.disney.wdpro.commons.settings.f> jVar10, tk0.j<com.disney.wdpro.commons.x> jVar11, tk0.j<com.disney.wdpro.support.bottombar.i0> jVar12, tk0.j<u1.c> jVar13, tk0.j<PhotoPassBannerHelper> jVar14, tk0.j<PhotoPassConfig> jVar15, tk0.j<GalleryDataHolder> jVar16, tk0.j<PhotoPassSecretConfig> jVar17) {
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
        com.disney.wdpro.commons.e.d(photoPassDetailViewActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.e.g(photoPassDetailViewActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.e.b(photoPassDetailViewActivity, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.e.f(photoPassDetailViewActivity, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.e.a(photoPassDetailViewActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        com.disney.wdpro.commons.e.c(photoPassDetailViewActivity, (dagger.android.f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.e.h(photoPassDetailViewActivity, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.e.i(photoPassDetailViewActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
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
