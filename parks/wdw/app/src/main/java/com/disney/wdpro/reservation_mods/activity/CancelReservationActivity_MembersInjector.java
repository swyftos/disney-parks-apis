package com.disney.wdpro.reservation_mods.activity;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.reservation_mods.presenter.CancelReservationPresenter;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import im0.b;
import java.util.Optional;
import jm0.j;
import vm.a;

/* JADX INFO: loaded from: classes26.dex */
public final class CancelReservationActivity_MembersInjector implements b<CancelReservationActivity> {
    private final j<a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<CancelReservationPresenter> presenterProvider;
    private final j<ProfileConfiguration> profileConfigurationProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;

    private CancelReservationActivity_MembersInjector(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<CancelReservationPresenter> jVar13, j<ProfileConfiguration> jVar14) {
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
        this.presenterProvider = jVar13;
        this.profileConfigurationProvider = jVar14;
    }

    public static b<CancelReservationActivity> create(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<CancelReservationPresenter> jVar13, j<ProfileConfiguration> jVar14) {
        return new CancelReservationActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14);
    }

    public static void injectPresenter(CancelReservationActivity cancelReservationActivity, CancelReservationPresenter cancelReservationPresenter) {
        cancelReservationActivity.presenter = cancelReservationPresenter;
    }

    public static void injectProfileConfiguration(CancelReservationActivity cancelReservationActivity, ProfileConfiguration profileConfiguration) {
        cancelReservationActivity.profileConfiguration = profileConfiguration;
    }

    public void injectMembers(CancelReservationActivity cancelReservationActivity) {
        e.e(cancelReservationActivity, (StickyEventBus) this.busProvider.get());
        e.d(cancelReservationActivity, (AuthenticationManager) this.authenticationManagerProvider.get());
        e.g(cancelReservationActivity, (c.b) this.navigationListenerProvider.get());
        e.b(cancelReservationActivity, (k) this.analyticsHelperProvider.get());
        e.f(cancelReservationActivity, (o) this.crashHelperProvider.get());
        e.a(cancelReservationActivity, (a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(cancelReservationActivity, (f) this.androidInjectorProvider.get());
        e.h(cancelReservationActivity, (Optional) this.screenReporterProvider.get());
        e.i(cancelReservationActivity, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(cancelReservationActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(cancelReservationActivity, (x) this.timeProvider.get());
        g.a(cancelReservationActivity, (i0) this.navigationBarStrategyProvider.get());
        injectPresenter(cancelReservationActivity, (CancelReservationPresenter) this.presenterProvider.get());
        injectProfileConfiguration(cancelReservationActivity, (ProfileConfiguration) this.profileConfigurationProvider.get());
    }
}
