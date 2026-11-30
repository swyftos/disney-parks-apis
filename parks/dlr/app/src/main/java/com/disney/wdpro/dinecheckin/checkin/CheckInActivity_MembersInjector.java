package com.disney.wdpro.dinecheckin.checkin;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.dine.header.HeaderViewModel;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class CheckInActivity_MembersInjector implements sk0.b<CheckInActivity> {
    private final j<CheckInActionsActivity> actionsActivityProvider;
    private final j<k<DineCheckInActivityViewModel>> activityViewModelFactoryProvider;
    private final j<cm.a> adobeNotificationTrackingHelperProvider;
    private final j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final j<dagger.android.f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<DineCheckInCopyProvider> copyProvider;
    private final j<o> crashHelperProvider;
    private final j<k<HeaderViewModel>> headerViewModelFactoryProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;

    private CheckInActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<com.disney.wdpro.analytics.k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<dagger.android.f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<k<HeaderViewModel>> jVar13, j<DineCheckInCopyProvider> jVar14, j<CheckInActionsActivity> jVar15, j<k<DineCheckInActivityViewModel>> jVar16) {
        this.busProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.navigationListenerProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
        this.crashHelperProvider = jVar5;
        this.adobeNotificationTrackingHelperProvider = jVar6;
        this.androidInjectorProvider = jVar7;
        this.screenReporterProvider = jVar8;
        this.screenReporterLifecycleObserverProvider = jVar9;
        this.secretConfigProvider = jVar10;
        this.timeProvider = jVar11;
        this.navigationBarStrategyProvider = jVar12;
        this.headerViewModelFactoryProvider = jVar13;
        this.copyProvider = jVar14;
        this.actionsActivityProvider = jVar15;
        this.activityViewModelFactoryProvider = jVar16;
    }

    public static sk0.b<CheckInActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<com.disney.wdpro.analytics.k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<dagger.android.f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<k<HeaderViewModel>> jVar13, j<DineCheckInCopyProvider> jVar14, j<CheckInActionsActivity> jVar15, j<k<DineCheckInActivityViewModel>> jVar16) {
        return new CheckInActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16);
    }

    public static void injectActionsActivity(CheckInActivity checkInActivity, CheckInActionsActivity checkInActionsActivity) {
        checkInActivity.actionsActivity = checkInActionsActivity;
    }

    public static void injectActivityViewModelFactory(CheckInActivity checkInActivity, k<DineCheckInActivityViewModel> kVar) {
        checkInActivity.activityViewModelFactory = kVar;
    }

    public void injectMembers(CheckInActivity checkInActivity) {
        com.disney.wdpro.commons.e.e(checkInActivity, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.e.d(checkInActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.e.g(checkInActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.e.b(checkInActivity, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.e.f(checkInActivity, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.e.a(checkInActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        com.disney.wdpro.commons.e.c(checkInActivity, (dagger.android.f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.e.h(checkInActivity, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.e.i(checkInActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.e.j(checkInActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(checkInActivity, (x) this.timeProvider.get());
        g.a(checkInActivity, (i0) this.navigationBarStrategyProvider.get());
        BaseCheckInStackActivity_MembersInjector.injectHeaderViewModelFactory(checkInActivity, (k) this.headerViewModelFactoryProvider.get());
        BaseCheckInStackActivity_MembersInjector.injectCopyProvider(checkInActivity, (DineCheckInCopyProvider) this.copyProvider.get());
        injectActionsActivity(checkInActivity, (CheckInActionsActivity) this.actionsActivityProvider.get());
        injectActivityViewModelFactory(checkInActivity, (k) this.activityViewModelFactoryProvider.get());
    }
}
