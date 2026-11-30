package com.disney.wdpro.dinecheckin.precheckin.common;

import com.disney.wdpro.aligator.c;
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
public final class BasePreCheckInFragment_MembersInjector implements sk0.b<BasePreCheckInFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<k> analyticsHelperProvider2;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<DineCheckInCopyProvider> copyProvider;
    private final j<o> crashHelperProvider;
    private final j<HeaderActions> headerActionsProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;

    private BasePreCheckInFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<k> jVar9, j<DineCheckInCopyProvider> jVar10, j<HeaderActions> jVar11) {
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
    }

    public static sk0.b<BasePreCheckInFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<k> jVar9, j<DineCheckInCopyProvider> jVar10, j<HeaderActions> jVar11) {
        return new BasePreCheckInFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static void injectHeaderActions(BasePreCheckInFragment basePreCheckInFragment, HeaderActions headerActions) {
        basePreCheckInFragment.headerActions = headerActions;
    }

    public void injectMembers(BasePreCheckInFragment basePreCheckInFragment) {
        g.d(basePreCheckInFragment, (StickyEventBus) this.busProvider.get());
        g.a(basePreCheckInFragment, (k) this.analyticsHelperProvider.get());
        g.c(basePreCheckInFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(basePreCheckInFragment, (o) this.crashHelperProvider.get());
        g.f(basePreCheckInFragment, (c.b) this.navigationListenerProvider.get());
        g.g(basePreCheckInFragment, (Optional) this.screenReporterProvider.get());
        g.h(basePreCheckInFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(basePreCheckInFragment, (f) this.androidInjectorProvider.get());
        BaseDineCheckInFragment_MembersInjector.injectAnalyticsHelper(basePreCheckInFragment, (k) this.analyticsHelperProvider2.get());
        BaseDineCheckInFragment_MembersInjector.injectCopyProvider(basePreCheckInFragment, (DineCheckInCopyProvider) this.copyProvider.get());
        injectHeaderActions(basePreCheckInFragment, (HeaderActions) this.headerActionsProvider.get());
    }
}
