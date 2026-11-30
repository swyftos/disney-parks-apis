package com.disney.hkdlreservation.activities;

import com.disney.hkdlprofile.HKDLProfileConfiguration;
import com.disney.hkdlprofile.model.HKDLProfileEnvironment;
import com.disney.wdpro.commons.settings.SecretConfig;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import qm.n;
import s70.i0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class ReservationHybridWebViewActivity_MembersInjector implements bl0.b<ReservationHybridWebViewActivity> {
    private final dl0.j<ko.a> adobeNotificationTrackingHelperProvider;
    private final dl0.j<qm.j> analyticsHelperProvider;
    private final dl0.j<cl0.f<Object>> androidInjectorProvider;
    private final dl0.j<AuthenticationManager> authenticationManagerProvider;
    private final dl0.j<StickyEventBus> busProvider;
    private final dl0.j<n> crashHelperProvider;
    private final dl0.j<HKDLProfileConfiguration> hkdlProfileConfigurationProvider;
    private final dl0.j<HKDLProfileEnvironment> hkdlProfileEnvironmentProvider;
    private final dl0.j<i0> navigationBarStrategyProvider;
    private final dl0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final dl0.j<zo.c> screenReporterLifecycleObserverProvider;
    private final dl0.j<Optional<zo.b>> screenReporterProvider;
    private final dl0.j<SecretConfig> secretConfigProvider;
    private final dl0.j<x> timeProvider;

    private ReservationHybridWebViewActivity_MembersInjector(dl0.j<StickyEventBus> jVar, dl0.j<AuthenticationManager> jVar2, dl0.j<com.disney.wdpro.aligator.c.b> jVar3, dl0.j<qm.j> jVar4, dl0.j<n> jVar5, dl0.j<ko.a> jVar6, dl0.j<cl0.f<Object>> jVar7, dl0.j<Optional<zo.b>> jVar8, dl0.j<zo.c> jVar9, dl0.j<SecretConfig> jVar10, dl0.j<x> jVar11, dl0.j<i0> jVar12, dl0.j<HKDLProfileEnvironment> jVar13, dl0.j<HKDLProfileConfiguration> jVar14) {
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
        this.hkdlProfileEnvironmentProvider = jVar13;
        this.hkdlProfileConfigurationProvider = jVar14;
    }

    public static bl0.b<ReservationHybridWebViewActivity> create(dl0.j<StickyEventBus> jVar, dl0.j<AuthenticationManager> jVar2, dl0.j<com.disney.wdpro.aligator.c.b> jVar3, dl0.j<qm.j> jVar4, dl0.j<n> jVar5, dl0.j<ko.a> jVar6, dl0.j<cl0.f<Object>> jVar7, dl0.j<Optional<zo.b>> jVar8, dl0.j<zo.c> jVar9, dl0.j<SecretConfig> jVar10, dl0.j<x> jVar11, dl0.j<i0> jVar12, dl0.j<HKDLProfileEnvironment> jVar13, dl0.j<HKDLProfileConfiguration> jVar14) {
        return new ReservationHybridWebViewActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14);
    }

    public static void injectHkdlProfileConfiguration(ReservationHybridWebViewActivity reservationHybridWebViewActivity, HKDLProfileConfiguration hKDLProfileConfiguration) {
        reservationHybridWebViewActivity.hkdlProfileConfiguration = hKDLProfileConfiguration;
    }

    public static void injectHkdlProfileEnvironment(ReservationHybridWebViewActivity reservationHybridWebViewActivity, HKDLProfileEnvironment hKDLProfileEnvironment) {
        reservationHybridWebViewActivity.hkdlProfileEnvironment = hKDLProfileEnvironment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void injectMembers(ReservationHybridWebViewActivity reservationHybridWebViewActivity) {
        com.disney.wdpro.commons.e.e(reservationHybridWebViewActivity, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.e.d(reservationHybridWebViewActivity, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.e.g(reservationHybridWebViewActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.e.b(reservationHybridWebViewActivity, (qm.j) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.e.f(reservationHybridWebViewActivity, (n) this.crashHelperProvider.get());
        com.disney.wdpro.commons.e.a(reservationHybridWebViewActivity, (ko.a) this.adobeNotificationTrackingHelperProvider.get());
        com.disney.wdpro.commons.e.c(reservationHybridWebViewActivity, (cl0.f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.e.h(reservationHybridWebViewActivity, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.e.i(reservationHybridWebViewActivity, (zo.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.e.j(reservationHybridWebViewActivity, (SecretConfig) this.secretConfigProvider.get());
        com.disney.wdpro.support.activities.e.b(reservationHybridWebViewActivity, (x) this.timeProvider.get());
        com.disney.wdpro.support.activities.e.a(reservationHybridWebViewActivity, (i0) this.navigationBarStrategyProvider.get());
        injectHkdlProfileEnvironment(reservationHybridWebViewActivity, (HKDLProfileEnvironment) this.hkdlProfileEnvironmentProvider.get());
        injectHkdlProfileConfiguration(reservationHybridWebViewActivity, (HKDLProfileConfiguration) this.hkdlProfileConfigurationProvider.get());
    }
}
