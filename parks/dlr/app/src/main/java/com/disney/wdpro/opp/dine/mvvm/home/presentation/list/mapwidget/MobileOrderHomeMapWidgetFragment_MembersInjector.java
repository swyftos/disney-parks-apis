package com.disney.wdpro.opp.dine.mvvm.home.presentation.list.mapwidget;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.facilityui.maps.provider.i;
import com.disney.wdpro.facilityui.maps.q;
import com.disney.wdpro.support.permissions.a0;
import com.disney.wdpro.support.permissions.m;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import k70.g;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderHomeMapWidgetFragment_MembersInjector implements b<MobileOrderHomeMapWidgetFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<y0> facilityConfigProvider;
    private final j<g> launcherRegistrationProvider;
    private final j<l> locationMonitorProvider;
    private final j<m> locationSettingsProvider;
    private final j<no.b> mapPermissionLifecycleObserverFactoryProvider;
    private final j<i> mapProviderDelegateProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<a0> permissionsUtilProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.fnb.commons.k<MobileOrderHomeMapWidgetViewModel>> viewModelFactoryProvider;

    private MobileOrderHomeMapWidgetFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<y0> jVar9, j<l> jVar10, j<a0> jVar11, j<m> jVar12, j<g> jVar13, j<i> jVar14, j<no.b> jVar15, j<com.disney.wdpro.fnb.commons.k<MobileOrderHomeMapWidgetViewModel>> jVar16) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.facilityConfigProvider = jVar9;
        this.locationMonitorProvider = jVar10;
        this.permissionsUtilProvider = jVar11;
        this.locationSettingsProvider = jVar12;
        this.launcherRegistrationProvider = jVar13;
        this.mapProviderDelegateProvider = jVar14;
        this.mapPermissionLifecycleObserverFactoryProvider = jVar15;
        this.viewModelFactoryProvider = jVar16;
    }

    public static b<MobileOrderHomeMapWidgetFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<y0> jVar9, j<l> jVar10, j<a0> jVar11, j<m> jVar12, j<g> jVar13, j<i> jVar14, j<no.b> jVar15, j<com.disney.wdpro.fnb.commons.k<MobileOrderHomeMapWidgetViewModel>> jVar16) {
        return new MobileOrderHomeMapWidgetFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16);
    }

    public static void injectViewModelFactory(MobileOrderHomeMapWidgetFragment mobileOrderHomeMapWidgetFragment, com.disney.wdpro.fnb.commons.k<MobileOrderHomeMapWidgetViewModel> kVar) {
        mobileOrderHomeMapWidgetFragment.viewModelFactory = kVar;
    }

    public void injectMembers(MobileOrderHomeMapWidgetFragment mobileOrderHomeMapWidgetFragment) {
        com.disney.wdpro.commons.g.d(mobileOrderHomeMapWidgetFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(mobileOrderHomeMapWidgetFragment, (k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(mobileOrderHomeMapWidgetFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(mobileOrderHomeMapWidgetFragment, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(mobileOrderHomeMapWidgetFragment, (c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(mobileOrderHomeMapWidgetFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(mobileOrderHomeMapWidgetFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(mobileOrderHomeMapWidgetFragment, (f) this.androidInjectorProvider.get());
        q.a(mobileOrderHomeMapWidgetFragment, (y0) this.facilityConfigProvider.get());
        q.c(mobileOrderHomeMapWidgetFragment, (l) this.locationMonitorProvider.get());
        q.e(mobileOrderHomeMapWidgetFragment, (a0) this.permissionsUtilProvider.get());
        q.d(mobileOrderHomeMapWidgetFragment, (m) this.locationSettingsProvider.get());
        q.b(mobileOrderHomeMapWidgetFragment, (g) this.launcherRegistrationProvider.get());
        com.disney.wdpro.facilityui.maps.g.b(mobileOrderHomeMapWidgetFragment, (i) this.mapProviderDelegateProvider.get());
        com.disney.wdpro.facilityui.maps.g.a(mobileOrderHomeMapWidgetFragment, (no.b) this.mapPermissionLifecycleObserverFactoryProvider.get());
        injectViewModelFactory(mobileOrderHomeMapWidgetFragment, (com.disney.wdpro.fnb.commons.k) this.viewModelFactoryProvider.get());
    }
}
