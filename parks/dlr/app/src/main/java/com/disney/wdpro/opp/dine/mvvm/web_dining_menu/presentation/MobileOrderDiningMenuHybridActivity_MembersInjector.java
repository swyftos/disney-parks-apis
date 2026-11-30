package com.disney.wdpro.opp.dine.mvvm.web_dining_menu.presentation;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderDiningMenuHybridActivity_MembersInjector implements sk0.b<MobileOrderDiningMenuHybridActivity> {
    private final j<cm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;
    private final j<com.disney.wdpro.fnb.commons.k<MobileOrderDiningMenuHybridViewModel>> viewModelFactoryProvider;

    private MobileOrderDiningMenuHybridActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<com.disney.wdpro.fnb.commons.k<MobileOrderDiningMenuHybridViewModel>> jVar13) {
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

    public static sk0.b<MobileOrderDiningMenuHybridActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<com.disney.wdpro.fnb.commons.k<MobileOrderDiningMenuHybridViewModel>> jVar13) {
        return new MobileOrderDiningMenuHybridActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static void injectViewModelFactory(MobileOrderDiningMenuHybridActivity mobileOrderDiningMenuHybridActivity, com.disney.wdpro.fnb.commons.k<MobileOrderDiningMenuHybridViewModel> kVar) {
        mobileOrderDiningMenuHybridActivity.viewModelFactory = kVar;
    }

    public void injectMembers(MobileOrderDiningMenuHybridActivity mobileOrderDiningMenuHybridActivity) {
        e.e(mobileOrderDiningMenuHybridActivity, (StickyEventBus) this.busProvider.get());
        e.d(mobileOrderDiningMenuHybridActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        e.g(mobileOrderDiningMenuHybridActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        e.b(mobileOrderDiningMenuHybridActivity, (k) this.analyticsHelperProvider.get());
        e.f(mobileOrderDiningMenuHybridActivity, (o) this.crashHelperProvider.get());
        e.a(mobileOrderDiningMenuHybridActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(mobileOrderDiningMenuHybridActivity, (f) this.androidInjectorProvider.get());
        e.h(mobileOrderDiningMenuHybridActivity, (Optional) this.screenReporterProvider.get());
        e.i(mobileOrderDiningMenuHybridActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(mobileOrderDiningMenuHybridActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(mobileOrderDiningMenuHybridActivity, (x) this.timeProvider.get());
        g.a(mobileOrderDiningMenuHybridActivity, (i0) this.navigationBarStrategyProvider.get());
        injectViewModelFactory(mobileOrderDiningMenuHybridActivity, (com.disney.wdpro.fnb.commons.k) this.viewModelFactoryProvider.get());
    }
}
