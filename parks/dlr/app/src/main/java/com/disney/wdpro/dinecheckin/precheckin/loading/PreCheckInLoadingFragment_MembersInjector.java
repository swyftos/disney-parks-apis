package com.disney.wdpro.dinecheckin.precheckin.loading;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment_MembersInjector;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.precheckin.common.BasePreCheckInFragment_MembersInjector;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class PreCheckInLoadingFragment_MembersInjector implements sk0.b<PreCheckInLoadingFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<k> analyticsHelperProvider2;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<DineCheckInCopyProvider> copyProvider;
    private final j<o> crashHelperProvider;
    private final j<HeaderActions> headerActionsProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<com.disney.wdpro.fnb.commons.k<PreCheckInLoadingViewModel>> preCheckInLoadingViewModelFactoryProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;

    private PreCheckInLoadingFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<k> jVar9, j<DineCheckInCopyProvider> jVar10, j<HeaderActions> jVar11, j<com.disney.wdpro.fnb.commons.k<PreCheckInLoadingViewModel>> jVar12) {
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
        this.preCheckInLoadingViewModelFactoryProvider = jVar12;
    }

    public static sk0.b<PreCheckInLoadingFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<k> jVar9, j<DineCheckInCopyProvider> jVar10, j<HeaderActions> jVar11, j<com.disney.wdpro.fnb.commons.k<PreCheckInLoadingViewModel>> jVar12) {
        return new PreCheckInLoadingFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12);
    }

    public static void injectPreCheckInLoadingViewModelFactory(PreCheckInLoadingFragment preCheckInLoadingFragment, com.disney.wdpro.fnb.commons.k<PreCheckInLoadingViewModel> kVar) {
        preCheckInLoadingFragment.preCheckInLoadingViewModelFactory = kVar;
    }

    public void injectMembers(PreCheckInLoadingFragment preCheckInLoadingFragment) {
        g.d(preCheckInLoadingFragment, (StickyEventBus) this.busProvider.get());
        g.a(preCheckInLoadingFragment, (k) this.analyticsHelperProvider.get());
        g.c(preCheckInLoadingFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(preCheckInLoadingFragment, (o) this.crashHelperProvider.get());
        g.f(preCheckInLoadingFragment, (c.b) this.navigationListenerProvider.get());
        g.g(preCheckInLoadingFragment, (Optional) this.screenReporterProvider.get());
        g.h(preCheckInLoadingFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(preCheckInLoadingFragment, (f) this.androidInjectorProvider.get());
        BaseDineCheckInFragment_MembersInjector.injectAnalyticsHelper(preCheckInLoadingFragment, (k) this.analyticsHelperProvider2.get());
        BaseDineCheckInFragment_MembersInjector.injectCopyProvider(preCheckInLoadingFragment, (DineCheckInCopyProvider) this.copyProvider.get());
        BasePreCheckInFragment_MembersInjector.injectHeaderActions(preCheckInLoadingFragment, (HeaderActions) this.headerActionsProvider.get());
        injectPreCheckInLoadingViewModelFactory(preCheckInLoadingFragment, (com.disney.wdpro.fnb.commons.k) this.preCheckInLoadingViewModelFactoryProvider.get());
    }
}
