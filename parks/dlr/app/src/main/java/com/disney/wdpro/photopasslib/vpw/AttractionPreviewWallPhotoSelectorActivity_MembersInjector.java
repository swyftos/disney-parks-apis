package com.disney.wdpro.photopasslib.vpw;

import androidx.lifecycle.u1;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class AttractionPreviewWallPhotoSelectorActivity_MembersInjector implements sk0.b<AttractionPreviewWallPhotoSelectorActivity> {
    private final tk0.j<cm.a> adobeNotificationTrackingHelperProvider;
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<i0> navigationBarStrategyProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final tk0.j<com.disney.wdpro.commons.x> timeProvider;
    private final tk0.j<u1.c> viewModelFactoryProvider;

    private AttractionPreviewWallPhotoSelectorActivity_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<com.disney.wdpro.aligator.c.b> jVar3, tk0.j<com.disney.wdpro.analytics.k> jVar4, tk0.j<com.disney.wdpro.analytics.o> jVar5, tk0.j<cm.a> jVar6, tk0.j<dagger.android.f<Object>> jVar7, tk0.j<Optional<km.b>> jVar8, tk0.j<km.c> jVar9, tk0.j<com.disney.wdpro.commons.settings.f> jVar10, tk0.j<com.disney.wdpro.commons.x> jVar11, tk0.j<i0> jVar12, tk0.j<u1.c> jVar13) {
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
    }

    public static sk0.b<AttractionPreviewWallPhotoSelectorActivity> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<com.disney.wdpro.aligator.c.b> jVar3, tk0.j<com.disney.wdpro.analytics.k> jVar4, tk0.j<com.disney.wdpro.analytics.o> jVar5, tk0.j<cm.a> jVar6, tk0.j<dagger.android.f<Object>> jVar7, tk0.j<Optional<km.b>> jVar8, tk0.j<km.c> jVar9, tk0.j<com.disney.wdpro.commons.settings.f> jVar10, tk0.j<com.disney.wdpro.commons.x> jVar11, tk0.j<i0> jVar12, tk0.j<u1.c> jVar13) {
        return new AttractionPreviewWallPhotoSelectorActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static void injectViewModelFactory(AttractionPreviewWallPhotoSelectorActivity attractionPreviewWallPhotoSelectorActivity, u1.c cVar) {
        attractionPreviewWallPhotoSelectorActivity.viewModelFactory = cVar;
    }

    public void injectMembers(AttractionPreviewWallPhotoSelectorActivity attractionPreviewWallPhotoSelectorActivity) {
        com.disney.wdpro.commons.e.e(attractionPreviewWallPhotoSelectorActivity, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.e.d(attractionPreviewWallPhotoSelectorActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.e.g(attractionPreviewWallPhotoSelectorActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.e.b(attractionPreviewWallPhotoSelectorActivity, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.e.f(attractionPreviewWallPhotoSelectorActivity, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.e.a(attractionPreviewWallPhotoSelectorActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        com.disney.wdpro.commons.e.c(attractionPreviewWallPhotoSelectorActivity, (dagger.android.f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.e.h(attractionPreviewWallPhotoSelectorActivity, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.e.i(attractionPreviewWallPhotoSelectorActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.e.j(attractionPreviewWallPhotoSelectorActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        com.disney.wdpro.support.activities.g.b(attractionPreviewWallPhotoSelectorActivity, (com.disney.wdpro.commons.x) this.timeProvider.get());
        com.disney.wdpro.support.activities.g.a(attractionPreviewWallPhotoSelectorActivity, (i0) this.navigationBarStrategyProvider.get());
        injectViewModelFactory(attractionPreviewWallPhotoSelectorActivity, (u1.c) this.viewModelFactoryProvider.get());
    }
}
