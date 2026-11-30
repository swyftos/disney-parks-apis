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
public final class GeneralTicketSalesActivity_MembersInjector implements sk0.b<GeneralTicketSalesActivity> {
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
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;
    private final j<UnifiedCheckoutSecretConfig> unifiedCheckoutSecretConfigProvider;
    private final j<UniversalCheckoutDataManager> universalCheckoutDataManagerProvider;

    private GeneralTicketSalesActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<n> jVar13, j<RemoteConfiguration> jVar14, j<com.disney.wdpro.commons.utils.a> jVar15, j<CommerceHybridConfiguration> jVar16, j<GlobalResourceManager> jVar17, j<UnifiedCheckoutSecretConfig> jVar18, j<UniversalCheckoutDataManager> jVar19, j<ProfileConfiguration> jVar20, j<com.disney.wdpro.analytics.a> jVar21, j<ProfileManager> jVar22, j<ResidentOfferManager> jVar23, j<CommerceCheckoutMaxPassIntentProvider> jVar24, j<CommerceCheckoutEnvironment> jVar25) {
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
    }

    public static sk0.b<GeneralTicketSalesActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<n> jVar13, j<RemoteConfiguration> jVar14, j<com.disney.wdpro.commons.utils.a> jVar15, j<CommerceHybridConfiguration> jVar16, j<GlobalResourceManager> jVar17, j<UnifiedCheckoutSecretConfig> jVar18, j<UniversalCheckoutDataManager> jVar19, j<ProfileConfiguration> jVar20, j<com.disney.wdpro.analytics.a> jVar21, j<ProfileManager> jVar22, j<ResidentOfferManager> jVar23, j<CommerceCheckoutMaxPassIntentProvider> jVar24, j<CommerceCheckoutEnvironment> jVar25) {
        return new GeneralTicketSalesActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21, jVar22, jVar23, jVar24, jVar25);
    }

    public static void injectCommerceCheckoutEnvironment(GeneralTicketSalesActivity generalTicketSalesActivity, CommerceCheckoutEnvironment commerceCheckoutEnvironment) {
        generalTicketSalesActivity.commerceCheckoutEnvironment = commerceCheckoutEnvironment;
    }

    public static void injectCommerceCheckoutMaxPassIntentProvider(GeneralTicketSalesActivity generalTicketSalesActivity, CommerceCheckoutMaxPassIntentProvider commerceCheckoutMaxPassIntentProvider) {
        generalTicketSalesActivity.commerceCheckoutMaxPassIntentProvider = commerceCheckoutMaxPassIntentProvider;
    }

    public static void injectResidentOfferManager(GeneralTicketSalesActivity generalTicketSalesActivity, ResidentOfferManager residentOfferManager) {
        generalTicketSalesActivity.residentOfferManager = residentOfferManager;
    }

    public void injectMembers(GeneralTicketSalesActivity generalTicketSalesActivity) {
        e.e(generalTicketSalesActivity, (StickyEventBus) this.busProvider.get());
        e.d(generalTicketSalesActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        e.g(generalTicketSalesActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        e.b(generalTicketSalesActivity, (k) this.analyticsHelperProvider.get());
        e.f(generalTicketSalesActivity, (o) this.crashHelperProvider.get());
        e.a(generalTicketSalesActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(generalTicketSalesActivity, (f) this.androidInjectorProvider.get());
        e.h(generalTicketSalesActivity, (Optional) this.screenReporterProvider.get());
        e.i(generalTicketSalesActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(generalTicketSalesActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(generalTicketSalesActivity, (x) this.timeProvider.get());
        g.a(generalTicketSalesActivity, (i0) this.navigationBarStrategyProvider.get());
        SalesActivity_MembersInjector.injectParkAppConfiguration(generalTicketSalesActivity, (n) this.parkAppConfigurationProvider.get());
        SalesActivity_MembersInjector.injectRemoteConfiguration(generalTicketSalesActivity, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        SalesActivity_MembersInjector.injectAppVersionUtils(generalTicketSalesActivity, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
        SalesActivity_MembersInjector.injectCommerceHybridConfiguration(generalTicketSalesActivity, (CommerceHybridConfiguration) this.commerceHybridConfigurationProvider.get());
        SalesActivity_MembersInjector.injectGlobalResourceManager(generalTicketSalesActivity, (GlobalResourceManager) this.globalResourceManagerProvider.get());
        SalesActivity_MembersInjector.injectUnifiedCheckoutSecretConfig(generalTicketSalesActivity, (UnifiedCheckoutSecretConfig) this.unifiedCheckoutSecretConfigProvider.get());
        SalesActivity_MembersInjector.injectUniversalCheckoutDataManager(generalTicketSalesActivity, (UniversalCheckoutDataManager) this.universalCheckoutDataManagerProvider.get());
        SalesActivity_MembersInjector.injectProfileConfiguration(generalTicketSalesActivity, (ProfileConfiguration) this.profileConfigurationProvider.get());
        SalesActivity_MembersInjector.injectAbTestingHelper(generalTicketSalesActivity, (com.disney.wdpro.analytics.a) this.abTestingHelperProvider.get());
        SalesActivity_MembersInjector.injectProfileManager(generalTicketSalesActivity, (ProfileManager) this.profileManagerProvider.get());
        injectResidentOfferManager(generalTicketSalesActivity, (ResidentOfferManager) this.residentOfferManagerProvider.get());
        injectCommerceCheckoutMaxPassIntentProvider(generalTicketSalesActivity, (CommerceCheckoutMaxPassIntentProvider) this.commerceCheckoutMaxPassIntentProvider.get());
        injectCommerceCheckoutEnvironment(generalTicketSalesActivity, (CommerceCheckoutEnvironment) this.commerceCheckoutEnvironmentProvider.get());
    }
}
