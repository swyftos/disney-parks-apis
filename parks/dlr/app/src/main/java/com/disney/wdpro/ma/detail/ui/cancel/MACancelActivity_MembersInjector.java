package com.disney.wdpro.ma.detail.ui.cancel;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import com.disney.wdpro.ma.detail.ui.cancel.choose_party.itinerary.ItineraryCacheHelper;
import com.disney.wdpro.ma.support.core.common.MANavigationIconFactory;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class MACancelActivity_MembersInjector implements sk0.b<MACancelActivity> {
    private final j<cm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<ItineraryCacheApiClient> itineraryCacheApiClientProvider;
    private final j<ItineraryCacheHelper> itineraryCacheHelperProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<MANavigationIconFactory> navigationIconFactoryProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;

    private MACancelActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<MANavigationIconFactory> jVar13, j<ItineraryCacheHelper> jVar14, j<ItineraryCacheApiClient> jVar15) {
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
        this.navigationIconFactoryProvider = jVar13;
        this.itineraryCacheHelperProvider = jVar14;
        this.itineraryCacheApiClientProvider = jVar15;
    }

    public static sk0.b<MACancelActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<MANavigationIconFactory> jVar13, j<ItineraryCacheHelper> jVar14, j<ItineraryCacheApiClient> jVar15) {
        return new MACancelActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15);
    }

    public static void injectItineraryCacheApiClient(MACancelActivity mACancelActivity, ItineraryCacheApiClient itineraryCacheApiClient) {
        mACancelActivity.itineraryCacheApiClient = itineraryCacheApiClient;
    }

    public static void injectItineraryCacheHelper(MACancelActivity mACancelActivity, ItineraryCacheHelper itineraryCacheHelper) {
        mACancelActivity.itineraryCacheHelper = itineraryCacheHelper;
    }

    public static void injectNavigationIconFactory(MACancelActivity mACancelActivity, MANavigationIconFactory mANavigationIconFactory) {
        mACancelActivity.navigationIconFactory = mANavigationIconFactory;
    }

    public void injectMembers(MACancelActivity mACancelActivity) {
        com.disney.wdpro.commons.e.e(mACancelActivity, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.e.d(mACancelActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.e.g(mACancelActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.e.b(mACancelActivity, (k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.e.f(mACancelActivity, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.e.a(mACancelActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        com.disney.wdpro.commons.e.c(mACancelActivity, (f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.e.h(mACancelActivity, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.e.i(mACancelActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.e.j(mACancelActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(mACancelActivity, (x) this.timeProvider.get());
        g.a(mACancelActivity, (i0) this.navigationBarStrategyProvider.get());
        injectNavigationIconFactory(mACancelActivity, (MANavigationIconFactory) this.navigationIconFactoryProvider.get());
        injectItineraryCacheHelper(mACancelActivity, (ItineraryCacheHelper) this.itineraryCacheHelperProvider.get());
        injectItineraryCacheApiClient(mACancelActivity, (ItineraryCacheApiClient) this.itineraryCacheApiClientProvider.get());
    }
}
