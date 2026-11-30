package com.disney.wdpro.photopasslib.activation.ui;

import androidx.lifecycle.u1;
import com.disney.wdpro.photopasslib.PhotoPassConfig;
import com.disney.wdpro.photopasslib.gallery.ui.GalleryDataHolder;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBannerHelper;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class EntitlementActivationActivity_MembersInjector implements sk0.b<EntitlementActivationActivity> {
    private final tk0.j<cm.a> adobeNotificationTrackingHelperProvider;
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.commons.x> appTimeZoneProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<PhotoPassBannerHelper> bannerHelperProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<GalleryDataHolder> galleryDataHolderProvider;
    private final tk0.j<i0> navigationBarStrategyProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<PhotoPassConfig> photoPassConfigProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final tk0.j<com.disney.wdpro.commons.x> timeProvider;
    private final tk0.j<u1.c> viewModelFactoryProvider;

    private EntitlementActivationActivity_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<com.disney.wdpro.aligator.c.b> jVar3, tk0.j<com.disney.wdpro.analytics.k> jVar4, tk0.j<com.disney.wdpro.analytics.o> jVar5, tk0.j<cm.a> jVar6, tk0.j<dagger.android.f<Object>> jVar7, tk0.j<Optional<km.b>> jVar8, tk0.j<km.c> jVar9, tk0.j<com.disney.wdpro.commons.settings.f> jVar10, tk0.j<com.disney.wdpro.commons.x> jVar11, tk0.j<i0> jVar12, tk0.j<u1.c> jVar13, tk0.j<GalleryDataHolder> jVar14, tk0.j<com.disney.wdpro.commons.x> jVar15, tk0.j<PhotoPassBannerHelper> jVar16, tk0.j<PhotoPassConfig> jVar17) {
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
        this.galleryDataHolderProvider = jVar14;
        this.appTimeZoneProvider = jVar15;
        this.bannerHelperProvider = jVar16;
        this.photoPassConfigProvider = jVar17;
    }

    public static sk0.b<EntitlementActivationActivity> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<com.disney.wdpro.aligator.c.b> jVar3, tk0.j<com.disney.wdpro.analytics.k> jVar4, tk0.j<com.disney.wdpro.analytics.o> jVar5, tk0.j<cm.a> jVar6, tk0.j<dagger.android.f<Object>> jVar7, tk0.j<Optional<km.b>> jVar8, tk0.j<km.c> jVar9, tk0.j<com.disney.wdpro.commons.settings.f> jVar10, tk0.j<com.disney.wdpro.commons.x> jVar11, tk0.j<i0> jVar12, tk0.j<u1.c> jVar13, tk0.j<GalleryDataHolder> jVar14, tk0.j<com.disney.wdpro.commons.x> jVar15, tk0.j<PhotoPassBannerHelper> jVar16, tk0.j<PhotoPassConfig> jVar17) {
        return new EntitlementActivationActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17);
    }

    public static void injectAppTimeZone(EntitlementActivationActivity entitlementActivationActivity, com.disney.wdpro.commons.x xVar) {
        entitlementActivationActivity.appTimeZone = xVar;
    }

    public static void injectBannerHelper(EntitlementActivationActivity entitlementActivationActivity, PhotoPassBannerHelper photoPassBannerHelper) {
        entitlementActivationActivity.bannerHelper = photoPassBannerHelper;
    }

    public static void injectGalleryDataHolder(EntitlementActivationActivity entitlementActivationActivity, GalleryDataHolder galleryDataHolder) {
        entitlementActivationActivity.galleryDataHolder = galleryDataHolder;
    }

    public static void injectPhotoPassConfig(EntitlementActivationActivity entitlementActivationActivity, PhotoPassConfig photoPassConfig) {
        entitlementActivationActivity.photoPassConfig = photoPassConfig;
    }

    public static void injectViewModelFactory(EntitlementActivationActivity entitlementActivationActivity, u1.c cVar) {
        entitlementActivationActivity.viewModelFactory = cVar;
    }

    public void injectMembers(EntitlementActivationActivity entitlementActivationActivity) {
        com.disney.wdpro.commons.e.e(entitlementActivationActivity, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.e.d(entitlementActivationActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.e.g(entitlementActivationActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.e.b(entitlementActivationActivity, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.e.f(entitlementActivationActivity, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.e.a(entitlementActivationActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        com.disney.wdpro.commons.e.c(entitlementActivationActivity, (dagger.android.f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.e.h(entitlementActivationActivity, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.e.i(entitlementActivationActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.e.j(entitlementActivationActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        com.disney.wdpro.support.activities.e.b(entitlementActivationActivity, (com.disney.wdpro.commons.x) this.timeProvider.get());
        com.disney.wdpro.support.activities.e.a(entitlementActivationActivity, (i0) this.navigationBarStrategyProvider.get());
        injectViewModelFactory(entitlementActivationActivity, (u1.c) this.viewModelFactoryProvider.get());
        injectGalleryDataHolder(entitlementActivationActivity, (GalleryDataHolder) this.galleryDataHolderProvider.get());
        injectAppTimeZone(entitlementActivationActivity, (com.disney.wdpro.commons.x) this.appTimeZoneProvider.get());
        injectBannerHelper(entitlementActivationActivity, (PhotoPassBannerHelper) this.bannerHelperProvider.get());
        injectPhotoPassConfig(entitlementActivationActivity, (PhotoPassConfig) this.photoPassConfigProvider.get());
    }
}
