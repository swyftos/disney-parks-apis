package com.disney.wdpro.opp.dine.mvvm.restaurant.presentation;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facilityui.activities.d;
import com.disney.wdpro.facilityui.manager.n;
import com.disney.wdpro.opp.dine.restaurant.list.activity.ArrivalWindowErrorStateSession;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderFinderDetailsActivity_MembersInjector implements sk0.b<MobileOrderFinderDetailsActivity> {
    private final j<cm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<ArrivalWindowErrorStateSession> arrivalWindowErrorStateSessionProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<n> facilityUIManagerProvider;
    private final j<com.disney.wdpro.support.util.gradient.b> gradientVisibilityStateProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;
    private final j<com.disney.wdpro.fnb.commons.k<MobileOrderFinderDetailsViewModel>> viewModelFactoryProvider;

    private MobileOrderFinderDetailsActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<com.disney.wdpro.support.util.gradient.b> jVar13, j<ArrivalWindowErrorStateSession> jVar14, j<n> jVar15, j<com.disney.wdpro.fnb.commons.k<MobileOrderFinderDetailsViewModel>> jVar16) {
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
        this.gradientVisibilityStateProvider = jVar13;
        this.arrivalWindowErrorStateSessionProvider = jVar14;
        this.facilityUIManagerProvider = jVar15;
        this.viewModelFactoryProvider = jVar16;
    }

    public static sk0.b<MobileOrderFinderDetailsActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<com.disney.wdpro.support.util.gradient.b> jVar13, j<ArrivalWindowErrorStateSession> jVar14, j<n> jVar15, j<com.disney.wdpro.fnb.commons.k<MobileOrderFinderDetailsViewModel>> jVar16) {
        return new MobileOrderFinderDetailsActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16);
    }

    public static void injectArrivalWindowErrorStateSession(MobileOrderFinderDetailsActivity mobileOrderFinderDetailsActivity, ArrivalWindowErrorStateSession arrivalWindowErrorStateSession) {
        mobileOrderFinderDetailsActivity.arrivalWindowErrorStateSession = arrivalWindowErrorStateSession;
    }

    public static void injectFacilityUIManager(MobileOrderFinderDetailsActivity mobileOrderFinderDetailsActivity, n nVar) {
        mobileOrderFinderDetailsActivity.facilityUIManager = nVar;
    }

    public static void injectViewModelFactory(MobileOrderFinderDetailsActivity mobileOrderFinderDetailsActivity, com.disney.wdpro.fnb.commons.k<MobileOrderFinderDetailsViewModel> kVar) {
        mobileOrderFinderDetailsActivity.viewModelFactory = kVar;
    }

    public void injectMembers(MobileOrderFinderDetailsActivity mobileOrderFinderDetailsActivity) {
        e.e(mobileOrderFinderDetailsActivity, (StickyEventBus) this.busProvider.get());
        e.d(mobileOrderFinderDetailsActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        e.g(mobileOrderFinderDetailsActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        e.b(mobileOrderFinderDetailsActivity, (k) this.analyticsHelperProvider.get());
        e.f(mobileOrderFinderDetailsActivity, (o) this.crashHelperProvider.get());
        e.a(mobileOrderFinderDetailsActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(mobileOrderFinderDetailsActivity, (f) this.androidInjectorProvider.get());
        e.h(mobileOrderFinderDetailsActivity, (Optional) this.screenReporterProvider.get());
        e.i(mobileOrderFinderDetailsActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(mobileOrderFinderDetailsActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(mobileOrderFinderDetailsActivity, (x) this.timeProvider.get());
        g.a(mobileOrderFinderDetailsActivity, (i0) this.navigationBarStrategyProvider.get());
        d.a(mobileOrderFinderDetailsActivity, (com.disney.wdpro.support.util.gradient.b) this.gradientVisibilityStateProvider.get());
        injectArrivalWindowErrorStateSession(mobileOrderFinderDetailsActivity, (ArrivalWindowErrorStateSession) this.arrivalWindowErrorStateSessionProvider.get());
        injectFacilityUIManager(mobileOrderFinderDetailsActivity, (n) this.facilityUIManagerProvider.get());
        injectViewModelFactory(mobileOrderFinderDetailsActivity, (com.disney.wdpro.fnb.commons.k) this.viewModelFactoryProvider.get());
    }
}
