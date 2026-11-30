package com.disney.wdpro.opp.dine.mvvm.router.presentation;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.support.activities.m;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderRouterActivity_MembersInjector implements sk0.b<MobileOrderRouterActivity> {
    private final j<cm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;
    private final j<com.disney.wdpro.fnb.commons.k<MobileOrderRouterViewModel>> viewModelFactoryProvider;

    private MobileOrderRouterActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<com.disney.wdpro.fnb.commons.k<MobileOrderRouterViewModel>> jVar12) {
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
        this.viewModelFactoryProvider = jVar12;
    }

    public static sk0.b<MobileOrderRouterActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<com.disney.wdpro.fnb.commons.k<MobileOrderRouterViewModel>> jVar12) {
        return new MobileOrderRouterActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12);
    }

    public static void injectViewModelFactory(MobileOrderRouterActivity mobileOrderRouterActivity, com.disney.wdpro.fnb.commons.k<MobileOrderRouterViewModel> kVar) {
        mobileOrderRouterActivity.viewModelFactory = kVar;
    }

    public void injectMembers(MobileOrderRouterActivity mobileOrderRouterActivity) {
        e.e(mobileOrderRouterActivity, (StickyEventBus) this.busProvider.get());
        e.d(mobileOrderRouterActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        e.g(mobileOrderRouterActivity, (c.b) this.navigationListenerProvider.get());
        e.b(mobileOrderRouterActivity, (k) this.analyticsHelperProvider.get());
        e.f(mobileOrderRouterActivity, (o) this.crashHelperProvider.get());
        e.a(mobileOrderRouterActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(mobileOrderRouterActivity, (f) this.androidInjectorProvider.get());
        e.h(mobileOrderRouterActivity, (Optional) this.screenReporterProvider.get());
        e.i(mobileOrderRouterActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(mobileOrderRouterActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        m.a(mobileOrderRouterActivity, (x) this.timeProvider.get());
        injectViewModelFactory(mobileOrderRouterActivity, (com.disney.wdpro.fnb.commons.k) this.viewModelFactoryProvider.get());
    }
}
