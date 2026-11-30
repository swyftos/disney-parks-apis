package com.disney.wdpro.dinecheckin.walkup.list;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment_MembersInjector;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.walkup.list.adapter.WalkUpListAdapter;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WalkUpListFragment_MembersInjector implements sk0.b<WalkUpListFragment> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider2;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<DineCheckInCopyProvider> copyProvider;
    private final tk0.j<o> crashHelperProvider;
    private final tk0.j<HeaderActions> headerActionsProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<com.disney.wdpro.fnb.commons.k<WalkUpListFragmentViewModel>> viewModelFactoryProvider;
    private final tk0.j<WalkUpListAdapter> walkUpListAdapterProvider;

    private WalkUpListFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<com.disney.wdpro.analytics.k> jVar9, tk0.j<DineCheckInCopyProvider> jVar10, tk0.j<HeaderActions> jVar11, tk0.j<WalkUpListAdapter> jVar12, tk0.j<com.disney.wdpro.fnb.commons.k<WalkUpListFragmentViewModel>> jVar13) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.analyticsHelperProvider2 = jVar9;
        this.copyProvider = jVar10;
        this.headerActionsProvider = jVar11;
        this.walkUpListAdapterProvider = jVar12;
        this.viewModelFactoryProvider = jVar13;
    }

    public static sk0.b<WalkUpListFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<com.disney.wdpro.analytics.k> jVar9, tk0.j<DineCheckInCopyProvider> jVar10, tk0.j<HeaderActions> jVar11, tk0.j<WalkUpListAdapter> jVar12, tk0.j<com.disney.wdpro.fnb.commons.k<WalkUpListFragmentViewModel>> jVar13) {
        return new WalkUpListFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static void injectHeaderActions(WalkUpListFragment walkUpListFragment, HeaderActions headerActions) {
        walkUpListFragment.headerActions = headerActions;
    }

    public static void injectViewModelFactory(WalkUpListFragment walkUpListFragment, com.disney.wdpro.fnb.commons.k<WalkUpListFragmentViewModel> kVar) {
        walkUpListFragment.viewModelFactory = kVar;
    }

    public static void injectWalkUpListAdapter(WalkUpListFragment walkUpListFragment, WalkUpListAdapter walkUpListAdapter) {
        walkUpListFragment.walkUpListAdapter = walkUpListAdapter;
    }

    public void injectMembers(WalkUpListFragment walkUpListFragment) {
        com.disney.wdpro.commons.g.d(walkUpListFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(walkUpListFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(walkUpListFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(walkUpListFragment, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(walkUpListFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(walkUpListFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(walkUpListFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(walkUpListFragment, (dagger.android.f) this.androidInjectorProvider.get());
        BaseDineCheckInFragment_MembersInjector.injectAnalyticsHelper(walkUpListFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider2.get());
        BaseDineCheckInFragment_MembersInjector.injectCopyProvider(walkUpListFragment, (DineCheckInCopyProvider) this.copyProvider.get());
        injectHeaderActions(walkUpListFragment, (HeaderActions) this.headerActionsProvider.get());
        injectWalkUpListAdapter(walkUpListFragment, (WalkUpListAdapter) this.walkUpListAdapterProvider.get());
        injectViewModelFactory(walkUpListFragment, (com.disney.wdpro.fnb.commons.k) this.viewModelFactoryProvider.get());
    }
}
