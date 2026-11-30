package com.disney.wdpro.dinecheckin.walkup;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dinecheckin.checkin.BaseCheckInStackActivity_MembersInjector;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.dine.header.HeaderViewModel;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WalkUpListActivity_MembersInjector implements sk0.b<WalkUpListActivity> {
    private final j<k<WalkUpListActivityViewModel>> activityViewModelFactoryProvider;
    private final j<cm.a> adobeNotificationTrackingHelperProvider;
    private final j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<DineCheckInCopyProvider> copyProvider;
    private final j<o> crashHelperProvider;
    private final j<k<HeaderViewModel>> headerViewModelFactoryProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;

    private WalkUpListActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<com.disney.wdpro.analytics.k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<k<HeaderViewModel>> jVar13, j<DineCheckInCopyProvider> jVar14, j<k<WalkUpListActivityViewModel>> jVar15) {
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
        this.headerViewModelFactoryProvider = jVar13;
        this.copyProvider = jVar14;
        this.activityViewModelFactoryProvider = jVar15;
    }

    public static sk0.b<WalkUpListActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<com.disney.wdpro.analytics.k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<k<HeaderViewModel>> jVar13, j<DineCheckInCopyProvider> jVar14, j<k<WalkUpListActivityViewModel>> jVar15) {
        return new WalkUpListActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15);
    }

    public static void injectActivityViewModelFactory(WalkUpListActivity walkUpListActivity, k<WalkUpListActivityViewModel> kVar) {
        walkUpListActivity.activityViewModelFactory = kVar;
    }

    public void injectMembers(WalkUpListActivity walkUpListActivity) {
        com.disney.wdpro.commons.e.e(walkUpListActivity, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.e.d(walkUpListActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.e.g(walkUpListActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.e.b(walkUpListActivity, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.e.f(walkUpListActivity, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.e.a(walkUpListActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        com.disney.wdpro.commons.e.c(walkUpListActivity, (f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.e.h(walkUpListActivity, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.e.i(walkUpListActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.e.j(walkUpListActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(walkUpListActivity, (x) this.timeProvider.get());
        g.a(walkUpListActivity, (i0) this.navigationBarStrategyProvider.get());
        BaseCheckInStackActivity_MembersInjector.injectHeaderViewModelFactory(walkUpListActivity, (k) this.headerViewModelFactoryProvider.get());
        BaseCheckInStackActivity_MembersInjector.injectCopyProvider(walkUpListActivity, (DineCheckInCopyProvider) this.copyProvider.get());
        injectActivityViewModelFactory(walkUpListActivity, (k) this.activityViewModelFactoryProvider.get());
    }
}
