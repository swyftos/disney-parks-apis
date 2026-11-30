package com.disney.wdpro.dinecheckin.walkup;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment_MembersInjector;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.service.business.DestinationCode;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class BaseWalkUpFragment_MembersInjector implements sk0.b<BaseWalkUpFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<k> analyticsHelperProvider2;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<DineCheckInCopyProvider> copyProvider;
    private final j<o> crashHelperProvider;
    private final j<DestinationCode> destinationCodeProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider2;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;

    private BaseWalkUpFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<k> jVar9, j<DineCheckInCopyProvider> jVar10, j<com.disney.wdpro.aligator.c.b> jVar11, j<DestinationCode> jVar12) {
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
        this.navigationListenerProvider2 = jVar11;
        this.destinationCodeProvider = jVar12;
    }

    public static sk0.b<BaseWalkUpFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<k> jVar9, j<DineCheckInCopyProvider> jVar10, j<com.disney.wdpro.aligator.c.b> jVar11, j<DestinationCode> jVar12) {
        return new BaseWalkUpFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12);
    }

    public static void injectDestinationCode(BaseWalkUpFragment baseWalkUpFragment, DestinationCode destinationCode) {
        baseWalkUpFragment.destinationCode = destinationCode;
    }

    public static void injectNavigationListener(BaseWalkUpFragment baseWalkUpFragment, com.disney.wdpro.aligator.c.b bVar) {
        baseWalkUpFragment.navigationListener = bVar;
    }

    public void injectMembers(BaseWalkUpFragment baseWalkUpFragment) {
        g.d(baseWalkUpFragment, (StickyEventBus) this.busProvider.get());
        g.a(baseWalkUpFragment, (k) this.analyticsHelperProvider.get());
        g.c(baseWalkUpFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(baseWalkUpFragment, (o) this.crashHelperProvider.get());
        g.f(baseWalkUpFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        g.g(baseWalkUpFragment, (Optional) this.screenReporterProvider.get());
        g.h(baseWalkUpFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(baseWalkUpFragment, (f) this.androidInjectorProvider.get());
        BaseDineCheckInFragment_MembersInjector.injectAnalyticsHelper(baseWalkUpFragment, (k) this.analyticsHelperProvider2.get());
        BaseDineCheckInFragment_MembersInjector.injectCopyProvider(baseWalkUpFragment, (DineCheckInCopyProvider) this.copyProvider.get());
        injectNavigationListener(baseWalkUpFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider2.get());
        injectDestinationCode(baseWalkUpFragment, (DestinationCode) this.destinationCodeProvider.get());
    }
}
