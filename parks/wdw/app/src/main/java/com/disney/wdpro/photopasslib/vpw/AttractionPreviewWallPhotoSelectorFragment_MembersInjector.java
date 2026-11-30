package com.disney.wdpro.photopasslib.vpw;

import androidx.lifecycle.u1;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBannerHelper;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes23.dex */
public final class AttractionPreviewWallPhotoSelectorFragment_MembersInjector implements im0.b<AttractionPreviewWallPhotoSelectorFragment> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<PhotoPassBannerHelper> bannerHelperProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<u1.c> viewModelFactoryProvider;

    private AttractionPreviewWallPhotoSelectorFragment_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<u1.c> jVar9, jm0.j<PhotoPassBannerHelper> jVar10) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.viewModelFactoryProvider = jVar9;
        this.bannerHelperProvider = jVar10;
    }

    public static im0.b<AttractionPreviewWallPhotoSelectorFragment> create(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<u1.c> jVar9, jm0.j<PhotoPassBannerHelper> jVar10) {
        return new AttractionPreviewWallPhotoSelectorFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static void injectBannerHelper(AttractionPreviewWallPhotoSelectorFragment attractionPreviewWallPhotoSelectorFragment, PhotoPassBannerHelper photoPassBannerHelper) {
        attractionPreviewWallPhotoSelectorFragment.bannerHelper = photoPassBannerHelper;
    }

    public static void injectViewModelFactory(AttractionPreviewWallPhotoSelectorFragment attractionPreviewWallPhotoSelectorFragment, u1.c cVar) {
        attractionPreviewWallPhotoSelectorFragment.viewModelFactory = cVar;
    }

    public void injectMembers(AttractionPreviewWallPhotoSelectorFragment attractionPreviewWallPhotoSelectorFragment) {
        com.disney.wdpro.commons.g.d(attractionPreviewWallPhotoSelectorFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(attractionPreviewWallPhotoSelectorFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(attractionPreviewWallPhotoSelectorFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(attractionPreviewWallPhotoSelectorFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(attractionPreviewWallPhotoSelectorFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(attractionPreviewWallPhotoSelectorFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(attractionPreviewWallPhotoSelectorFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(attractionPreviewWallPhotoSelectorFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectViewModelFactory(attractionPreviewWallPhotoSelectorFragment, (u1.c) this.viewModelFactoryProvider.get());
        injectBannerHelper(attractionPreviewWallPhotoSelectorFragment, (PhotoPassBannerHelper) this.bannerHelperProvider.get());
    }
}
