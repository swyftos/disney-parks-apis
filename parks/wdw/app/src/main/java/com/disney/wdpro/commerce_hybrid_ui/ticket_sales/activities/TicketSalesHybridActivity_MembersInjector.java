package com.disney.wdpro.commerce_hybrid_ui.ticket_sales.activities;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridEnvironment;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import im0.b;
import java.util.Optional;
import jm0.j;
import vm.a;

/* JADX INFO: loaded from: classes35.dex */
public final class TicketSalesHybridActivity_MembersInjector implements b<TicketSalesHybridActivity> {
    private final j<a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<ProfileConfiguration> profileConfigurationProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<CommerceHybridEnvironment> ticketSalesAndroidHybridEnvironmentProvider;
    private final j<x> timeProvider;
    private final j<UniversalCheckoutDataManager> universalCheckoutDataManagerProvider;

    private TicketSalesHybridActivity_MembersInjector(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<RemoteConfiguration> jVar13, j<com.disney.wdpro.commons.utils.a> jVar14, j<ProfileConfiguration> jVar15, j<UniversalCheckoutDataManager> jVar16, j<CommerceHybridEnvironment> jVar17) {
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
        this.profileConfigurationProvider = jVar15;
        this.universalCheckoutDataManagerProvider = jVar16;
        this.ticketSalesAndroidHybridEnvironmentProvider = jVar17;
    }

    public static b<TicketSalesHybridActivity> create(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<RemoteConfiguration> jVar13, j<com.disney.wdpro.commons.utils.a> jVar14, j<ProfileConfiguration> jVar15, j<UniversalCheckoutDataManager> jVar16, j<CommerceHybridEnvironment> jVar17) {
        return new TicketSalesHybridActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17);
    }

    public static void injectAppVersionUtils(TicketSalesHybridActivity ticketSalesHybridActivity, com.disney.wdpro.commons.utils.a aVar) {
        ticketSalesHybridActivity.appVersionUtils = aVar;
    }

    public static void injectProfileConfiguration(TicketSalesHybridActivity ticketSalesHybridActivity, ProfileConfiguration profileConfiguration) {
        ticketSalesHybridActivity.profileConfiguration = profileConfiguration;
    }

    public static void injectRemoteConfiguration(TicketSalesHybridActivity ticketSalesHybridActivity, RemoteConfiguration remoteConfiguration) {
        ticketSalesHybridActivity.remoteConfiguration = remoteConfiguration;
    }

    public static void injectTicketSalesAndroidHybridEnvironment(TicketSalesHybridActivity ticketSalesHybridActivity, CommerceHybridEnvironment commerceHybridEnvironment) {
        ticketSalesHybridActivity.ticketSalesAndroidHybridEnvironment = commerceHybridEnvironment;
    }

    public static void injectUniversalCheckoutDataManager(TicketSalesHybridActivity ticketSalesHybridActivity, UniversalCheckoutDataManager universalCheckoutDataManager) {
        ticketSalesHybridActivity.universalCheckoutDataManager = universalCheckoutDataManager;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void injectMembers(TicketSalesHybridActivity ticketSalesHybridActivity) {
        e.e(ticketSalesHybridActivity, (StickyEventBus) this.busProvider.get());
        e.d(ticketSalesHybridActivity, (AuthenticationManager) this.authenticationManagerProvider.get());
        e.g(ticketSalesHybridActivity, (c.b) this.navigationListenerProvider.get());
        e.b(ticketSalesHybridActivity, (k) this.analyticsHelperProvider.get());
        e.f(ticketSalesHybridActivity, (o) this.crashHelperProvider.get());
        e.a(ticketSalesHybridActivity, (a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(ticketSalesHybridActivity, (f) this.androidInjectorProvider.get());
        e.h(ticketSalesHybridActivity, (Optional) this.screenReporterProvider.get());
        e.i(ticketSalesHybridActivity, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(ticketSalesHybridActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(ticketSalesHybridActivity, (x) this.timeProvider.get());
        g.a(ticketSalesHybridActivity, (i0) this.navigationBarStrategyProvider.get());
        injectRemoteConfiguration(ticketSalesHybridActivity, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        injectAppVersionUtils(ticketSalesHybridActivity, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
        injectProfileConfiguration(ticketSalesHybridActivity, (ProfileConfiguration) this.profileConfigurationProvider.get());
        injectUniversalCheckoutDataManager(ticketSalesHybridActivity, (UniversalCheckoutDataManager) this.universalCheckoutDataManagerProvider.get());
        injectTicketSalesAndroidHybridEnvironment(ticketSalesHybridActivity, (CommerceHybridEnvironment) this.ticketSalesAndroidHybridEnvironmentProvider.get());
    }
}
