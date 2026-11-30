package com.disney.wdpro.dinecheckin.common;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import im0.b;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes36.dex */
public final class BaseDineCheckInFragment_MembersInjector implements b<BaseDineCheckInFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<k> analyticsHelperProvider2;
    private final j<f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<DineCheckInCopyProvider> copyProvider;
    private final j<o> crashHelperProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;

    private BaseDineCheckInFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<AuthenticationManager> jVar3, j<o> jVar4, j<c.b> jVar5, j<Optional<dn.b>> jVar6, j<dn.c> jVar7, j<f<Object>> jVar8, j<k> jVar9, j<DineCheckInCopyProvider> jVar10) {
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

    public static b<BaseDineCheckInFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<AuthenticationManager> jVar3, j<o> jVar4, j<c.b> jVar5, j<Optional<dn.b>> jVar6, j<dn.c> jVar7, j<f<Object>> jVar8, j<k> jVar9, j<DineCheckInCopyProvider> jVar10) {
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
        g.c(baseDineCheckInFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        g.e(baseDineCheckInFragment, (o) this.crashHelperProvider.get());
        g.f(baseDineCheckInFragment, (c.b) this.navigationListenerProvider.get());
        g.g(baseDineCheckInFragment, (Optional) this.screenReporterProvider.get());
        g.h(baseDineCheckInFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(baseDineCheckInFragment, (f) this.androidInjectorProvider.get());
        injectAnalyticsHelper(baseDineCheckInFragment, (k) this.analyticsHelperProvider2.get());
        injectCopyProvider(baseDineCheckInFragment, (DineCheckInCopyProvider) this.copyProvider.get());
    }
}
