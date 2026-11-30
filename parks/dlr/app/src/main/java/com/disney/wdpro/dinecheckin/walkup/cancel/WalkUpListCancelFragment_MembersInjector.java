package com.disney.wdpro.dinecheckin.walkup.cancel;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment_MembersInjector;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WalkUpListCancelFragment_MembersInjector implements sk0.b<WalkUpListCancelFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<k> analyticsHelperProvider2;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<DineCheckInCopyProvider> copyProvider;
    private final j<o> crashHelperProvider;
    private final j<HeaderActions> headerActionsProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.fnb.commons.k<WalkUpListCancelViewModel>> viewModelFactoryProvider;

    private WalkUpListCancelFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<k> jVar9, j<DineCheckInCopyProvider> jVar10, j<HeaderActions> jVar11, j<com.disney.wdpro.fnb.commons.k<WalkUpListCancelViewModel>> jVar12) {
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
        this.viewModelFactoryProvider = jVar12;
    }

    public static sk0.b<WalkUpListCancelFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<k> jVar9, j<DineCheckInCopyProvider> jVar10, j<HeaderActions> jVar11, j<com.disney.wdpro.fnb.commons.k<WalkUpListCancelViewModel>> jVar12) {
        return new WalkUpListCancelFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12);
    }

    public static void injectHeaderActions(WalkUpListCancelFragment walkUpListCancelFragment, HeaderActions headerActions) {
        walkUpListCancelFragment.headerActions = headerActions;
    }

    public static void injectViewModelFactory(WalkUpListCancelFragment walkUpListCancelFragment, com.disney.wdpro.fnb.commons.k<WalkUpListCancelViewModel> kVar) {
        walkUpListCancelFragment.viewModelFactory = kVar;
    }

    public void injectMembers(WalkUpListCancelFragment walkUpListCancelFragment) {
        g.d(walkUpListCancelFragment, (StickyEventBus) this.busProvider.get());
        g.a(walkUpListCancelFragment, (k) this.analyticsHelperProvider.get());
        g.c(walkUpListCancelFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(walkUpListCancelFragment, (o) this.crashHelperProvider.get());
        g.f(walkUpListCancelFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        g.g(walkUpListCancelFragment, (Optional) this.screenReporterProvider.get());
        g.h(walkUpListCancelFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(walkUpListCancelFragment, (f) this.androidInjectorProvider.get());
        BaseDineCheckInFragment_MembersInjector.injectAnalyticsHelper(walkUpListCancelFragment, (k) this.analyticsHelperProvider2.get());
        BaseDineCheckInFragment_MembersInjector.injectCopyProvider(walkUpListCancelFragment, (DineCheckInCopyProvider) this.copyProvider.get());
        injectHeaderActions(walkUpListCancelFragment, (HeaderActions) this.headerActionsProvider.get());
        injectViewModelFactory(walkUpListCancelFragment, (com.disney.wdpro.fnb.commons.k) this.viewModelFactoryProvider.get());
    }
}
