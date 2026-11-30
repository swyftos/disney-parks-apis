package com.disney.wdpro.photopasslib.gallery.ui;

import androidx.lifecycle.u1;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.photopasslib.PhotoPassConfig;
import com.disney.wdpro.photopasslib.config.PhotoPassSecretConfig;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes23.dex */
public final class GalleryActivity_MembersInjector implements im0.b<GalleryActivity> {
    private final jm0.j<vm.a> adobeNotificationTrackingHelperProvider;
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider2;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.support.bottombar.i0> navigationBarStrategyProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<PhotoPassConfig> photoPassConfigProvider;
    private final jm0.j<PhotoPassSecretConfig> photoPassSecretConfigProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final jm0.j<com.disney.wdpro.commons.x> timeProvider;
    private final jm0.j<u1.c> viewModelFactoryProvider;

    private GalleryActivity_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<AuthenticationManager> jVar2, jm0.j<com.disney.wdpro.aligator.c.b> jVar3, jm0.j<com.disney.wdpro.analytics.k> jVar4, jm0.j<com.disney.wdpro.analytics.o> jVar5, jm0.j<vm.a> jVar6, jm0.j<dagger.android.f<Object>> jVar7, jm0.j<Optional<dn.b>> jVar8, jm0.j<dn.c> jVar9, jm0.j<com.disney.wdpro.commons.settings.f> jVar10, jm0.j<com.disney.wdpro.commons.x> jVar11, jm0.j<com.disney.wdpro.support.bottombar.i0> jVar12, jm0.j<PhotoPassConfig> jVar13, jm0.j<PhotoPassSecretConfig> jVar14, jm0.j<com.disney.wdpro.analytics.k> jVar15, jm0.j<u1.c> jVar16) {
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
        this.photoPassConfigProvider = jVar13;
        this.photoPassSecretConfigProvider = jVar14;
        this.analyticsHelperProvider2 = jVar15;
        this.viewModelFactoryProvider = jVar16;
    }

    public static im0.b<GalleryActivity> create(jm0.j<StickyEventBus> jVar, jm0.j<AuthenticationManager> jVar2, jm0.j<com.disney.wdpro.aligator.c.b> jVar3, jm0.j<com.disney.wdpro.analytics.k> jVar4, jm0.j<com.disney.wdpro.analytics.o> jVar5, jm0.j<vm.a> jVar6, jm0.j<dagger.android.f<Object>> jVar7, jm0.j<Optional<dn.b>> jVar8, jm0.j<dn.c> jVar9, jm0.j<com.disney.wdpro.commons.settings.f> jVar10, jm0.j<com.disney.wdpro.commons.x> jVar11, jm0.j<com.disney.wdpro.support.bottombar.i0> jVar12, jm0.j<PhotoPassConfig> jVar13, jm0.j<PhotoPassSecretConfig> jVar14, jm0.j<com.disney.wdpro.analytics.k> jVar15, jm0.j<u1.c> jVar16) {
        return new GalleryActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16);
    }

    public static void injectAnalyticsHelper(GalleryActivity galleryActivity, com.disney.wdpro.analytics.k kVar) {
        galleryActivity.analyticsHelper = kVar;
    }

    public static void injectPhotoPassConfig(GalleryActivity galleryActivity, PhotoPassConfig photoPassConfig) {
        galleryActivity.photoPassConfig = photoPassConfig;
    }

    public static void injectPhotoPassSecretConfig(GalleryActivity galleryActivity, PhotoPassSecretConfig photoPassSecretConfig) {
        galleryActivity.photoPassSecretConfig = photoPassSecretConfig;
    }

    public static void injectViewModelFactory(GalleryActivity galleryActivity, u1.c cVar) {
        galleryActivity.viewModelFactory = cVar;
    }

    public void injectMembers(GalleryActivity galleryActivity) {
        com.disney.wdpro.commons.e.e(galleryActivity, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.e.d(galleryActivity, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.e.g(galleryActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.e.b(galleryActivity, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.e.f(galleryActivity, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.e.a(galleryActivity, (vm.a) this.adobeNotificationTrackingHelperProvider.get());
        com.disney.wdpro.commons.e.c(galleryActivity, (dagger.android.f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.e.h(galleryActivity, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.e.i(galleryActivity, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.e.j(galleryActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        com.disney.wdpro.support.activities.e.b(galleryActivity, (com.disney.wdpro.commons.x) this.timeProvider.get());
        com.disney.wdpro.support.activities.e.a(galleryActivity, (com.disney.wdpro.support.bottombar.i0) this.navigationBarStrategyProvider.get());
        injectPhotoPassConfig(galleryActivity, (PhotoPassConfig) this.photoPassConfigProvider.get());
        injectPhotoPassSecretConfig(galleryActivity, (PhotoPassSecretConfig) this.photoPassSecretConfigProvider.get());
        injectAnalyticsHelper(galleryActivity, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider2.get());
        injectViewModelFactory(galleryActivity, (u1.c) this.viewModelFactoryProvider.get());
    }
}
