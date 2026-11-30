package com.disney.wdpro.dinecheckin.walkup.list;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment_MembersInjector;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.walkup.list.adapter.WalkUpListAdapter;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes36.dex */
public final class WalkUpListFragment_MembersInjector implements im0.b<WalkUpListFragment> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider2;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<DineCheckInCopyProvider> copyProvider;
    private final jm0.j<o> crashHelperProvider;
    private final jm0.j<HeaderActions> headerActionsProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<com.disney.wdpro.fnb.commons.k<WalkUpListFragmentViewModel>> viewModelFactoryProvider;
    private final jm0.j<WalkUpListAdapter> walkUpListAdapterProvider;

    private WalkUpListFragment_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<com.disney.wdpro.analytics.k> jVar9, jm0.j<DineCheckInCopyProvider> jVar10, jm0.j<HeaderActions> jVar11, jm0.j<WalkUpListAdapter> jVar12, jm0.j<com.disney.wdpro.fnb.commons.k<WalkUpListFragmentViewModel>> jVar13) {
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

    public static im0.b<WalkUpListFragment> create(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<com.disney.wdpro.analytics.k> jVar9, jm0.j<DineCheckInCopyProvider> jVar10, jm0.j<HeaderActions> jVar11, jm0.j<WalkUpListAdapter> jVar12, jm0.j<com.disney.wdpro.fnb.commons.k<WalkUpListFragmentViewModel>> jVar13) {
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
        com.disney.wdpro.commons.g.c(walkUpListFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(walkUpListFragment, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(walkUpListFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(walkUpListFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(walkUpListFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(walkUpListFragment, (dagger.android.f) this.androidInjectorProvider.get());
        BaseDineCheckInFragment_MembersInjector.injectAnalyticsHelper(walkUpListFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider2.get());
        BaseDineCheckInFragment_MembersInjector.injectCopyProvider(walkUpListFragment, (DineCheckInCopyProvider) this.copyProvider.get());
        injectHeaderActions(walkUpListFragment, (HeaderActions) this.headerActionsProvider.get());
        injectWalkUpListAdapter(walkUpListFragment, (WalkUpListAdapter) this.walkUpListAdapterProvider.get());
        injectViewModelFactory(walkUpListFragment, (com.disney.wdpro.fnb.commons.k) this.viewModelFactoryProvider.get());
    }
}
