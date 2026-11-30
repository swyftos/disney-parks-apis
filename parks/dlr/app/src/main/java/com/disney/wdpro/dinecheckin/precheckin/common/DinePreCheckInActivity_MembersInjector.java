package com.disney.wdpro.dinecheckin.precheckin.common;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.e;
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
public final class DinePreCheckInActivity_MembersInjector implements sk0.b<DinePreCheckInActivity> {
    private final j<k<DinePreCheckInActivityViewModel>> activityViewModelFactoryProvider;
    private final j<cm.a> adobeNotificationTrackingHelperProvider;
    private final j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<DineCheckInCopyProvider> copyProvider;
    private final j<o> crashHelperProvider;
    private final j<k<HeaderViewModel>> headerViewModelFactoryProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;

    private DinePreCheckInActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<com.disney.wdpro.analytics.k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<k<HeaderViewModel>> jVar13, j<DineCheckInCopyProvider> jVar14, j<k<DinePreCheckInActivityViewModel>> jVar15) {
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

    public static sk0.b<DinePreCheckInActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<com.disney.wdpro.analytics.k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<k<HeaderViewModel>> jVar13, j<DineCheckInCopyProvider> jVar14, j<k<DinePreCheckInActivityViewModel>> jVar15) {
        return new DinePreCheckInActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15);
    }

    public static void injectActivityViewModelFactory(DinePreCheckInActivity dinePreCheckInActivity, k<DinePreCheckInActivityViewModel> kVar) {
        dinePreCheckInActivity.activityViewModelFactory = kVar;
    }

    public void injectMembers(DinePreCheckInActivity dinePreCheckInActivity) {
        e.e(dinePreCheckInActivity, (StickyEventBus) this.busProvider.get());
        e.d(dinePreCheckInActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        e.g(dinePreCheckInActivity, (c.b) this.navigationListenerProvider.get());
        e.b(dinePreCheckInActivity, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        e.f(dinePreCheckInActivity, (o) this.crashHelperProvider.get());
        e.a(dinePreCheckInActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(dinePreCheckInActivity, (f) this.androidInjectorProvider.get());
        e.h(dinePreCheckInActivity, (Optional) this.screenReporterProvider.get());
        e.i(dinePreCheckInActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(dinePreCheckInActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(dinePreCheckInActivity, (x) this.timeProvider.get());
        g.a(dinePreCheckInActivity, (i0) this.navigationBarStrategyProvider.get());
        BaseCheckInStackActivity_MembersInjector.injectHeaderViewModelFactory(dinePreCheckInActivity, (k) this.headerViewModelFactoryProvider.get());
        BaseCheckInStackActivity_MembersInjector.injectCopyProvider(dinePreCheckInActivity, (DineCheckInCopyProvider) this.copyProvider.get());
        injectActivityViewModelFactory(dinePreCheckInActivity, (k) this.activityViewModelFactoryProvider.get());
    }
}
