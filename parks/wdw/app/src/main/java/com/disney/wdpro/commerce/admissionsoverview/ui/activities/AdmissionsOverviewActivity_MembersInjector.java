package com.disney.wdpro.commerce.admissionsoverview.ui.activities;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commerce.admissionsoverview.AdmissionOverviewConfiguration;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.h;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import im0.b;
import java.util.Optional;
import jm0.j;
import vm.a;

/* JADX INFO: loaded from: classes35.dex */
public final class AdmissionsOverviewActivity_MembersInjector implements b<AdmissionsOverviewActivity> {
    private final j<AdmissionOverviewConfiguration> admissionOverviewConfigurationProvider;
    private final j<a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<n> parkAppConfigurationProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<h> ticketSalesAvailabilityProvider;
    private final j<x> timeProvider;

    private AdmissionsOverviewActivity_MembersInjector(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<AdmissionOverviewConfiguration> jVar13, j<n> jVar14, j<h> jVar15) {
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
        this.admissionOverviewConfigurationProvider = jVar13;
        this.parkAppConfigurationProvider = jVar14;
        this.ticketSalesAvailabilityProvider = jVar15;
    }

    public static b<AdmissionsOverviewActivity> create(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<AdmissionOverviewConfiguration> jVar13, j<n> jVar14, j<h> jVar15) {
        return new AdmissionsOverviewActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15);
    }

    public static void injectAdmissionOverviewConfiguration(AdmissionsOverviewActivity admissionsOverviewActivity, AdmissionOverviewConfiguration admissionOverviewConfiguration) {
        admissionsOverviewActivity.admissionOverviewConfiguration = admissionOverviewConfiguration;
    }

    public static void injectParkAppConfiguration(AdmissionsOverviewActivity admissionsOverviewActivity, n nVar) {
        admissionsOverviewActivity.parkAppConfiguration = nVar;
    }

    public static void injectTicketSalesAvailability(AdmissionsOverviewActivity admissionsOverviewActivity, h hVar) {
        admissionsOverviewActivity.ticketSalesAvailability = hVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void injectMembers(AdmissionsOverviewActivity admissionsOverviewActivity) {
        e.e(admissionsOverviewActivity, (StickyEventBus) this.busProvider.get());
        e.d(admissionsOverviewActivity, (AuthenticationManager) this.authenticationManagerProvider.get());
        e.g(admissionsOverviewActivity, (c.b) this.navigationListenerProvider.get());
        e.b(admissionsOverviewActivity, (k) this.analyticsHelperProvider.get());
        e.f(admissionsOverviewActivity, (o) this.crashHelperProvider.get());
        e.a(admissionsOverviewActivity, (a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(admissionsOverviewActivity, (f) this.androidInjectorProvider.get());
        e.h(admissionsOverviewActivity, (Optional) this.screenReporterProvider.get());
        e.i(admissionsOverviewActivity, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(admissionsOverviewActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(admissionsOverviewActivity, (x) this.timeProvider.get());
        g.a(admissionsOverviewActivity, (i0) this.navigationBarStrategyProvider.get());
        injectAdmissionOverviewConfiguration(admissionsOverviewActivity, (AdmissionOverviewConfiguration) this.admissionOverviewConfigurationProvider.get());
        injectParkAppConfiguration(admissionsOverviewActivity, (n) this.parkAppConfigurationProvider.get());
        injectTicketSalesAvailability(admissionsOverviewActivity, (h) this.ticketSalesAvailabilityProvider.get());
    }
}
