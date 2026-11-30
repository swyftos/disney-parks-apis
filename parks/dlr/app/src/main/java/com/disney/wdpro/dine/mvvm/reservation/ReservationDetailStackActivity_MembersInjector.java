package com.disney.wdpro.dine.mvvm.reservation;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.mvvm.common.view.DineFoundationActivity_MembersInjector;
import com.disney.wdpro.dine.mvvm.common.viewmodel.CommonActivityViewModel;
import com.disney.wdpro.dinecheckin.dine.header.HeaderViewModel;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ReservationDetailStackActivity_MembersInjector implements sk0.b<ReservationDetailStackActivity> {
    private final j<cm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<com.disney.wdpro.fnb.commons.k<CommonActivityViewModel>> commonActivityViewModelFactoryProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.fnb.commons.k<HeaderViewModel>> headerViewModelFactoryProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<com.disney.wdpro.fnb.commons.k<ReservationDetailActivityViewModel>> reservationDetailActivityViewModelFactoryProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;

    private ReservationDetailStackActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<RemoteConfiguration> jVar13, j<com.disney.wdpro.commons.utils.a> jVar14, j<com.disney.wdpro.fnb.commons.k<HeaderViewModel>> jVar15, j<com.disney.wdpro.fnb.commons.k<CommonActivityViewModel>> jVar16, j<com.disney.wdpro.fnb.commons.k<ReservationDetailActivityViewModel>> jVar17) {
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
        this.remoteConfigurationProvider = jVar13;
        this.appVersionUtilsProvider = jVar14;
        this.headerViewModelFactoryProvider = jVar15;
        this.commonActivityViewModelFactoryProvider = jVar16;
        this.reservationDetailActivityViewModelFactoryProvider = jVar17;
    }

    public static sk0.b<ReservationDetailStackActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<RemoteConfiguration> jVar13, j<com.disney.wdpro.commons.utils.a> jVar14, j<com.disney.wdpro.fnb.commons.k<HeaderViewModel>> jVar15, j<com.disney.wdpro.fnb.commons.k<CommonActivityViewModel>> jVar16, j<com.disney.wdpro.fnb.commons.k<ReservationDetailActivityViewModel>> jVar17) {
        return new ReservationDetailStackActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17);
    }

    public static void injectReservationDetailActivityViewModelFactory(ReservationDetailStackActivity reservationDetailStackActivity, com.disney.wdpro.fnb.commons.k<ReservationDetailActivityViewModel> kVar) {
        reservationDetailStackActivity.reservationDetailActivityViewModelFactory = kVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void injectMembers(ReservationDetailStackActivity reservationDetailStackActivity) {
        e.e(reservationDetailStackActivity, (StickyEventBus) this.busProvider.get());
        e.d(reservationDetailStackActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        e.g(reservationDetailStackActivity, (c.b) this.navigationListenerProvider.get());
        e.b(reservationDetailStackActivity, (k) this.analyticsHelperProvider.get());
        e.f(reservationDetailStackActivity, (o) this.crashHelperProvider.get());
        e.a(reservationDetailStackActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(reservationDetailStackActivity, (f) this.androidInjectorProvider.get());
        e.h(reservationDetailStackActivity, (Optional) this.screenReporterProvider.get());
        e.i(reservationDetailStackActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(reservationDetailStackActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(reservationDetailStackActivity, (x) this.timeProvider.get());
        g.a(reservationDetailStackActivity, (i0) this.navigationBarStrategyProvider.get());
        DineFoundationActivity_MembersInjector.injectRemoteConfiguration(reservationDetailStackActivity, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        DineFoundationActivity_MembersInjector.injectAppVersionUtils(reservationDetailStackActivity, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
        DineFoundationActivity_MembersInjector.injectHeaderViewModelFactory(reservationDetailStackActivity, (com.disney.wdpro.fnb.commons.k) this.headerViewModelFactoryProvider.get());
        DineFoundationActivity_MembersInjector.injectCommonActivityViewModelFactory(reservationDetailStackActivity, (com.disney.wdpro.fnb.commons.k) this.commonActivityViewModelFactoryProvider.get());
        injectReservationDetailActivityViewModelFactory(reservationDetailStackActivity, (com.disney.wdpro.fnb.commons.k) this.reservationDetailActivityViewModelFactoryProvider.get());
    }
}
