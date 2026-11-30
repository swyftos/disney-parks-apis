package com.disney.wdpro.general_ticket_sales_ui.activities;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.base_sales_ui_lib.activities.SalesActivity_MembersInjector;
import com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager;
import com.disney.wdpro.bookingservices.model.CommerceCheckoutEnvironment;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UnifiedCheckoutSecretConfig;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.general_ticket_sales_ui.helpers.SalesConfigurationHelper;
import com.disney.wdpro.general_ticket_sales_ui.helpers.TicketOrderItemHelper;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.disney.wdpro.ticket_sales_managers.util.CommerceCheckoutMaxPassIntentProvider;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class DLRTicketSalesActivity_MembersInjector implements sk0.b<DLRTicketSalesActivity> {
    private final j<com.disney.wdpro.analytics.a> abTestingHelperProvider;
    private final j<cm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<CommerceCheckoutEnvironment> commerceCheckoutEnvironmentProvider;
    private final j<CommerceCheckoutMaxPassIntentProvider> commerceCheckoutMaxPassIntentProvider;
    private final j<CommerceHybridConfiguration> commerceHybridConfigurationProvider;
    private final j<o> crashHelperProvider;
    private final j<GlobalResourceManager> globalResourceManagerProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<n> parkAppConfigurationProvider;
    private final j<ProfileConfiguration> profileConfigurationProvider;
    private final j<ProfileManager> profileManagerProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<ResidentOfferManager> residentOfferManagerProvider;
    private final j<SalesConfigurationHelper> salesConfigurationHelperProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<TicketOrderItemHelper> ticketOrderItemHelperProvider;
    private final j<x> timeProvider;
    private final j<UnifiedCheckoutSecretConfig> unifiedCheckoutSecretConfigProvider;
    private final j<UniversalCheckoutDataManager> universalCheckoutDataManagerProvider;

    private DLRTicketSalesActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<n> jVar13, j<RemoteConfiguration> jVar14, j<com.disney.wdpro.commons.utils.a> jVar15, j<CommerceHybridConfiguration> jVar16, j<GlobalResourceManager> jVar17, j<UnifiedCheckoutSecretConfig> jVar18, j<UniversalCheckoutDataManager> jVar19, j<ProfileConfiguration> jVar20, j<com.disney.wdpro.analytics.a> jVar21, j<ProfileManager> jVar22, j<ResidentOfferManager> jVar23, j<CommerceCheckoutMaxPassIntentProvider> jVar24, j<CommerceCheckoutEnvironment> jVar25, j<TicketOrderItemHelper> jVar26, j<SalesConfigurationHelper> jVar27) {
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
        this.parkAppConfigurationProvider = jVar13;
        this.remoteConfigurationProvider = jVar14;
        this.appVersionUtilsProvider = jVar15;
        this.commerceHybridConfigurationProvider = jVar16;
        this.globalResourceManagerProvider = jVar17;
        this.unifiedCheckoutSecretConfigProvider = jVar18;
        this.universalCheckoutDataManagerProvider = jVar19;
        this.profileConfigurationProvider = jVar20;
        this.abTestingHelperProvider = jVar21;
        this.profileManagerProvider = jVar22;
        this.residentOfferManagerProvider = jVar23;
        this.commerceCheckoutMaxPassIntentProvider = jVar24;
        this.commerceCheckoutEnvironmentProvider = jVar25;
        this.ticketOrderItemHelperProvider = jVar26;
        this.salesConfigurationHelperProvider = jVar27;
    }

    public static sk0.b<DLRTicketSalesActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<n> jVar13, j<RemoteConfiguration> jVar14, j<com.disney.wdpro.commons.utils.a> jVar15, j<CommerceHybridConfiguration> jVar16, j<GlobalResourceManager> jVar17, j<UnifiedCheckoutSecretConfig> jVar18, j<UniversalCheckoutDataManager> jVar19, j<ProfileConfiguration> jVar20, j<com.disney.wdpro.analytics.a> jVar21, j<ProfileManager> jVar22, j<ResidentOfferManager> jVar23, j<CommerceCheckoutMaxPassIntentProvider> jVar24, j<CommerceCheckoutEnvironment> jVar25, j<TicketOrderItemHelper> jVar26, j<SalesConfigurationHelper> jVar27) {
        return new DLRTicketSalesActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21, jVar22, jVar23, jVar24, jVar25, jVar26, jVar27);
    }

    public static void injectSalesConfigurationHelper(DLRTicketSalesActivity dLRTicketSalesActivity, SalesConfigurationHelper salesConfigurationHelper) {
        dLRTicketSalesActivity.salesConfigurationHelper = salesConfigurationHelper;
    }

    public static void injectTicketOrderItemHelper(DLRTicketSalesActivity dLRTicketSalesActivity, TicketOrderItemHelper ticketOrderItemHelper) {
        dLRTicketSalesActivity.ticketOrderItemHelper = ticketOrderItemHelper;
    }

    public void injectMembers(DLRTicketSalesActivity dLRTicketSalesActivity) {
        e.e(dLRTicketSalesActivity, (StickyEventBus) this.busProvider.get());
        e.d(dLRTicketSalesActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        e.g(dLRTicketSalesActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        e.b(dLRTicketSalesActivity, (k) this.analyticsHelperProvider.get());
        e.f(dLRTicketSalesActivity, (o) this.crashHelperProvider.get());
        e.a(dLRTicketSalesActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(dLRTicketSalesActivity, (f) this.androidInjectorProvider.get());
        e.h(dLRTicketSalesActivity, (Optional) this.screenReporterProvider.get());
        e.i(dLRTicketSalesActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(dLRTicketSalesActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(dLRTicketSalesActivity, (x) this.timeProvider.get());
        g.a(dLRTicketSalesActivity, (i0) this.navigationBarStrategyProvider.get());
        SalesActivity_MembersInjector.injectParkAppConfiguration(dLRTicketSalesActivity, (n) this.parkAppConfigurationProvider.get());
        SalesActivity_MembersInjector.injectRemoteConfiguration(dLRTicketSalesActivity, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        SalesActivity_MembersInjector.injectAppVersionUtils(dLRTicketSalesActivity, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
        SalesActivity_MembersInjector.injectCommerceHybridConfiguration(dLRTicketSalesActivity, (CommerceHybridConfiguration) this.commerceHybridConfigurationProvider.get());
        SalesActivity_MembersInjector.injectGlobalResourceManager(dLRTicketSalesActivity, (GlobalResourceManager) this.globalResourceManagerProvider.get());
        SalesActivity_MembersInjector.injectUnifiedCheckoutSecretConfig(dLRTicketSalesActivity, (UnifiedCheckoutSecretConfig) this.unifiedCheckoutSecretConfigProvider.get());
        SalesActivity_MembersInjector.injectUniversalCheckoutDataManager(dLRTicketSalesActivity, (UniversalCheckoutDataManager) this.universalCheckoutDataManagerProvider.get());
        SalesActivity_MembersInjector.injectProfileConfiguration(dLRTicketSalesActivity, (ProfileConfiguration) this.profileConfigurationProvider.get());
        SalesActivity_MembersInjector.injectAbTestingHelper(dLRTicketSalesActivity, (com.disney.wdpro.analytics.a) this.abTestingHelperProvider.get());
        SalesActivity_MembersInjector.injectProfileManager(dLRTicketSalesActivity, (ProfileManager) this.profileManagerProvider.get());
        GeneralTicketSalesActivity_MembersInjector.injectResidentOfferManager(dLRTicketSalesActivity, (ResidentOfferManager) this.residentOfferManagerProvider.get());
        GeneralTicketSalesActivity_MembersInjector.injectCommerceCheckoutMaxPassIntentProvider(dLRTicketSalesActivity, (CommerceCheckoutMaxPassIntentProvider) this.commerceCheckoutMaxPassIntentProvider.get());
        GeneralTicketSalesActivity_MembersInjector.injectCommerceCheckoutEnvironment(dLRTicketSalesActivity, (CommerceCheckoutEnvironment) this.commerceCheckoutEnvironmentProvider.get());
        injectTicketOrderItemHelper(dLRTicketSalesActivity, (TicketOrderItemHelper) this.ticketOrderItemHelperProvider.get());
        injectSalesConfigurationHelper(dLRTicketSalesActivity, (SalesConfigurationHelper) this.salesConfigurationHelperProvider.get());
    }
}
