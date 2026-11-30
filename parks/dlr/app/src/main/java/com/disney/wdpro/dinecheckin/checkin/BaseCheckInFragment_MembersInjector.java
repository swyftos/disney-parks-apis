package com.disney.wdpro.dinecheckin.checkin;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment_MembersInjector;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.fnb.commons.k;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class BaseCheckInFragment_MembersInjector implements sk0.b<BaseCheckInFragment> {
    private final j<k<DineCheckInActivityViewModel>> activityViewModelFactoryProvider;
    private final j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final j<com.disney.wdpro.analytics.k> analyticsHelperProvider2;
    private final j<dagger.android.f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<DineCheckInCopyProvider> copyProvider;
    private final j<o> crashHelperProvider;
    private final j<HeaderActions> headerActionsProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;

    private BaseCheckInFragment_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.analytics.k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<dagger.android.f<Object>> jVar8, j<com.disney.wdpro.analytics.k> jVar9, j<DineCheckInCopyProvider> jVar10, j<k<DineCheckInActivityViewModel>> jVar11, j<HeaderActions> jVar12) {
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
        this.activityViewModelFactoryProvider = jVar11;
        this.headerActionsProvider = jVar12;
    }

    public static sk0.b<BaseCheckInFragment> create(j<StickyEventBus> jVar, j<com.disney.wdpro.analytics.k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<dagger.android.f<Object>> jVar8, j<com.disney.wdpro.analytics.k> jVar9, j<DineCheckInCopyProvider> jVar10, j<k<DineCheckInActivityViewModel>> jVar11, j<HeaderActions> jVar12) {
        return new BaseCheckInFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12);
    }

    public static void injectActivityViewModelFactory(BaseCheckInFragment baseCheckInFragment, k<DineCheckInActivityViewModel> kVar) {
        baseCheckInFragment.activityViewModelFactory = kVar;
    }

    public static void injectHeaderActions(BaseCheckInFragment baseCheckInFragment, HeaderActions headerActions) {
        baseCheckInFragment.headerActions = headerActions;
    }

    public void injectMembers(BaseCheckInFragment baseCheckInFragment) {
        g.d(baseCheckInFragment, (StickyEventBus) this.busProvider.get());
        g.a(baseCheckInFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        g.c(baseCheckInFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(baseCheckInFragment, (o) this.crashHelperProvider.get());
        g.f(baseCheckInFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        g.g(baseCheckInFragment, (Optional) this.screenReporterProvider.get());
        g.h(baseCheckInFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(baseCheckInFragment, (dagger.android.f) this.androidInjectorProvider.get());
        BaseDineCheckInFragment_MembersInjector.injectAnalyticsHelper(baseCheckInFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider2.get());
        BaseDineCheckInFragment_MembersInjector.injectCopyProvider(baseCheckInFragment, (DineCheckInCopyProvider) this.copyProvider.get());
        injectActivityViewModelFactory(baseCheckInFragment, (k) this.activityViewModelFactoryProvider.get());
        injectHeaderActions(baseCheckInFragment, (HeaderActions) this.headerActionsProvider.get());
    }
}
