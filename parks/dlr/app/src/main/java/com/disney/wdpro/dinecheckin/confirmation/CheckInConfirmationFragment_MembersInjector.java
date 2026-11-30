package com.disney.wdpro.dinecheckin.confirmation;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.dinecheckin.checkin.BaseCheckInFragment_MembersInjector;
import com.disney.wdpro.dinecheckin.checkin.DineCheckInActivityViewModel;
import com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment_MembersInjector;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.fnb.commons.k;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class CheckInConfirmationFragment_MembersInjector implements sk0.b<CheckInConfirmationFragment> {
    private final j<k<DineCheckInActivityViewModel>> activityViewModelFactoryProvider;
    private final j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final j<com.disney.wdpro.analytics.k> analyticsHelperProvider2;
    private final j<dagger.android.f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<k<CheckInConfirmationViewModel>> checkInConfirmationViewModelFactoryProvider;
    private final j<DineCheckInCopyProvider> copyProvider;
    private final j<o> crashHelperProvider;
    private final j<HeaderActions> headerActionsProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;

    private CheckInConfirmationFragment_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.analytics.k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<dagger.android.f<Object>> jVar8, j<com.disney.wdpro.analytics.k> jVar9, j<DineCheckInCopyProvider> jVar10, j<k<DineCheckInActivityViewModel>> jVar11, j<HeaderActions> jVar12, j<k<CheckInConfirmationViewModel>> jVar13) {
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
        this.checkInConfirmationViewModelFactoryProvider = jVar13;
    }

    public static sk0.b<CheckInConfirmationFragment> create(j<StickyEventBus> jVar, j<com.disney.wdpro.analytics.k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<dagger.android.f<Object>> jVar8, j<com.disney.wdpro.analytics.k> jVar9, j<DineCheckInCopyProvider> jVar10, j<k<DineCheckInActivityViewModel>> jVar11, j<HeaderActions> jVar12, j<k<CheckInConfirmationViewModel>> jVar13) {
        return new CheckInConfirmationFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static void injectCheckInConfirmationViewModelFactory(CheckInConfirmationFragment checkInConfirmationFragment, k<CheckInConfirmationViewModel> kVar) {
        checkInConfirmationFragment.checkInConfirmationViewModelFactory = kVar;
    }

    public void injectMembers(CheckInConfirmationFragment checkInConfirmationFragment) {
        g.d(checkInConfirmationFragment, (StickyEventBus) this.busProvider.get());
        g.a(checkInConfirmationFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        g.c(checkInConfirmationFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(checkInConfirmationFragment, (o) this.crashHelperProvider.get());
        g.f(checkInConfirmationFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        g.g(checkInConfirmationFragment, (Optional) this.screenReporterProvider.get());
        g.h(checkInConfirmationFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(checkInConfirmationFragment, (dagger.android.f) this.androidInjectorProvider.get());
        BaseDineCheckInFragment_MembersInjector.injectAnalyticsHelper(checkInConfirmationFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider2.get());
        BaseDineCheckInFragment_MembersInjector.injectCopyProvider(checkInConfirmationFragment, (DineCheckInCopyProvider) this.copyProvider.get());
        BaseCheckInFragment_MembersInjector.injectActivityViewModelFactory(checkInConfirmationFragment, (k) this.activityViewModelFactoryProvider.get());
        BaseCheckInFragment_MembersInjector.injectHeaderActions(checkInConfirmationFragment, (HeaderActions) this.headerActionsProvider.get());
        injectCheckInConfirmationViewModelFactory(checkInConfirmationFragment, (k) this.checkInConfirmationViewModelFactoryProvider.get());
    }
}
