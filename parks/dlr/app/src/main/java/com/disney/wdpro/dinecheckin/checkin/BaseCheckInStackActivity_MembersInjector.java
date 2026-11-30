package com.disney.wdpro.dinecheckin.checkin;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.dine.header.HeaderViewModel;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class BaseCheckInStackActivity_MembersInjector implements sk0.b<BaseCheckInStackActivity> {
    private final j<cm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<dagger.android.f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<DineCheckInCopyProvider> copyProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.fnb.commons.k<HeaderViewModel>> headerViewModelFactoryProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;

    private BaseCheckInStackActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<dagger.android.f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<com.disney.wdpro.fnb.commons.k<HeaderViewModel>> jVar13, j<DineCheckInCopyProvider> jVar14) {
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
    }

    public static sk0.b<BaseCheckInStackActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<dagger.android.f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<com.disney.wdpro.fnb.commons.k<HeaderViewModel>> jVar13, j<DineCheckInCopyProvider> jVar14) {
        return new BaseCheckInStackActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14);
    }

    public static void injectCopyProvider(BaseCheckInStackActivity baseCheckInStackActivity, DineCheckInCopyProvider dineCheckInCopyProvider) {
        baseCheckInStackActivity.copyProvider = dineCheckInCopyProvider;
    }

    public static void injectHeaderViewModelFactory(BaseCheckInStackActivity baseCheckInStackActivity, com.disney.wdpro.fnb.commons.k<HeaderViewModel> kVar) {
        baseCheckInStackActivity.headerViewModelFactory = kVar;
    }

    public void injectMembers(BaseCheckInStackActivity baseCheckInStackActivity) {
        com.disney.wdpro.commons.e.e(baseCheckInStackActivity, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.e.d(baseCheckInStackActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.e.g(baseCheckInStackActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.e.b(baseCheckInStackActivity, (k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.e.f(baseCheckInStackActivity, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.e.a(baseCheckInStackActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        com.disney.wdpro.commons.e.c(baseCheckInStackActivity, (dagger.android.f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.e.h(baseCheckInStackActivity, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.e.i(baseCheckInStackActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.e.j(baseCheckInStackActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(baseCheckInStackActivity, (x) this.timeProvider.get());
        g.a(baseCheckInStackActivity, (i0) this.navigationBarStrategyProvider.get());
        injectHeaderViewModelFactory(baseCheckInStackActivity, (com.disney.wdpro.fnb.commons.k) this.headerViewModelFactoryProvider.get());
        injectCopyProvider(baseCheckInStackActivity, (DineCheckInCopyProvider) this.copyProvider.get());
    }
}
