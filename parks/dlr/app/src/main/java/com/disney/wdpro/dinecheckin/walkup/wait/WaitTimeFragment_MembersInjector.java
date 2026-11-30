package com.disney.wdpro.dinecheckin.walkup.wait;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment_MembersInjector;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.walkup.wait.adapter.WaitTimeFragmentAdapter;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WaitTimeFragment_MembersInjector implements sk0.b<WaitTimeFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<k> analyticsHelperProvider2;
    private final j<dagger.android.f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<DineCheckInCopyProvider> copyProvider;
    private final j<o> crashHelperProvider;
    private final j<HeaderActions> headerActionsProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.fnb.commons.k<WaitTimeViewModel>> viewModelFactoryProvider;
    private final j<WaitTimeFragmentAdapter> waitTimeAdapterProvider;

    private WaitTimeFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<dagger.android.f<Object>> jVar8, j<k> jVar9, j<DineCheckInCopyProvider> jVar10, j<HeaderActions> jVar11, j<WaitTimeFragmentAdapter> jVar12, j<com.disney.wdpro.fnb.commons.k<WaitTimeViewModel>> jVar13) {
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
        this.waitTimeAdapterProvider = jVar12;
        this.viewModelFactoryProvider = jVar13;
    }

    public static sk0.b<WaitTimeFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<dagger.android.f<Object>> jVar8, j<k> jVar9, j<DineCheckInCopyProvider> jVar10, j<HeaderActions> jVar11, j<WaitTimeFragmentAdapter> jVar12, j<com.disney.wdpro.fnb.commons.k<WaitTimeViewModel>> jVar13) {
        return new WaitTimeFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static void injectHeaderActions(WaitTimeFragment waitTimeFragment, HeaderActions headerActions) {
        waitTimeFragment.headerActions = headerActions;
    }

    public static void injectViewModelFactory(WaitTimeFragment waitTimeFragment, com.disney.wdpro.fnb.commons.k<WaitTimeViewModel> kVar) {
        waitTimeFragment.viewModelFactory = kVar;
    }

    public static void injectWaitTimeAdapter(WaitTimeFragment waitTimeFragment, WaitTimeFragmentAdapter waitTimeFragmentAdapter) {
        waitTimeFragment.waitTimeAdapter = waitTimeFragmentAdapter;
    }

    public void injectMembers(WaitTimeFragment waitTimeFragment) {
        com.disney.wdpro.commons.g.d(waitTimeFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(waitTimeFragment, (k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(waitTimeFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(waitTimeFragment, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(waitTimeFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(waitTimeFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(waitTimeFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(waitTimeFragment, (dagger.android.f) this.androidInjectorProvider.get());
        BaseDineCheckInFragment_MembersInjector.injectAnalyticsHelper(waitTimeFragment, (k) this.analyticsHelperProvider2.get());
        BaseDineCheckInFragment_MembersInjector.injectCopyProvider(waitTimeFragment, (DineCheckInCopyProvider) this.copyProvider.get());
        injectHeaderActions(waitTimeFragment, (HeaderActions) this.headerActionsProvider.get());
        injectWaitTimeAdapter(waitTimeFragment, (WaitTimeFragmentAdapter) this.waitTimeAdapterProvider.get());
        injectViewModelFactory(waitTimeFragment, (com.disney.wdpro.fnb.commons.k) this.viewModelFactoryProvider.get());
    }
}
