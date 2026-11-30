package com.disney.wdpro.photopasslib.vpw;

import androidx.lifecycle.u1;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBannerHelper;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class AttractionPreviewWallFragment_MembersInjector implements sk0.b<AttractionPreviewWallFragment> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<PhotoPassBannerHelper> bannerHelperProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<u1.c> viewModelFactoryProvider;

    private AttractionPreviewWallFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<u1.c> jVar9, tk0.j<PhotoPassBannerHelper> jVar10) {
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

    public static sk0.b<AttractionPreviewWallFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<u1.c> jVar9, tk0.j<PhotoPassBannerHelper> jVar10) {
        return new AttractionPreviewWallFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static void injectBannerHelper(AttractionPreviewWallFragment attractionPreviewWallFragment, PhotoPassBannerHelper photoPassBannerHelper) {
        attractionPreviewWallFragment.bannerHelper = photoPassBannerHelper;
    }

    public static void injectViewModelFactory(AttractionPreviewWallFragment attractionPreviewWallFragment, u1.c cVar) {
        attractionPreviewWallFragment.viewModelFactory = cVar;
    }

    public void injectMembers(AttractionPreviewWallFragment attractionPreviewWallFragment) {
        com.disney.wdpro.commons.g.d(attractionPreviewWallFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(attractionPreviewWallFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(attractionPreviewWallFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(attractionPreviewWallFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(attractionPreviewWallFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(attractionPreviewWallFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(attractionPreviewWallFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(attractionPreviewWallFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectViewModelFactory(attractionPreviewWallFragment, (u1.c) this.viewModelFactoryProvider.get());
        injectBannerHelper(attractionPreviewWallFragment, (PhotoPassBannerHelper) this.bannerHelperProvider.get());
    }
}
