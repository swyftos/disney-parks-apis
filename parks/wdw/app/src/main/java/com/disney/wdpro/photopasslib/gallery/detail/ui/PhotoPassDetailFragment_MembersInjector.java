package com.disney.wdpro.photopasslib.gallery.detail.ui;

import androidx.lifecycle.u1;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.photopasslib.gallery.detail.ui.manager.PhotoPassServicesAnalyticsManager;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBannerHelper;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes23.dex */
public final class PhotoPassDetailFragment_MembersInjector implements im0.b<PhotoPassDetailFragment> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<PhotoPassBannerHelper> bannerHelperProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<PhotoPassServicesAnalyticsManager> photoPassServicesAnalyticsManagerImplProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<com.disney.wdpro.commons.x> timeProvider;
    private final jm0.j<u1.c> viewModelFactoryProvider;

    private PhotoPassDetailFragment_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<com.disney.wdpro.commons.x> jVar9, jm0.j<u1.c> jVar10, jm0.j<PhotoPassBannerHelper> jVar11, jm0.j<PhotoPassServicesAnalyticsManager> jVar12) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.timeProvider = jVar9;
        this.viewModelFactoryProvider = jVar10;
        this.bannerHelperProvider = jVar11;
        this.photoPassServicesAnalyticsManagerImplProvider = jVar12;
    }

    public static im0.b<PhotoPassDetailFragment> create(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<com.disney.wdpro.commons.x> jVar9, jm0.j<u1.c> jVar10, jm0.j<PhotoPassBannerHelper> jVar11, jm0.j<PhotoPassServicesAnalyticsManager> jVar12) {
        return new PhotoPassDetailFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12);
    }

    public static void injectBannerHelper(PhotoPassDetailFragment photoPassDetailFragment, PhotoPassBannerHelper photoPassBannerHelper) {
        photoPassDetailFragment.bannerHelper = photoPassBannerHelper;
    }

    public static void injectPhotoPassServicesAnalyticsManagerImpl(PhotoPassDetailFragment photoPassDetailFragment, PhotoPassServicesAnalyticsManager photoPassServicesAnalyticsManager) {
        photoPassDetailFragment.photoPassServicesAnalyticsManagerImpl = photoPassServicesAnalyticsManager;
    }

    public static void injectTime(PhotoPassDetailFragment photoPassDetailFragment, com.disney.wdpro.commons.x xVar) {
        photoPassDetailFragment.time = xVar;
    }

    public static void injectViewModelFactory(PhotoPassDetailFragment photoPassDetailFragment, u1.c cVar) {
        photoPassDetailFragment.viewModelFactory = cVar;
    }

    public void injectMembers(PhotoPassDetailFragment photoPassDetailFragment) {
        com.disney.wdpro.commons.g.d(photoPassDetailFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(photoPassDetailFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(photoPassDetailFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(photoPassDetailFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(photoPassDetailFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(photoPassDetailFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(photoPassDetailFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(photoPassDetailFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectTime(photoPassDetailFragment, (com.disney.wdpro.commons.x) this.timeProvider.get());
        injectViewModelFactory(photoPassDetailFragment, (u1.c) this.viewModelFactoryProvider.get());
        injectBannerHelper(photoPassDetailFragment, (PhotoPassBannerHelper) this.bannerHelperProvider.get());
        injectPhotoPassServicesAnalyticsManagerImpl(photoPassDetailFragment, (PhotoPassServicesAnalyticsManager) this.photoPassServicesAnalyticsManagerImplProvider.get());
    }
}
