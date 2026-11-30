package com.disney.wdpro.dine.mvvm.dfm;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.dine.service.manager.cms.DineCMSManager;
import com.disney.wdpro.dine.util.DownForMaintenanceContentHelper;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineDownScreenFragment_MembersInjector implements sk0.b<DineDownScreenFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<DineCMSManager> dineCmsManagerProvider;
    private final j<com.disney.wdpro.fnb.commons.k<DineDownScreenViewModel>> dineDownScreenViewModelFactoryProvider;
    private final j<DownForMaintenanceContentHelper> downForMaintenanceContentHelperProvider;
    private final j<HeaderActions> headerActionsProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;

    private DineDownScreenFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<com.disney.wdpro.fnb.commons.k<DineDownScreenViewModel>> jVar9, j<HeaderActions> jVar10, j<DineCMSManager> jVar11, j<DownForMaintenanceContentHelper> jVar12) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.dineDownScreenViewModelFactoryProvider = jVar9;
        this.headerActionsProvider = jVar10;
        this.dineCmsManagerProvider = jVar11;
        this.downForMaintenanceContentHelperProvider = jVar12;
    }

    public static sk0.b<DineDownScreenFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<com.disney.wdpro.fnb.commons.k<DineDownScreenViewModel>> jVar9, j<HeaderActions> jVar10, j<DineCMSManager> jVar11, j<DownForMaintenanceContentHelper> jVar12) {
        return new DineDownScreenFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12);
    }

    public static void injectDineCmsManager(DineDownScreenFragment dineDownScreenFragment, DineCMSManager dineCMSManager) {
        dineDownScreenFragment.dineCmsManager = dineCMSManager;
    }

    public static void injectDineDownScreenViewModelFactory(DineDownScreenFragment dineDownScreenFragment, com.disney.wdpro.fnb.commons.k<DineDownScreenViewModel> kVar) {
        dineDownScreenFragment.dineDownScreenViewModelFactory = kVar;
    }

    public static void injectDownForMaintenanceContentHelper(DineDownScreenFragment dineDownScreenFragment, DownForMaintenanceContentHelper downForMaintenanceContentHelper) {
        dineDownScreenFragment.downForMaintenanceContentHelper = downForMaintenanceContentHelper;
    }

    public static void injectHeaderActions(DineDownScreenFragment dineDownScreenFragment, HeaderActions headerActions) {
        dineDownScreenFragment.headerActions = headerActions;
    }

    public void injectMembers(DineDownScreenFragment dineDownScreenFragment) {
        g.d(dineDownScreenFragment, (StickyEventBus) this.busProvider.get());
        g.a(dineDownScreenFragment, (k) this.analyticsHelperProvider.get());
        g.c(dineDownScreenFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(dineDownScreenFragment, (o) this.crashHelperProvider.get());
        g.f(dineDownScreenFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        g.g(dineDownScreenFragment, (Optional) this.screenReporterProvider.get());
        g.h(dineDownScreenFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(dineDownScreenFragment, (f) this.androidInjectorProvider.get());
        injectDineDownScreenViewModelFactory(dineDownScreenFragment, (com.disney.wdpro.fnb.commons.k) this.dineDownScreenViewModelFactoryProvider.get());
        injectHeaderActions(dineDownScreenFragment, (HeaderActions) this.headerActionsProvider.get());
        injectDineCmsManager(dineDownScreenFragment, (DineCMSManager) this.dineCmsManagerProvider.get());
        injectDownForMaintenanceContentHelper(dineDownScreenFragment, (DownForMaintenanceContentHelper) this.downForMaintenanceContentHelperProvider.get());
    }
}
