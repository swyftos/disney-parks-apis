package com.disney.wdpro.dine.mvvm.assistance;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.dine.host.DineConfiguration;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class KCallForAssistanceFragment_MembersInjector implements b<KCallForAssistanceFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<com.disney.wdpro.fnb.commons.k<CallForAssistanceViewModel>> callForAssistanceViewModelFactoryProvider;
    private final j<o> crashHelperProvider;
    private final j<DineConfiguration> dineConfigurationProvider;
    private final j<HeaderActions> headerActionsProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;

    private KCallForAssistanceFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<com.disney.wdpro.fnb.commons.k<CallForAssistanceViewModel>> jVar9, j<HeaderActions> jVar10, j<DineConfiguration> jVar11) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.callForAssistanceViewModelFactoryProvider = jVar9;
        this.headerActionsProvider = jVar10;
        this.dineConfigurationProvider = jVar11;
    }

    public static b<KCallForAssistanceFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<com.disney.wdpro.fnb.commons.k<CallForAssistanceViewModel>> jVar9, j<HeaderActions> jVar10, j<DineConfiguration> jVar11) {
        return new KCallForAssistanceFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static void injectCallForAssistanceViewModelFactory(KCallForAssistanceFragment kCallForAssistanceFragment, com.disney.wdpro.fnb.commons.k<CallForAssistanceViewModel> kVar) {
        kCallForAssistanceFragment.callForAssistanceViewModelFactory = kVar;
    }

    public static void injectDineConfiguration(KCallForAssistanceFragment kCallForAssistanceFragment, DineConfiguration dineConfiguration) {
        kCallForAssistanceFragment.dineConfiguration = dineConfiguration;
    }

    public static void injectHeaderActions(KCallForAssistanceFragment kCallForAssistanceFragment, HeaderActions headerActions) {
        kCallForAssistanceFragment.headerActions = headerActions;
    }

    public void injectMembers(KCallForAssistanceFragment kCallForAssistanceFragment) {
        g.d(kCallForAssistanceFragment, (StickyEventBus) this.busProvider.get());
        g.a(kCallForAssistanceFragment, (k) this.analyticsHelperProvider.get());
        g.c(kCallForAssistanceFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(kCallForAssistanceFragment, (o) this.crashHelperProvider.get());
        g.f(kCallForAssistanceFragment, (c.b) this.navigationListenerProvider.get());
        g.g(kCallForAssistanceFragment, (Optional) this.screenReporterProvider.get());
        g.h(kCallForAssistanceFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(kCallForAssistanceFragment, (f) this.androidInjectorProvider.get());
        injectCallForAssistanceViewModelFactory(kCallForAssistanceFragment, (com.disney.wdpro.fnb.commons.k) this.callForAssistanceViewModelFactoryProvider.get());
        injectHeaderActions(kCallForAssistanceFragment, (HeaderActions) this.headerActionsProvider.get());
        injectDineConfiguration(kCallForAssistanceFragment, (DineConfiguration) this.dineConfigurationProvider.get());
    }
}
