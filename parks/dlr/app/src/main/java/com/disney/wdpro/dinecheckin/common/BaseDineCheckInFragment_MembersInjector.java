package com.disney.wdpro.dinecheckin.common;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class BaseDineCheckInFragment_MembersInjector implements b<BaseDineCheckInFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<k> analyticsHelperProvider2;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<DineCheckInCopyProvider> copyProvider;
    private final j<o> crashHelperProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;

    private BaseDineCheckInFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<k> jVar9, j<DineCheckInCopyProvider> jVar10) {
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
    }

    public static b<BaseDineCheckInFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<k> jVar9, j<DineCheckInCopyProvider> jVar10) {
        return new BaseDineCheckInFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static void injectAnalyticsHelper(BaseDineCheckInFragment baseDineCheckInFragment, k kVar) {
        baseDineCheckInFragment.analyticsHelper = kVar;
    }

    public static void injectCopyProvider(BaseDineCheckInFragment baseDineCheckInFragment, DineCheckInCopyProvider dineCheckInCopyProvider) {
        baseDineCheckInFragment.copyProvider = dineCheckInCopyProvider;
    }

    public void injectMembers(BaseDineCheckInFragment baseDineCheckInFragment) {
        g.d(baseDineCheckInFragment, (StickyEventBus) this.busProvider.get());
        g.a(baseDineCheckInFragment, (k) this.analyticsHelperProvider.get());
        g.c(baseDineCheckInFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(baseDineCheckInFragment, (o) this.crashHelperProvider.get());
        g.f(baseDineCheckInFragment, (c.b) this.navigationListenerProvider.get());
        g.g(baseDineCheckInFragment, (Optional) this.screenReporterProvider.get());
        g.h(baseDineCheckInFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(baseDineCheckInFragment, (f) this.androidInjectorProvider.get());
        injectAnalyticsHelper(baseDineCheckInFragment, (k) this.analyticsHelperProvider2.get());
        injectCopyProvider(baseDineCheckInFragment, (DineCheckInCopyProvider) this.copyProvider.get());
    }
}
