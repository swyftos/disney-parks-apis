package com.disney.wdpro.opp.dine.mvvm.home.presentation;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.activities.m;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import im0.b;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class MobileOrderHomeActivity_MembersInjector implements b<MobileOrderHomeActivity> {
    private final j<vm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<y0> facilityConfigProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;
    private final j<com.disney.wdpro.fnb.commons.k<MobileOrderHomeViewModel>> viewModelFactoryProvider;

    private MobileOrderHomeActivity_MembersInjector(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<y0> jVar12, j<com.disney.wdpro.fnb.commons.k<MobileOrderHomeViewModel>> jVar13) {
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
        this.facilityConfigProvider = jVar12;
        this.viewModelFactoryProvider = jVar13;
    }

    public static b<MobileOrderHomeActivity> create(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<y0> jVar12, j<com.disney.wdpro.fnb.commons.k<MobileOrderHomeViewModel>> jVar13) {
        return new MobileOrderHomeActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static void injectFacilityConfig(MobileOrderHomeActivity mobileOrderHomeActivity, y0 y0Var) {
        mobileOrderHomeActivity.facilityConfig = y0Var;
    }

    public static void injectViewModelFactory(MobileOrderHomeActivity mobileOrderHomeActivity, com.disney.wdpro.fnb.commons.k<MobileOrderHomeViewModel> kVar) {
        mobileOrderHomeActivity.viewModelFactory = kVar;
    }

    public void injectMembers(MobileOrderHomeActivity mobileOrderHomeActivity) {
        e.e(mobileOrderHomeActivity, (StickyEventBus) this.busProvider.get());
        e.d(mobileOrderHomeActivity, (AuthenticationManager) this.authenticationManagerProvider.get());
        e.g(mobileOrderHomeActivity, (c.b) this.navigationListenerProvider.get());
        e.b(mobileOrderHomeActivity, (k) this.analyticsHelperProvider.get());
        e.f(mobileOrderHomeActivity, (o) this.crashHelperProvider.get());
        e.a(mobileOrderHomeActivity, (vm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(mobileOrderHomeActivity, (f) this.androidInjectorProvider.get());
        e.h(mobileOrderHomeActivity, (Optional) this.screenReporterProvider.get());
        e.i(mobileOrderHomeActivity, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(mobileOrderHomeActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        m.a(mobileOrderHomeActivity, (x) this.timeProvider.get());
        injectFacilityConfig(mobileOrderHomeActivity, (y0) this.facilityConfigProvider.get());
        injectViewModelFactory(mobileOrderHomeActivity, (com.disney.wdpro.fnb.commons.k) this.viewModelFactoryProvider.get());
    }
}
