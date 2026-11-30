package com.disney.wdpro.ticketcommerce.mvp.presenters;

import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UnifiedCheckoutSecretConfig;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.mvp.interactors.KConfigureTicketsInteractor;
import com.disney.wdpro.ticketcommerce.mvp.interactors.ResidentOfferConfigureTicketsInteractorImpl;
import com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegate;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.managers.GlobalResourceManager;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager;
import com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import com.squareup.otto.Bus;

/* JADX INFO: loaded from: classes28.dex */
public final class KConfigureTicketsPresenter_Factory implements jm0.e<KConfigureTicketsPresenter> {
    private final jm0.j<com.disney.wdpro.analytics.a> abTestingHelperProvider;
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<Bus> busProvider;
    private final jm0.j<CalendarDelegate> calendarDelegateProvider;
    private final jm0.j<com.disney.wdpro.commons.j> commonsEnvironmentProvider;
    private final jm0.j<KConfigureTicketsInteractor> configureTicketsInteractorProvider;
    private final jm0.j<CouchbaseResourceManager> couchbaseResourceManagerProvider;
    private final jm0.j<TnPClientServicesNewRelicCrashHelper> crashHelperProvider;
    private final jm0.j<GlobalResourceManager> globalResourceManagerProvider;
    private final jm0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final jm0.j<ResidentOfferConfigureTicketsInteractorImpl> residentOfferConfigureTicketsInteractorProvider;
    private final jm0.j<TicketCommerceConfiguration> ticketCommerceConfigurationProvider;
    private final jm0.j<TicketCommerceResourceProvider> ticketCommerceResourceProvider;
    private final jm0.j<TicketModsUpgradesDataManager> ticketModsUpgradesDataManagerProvider;
    private final jm0.j<com.disney.wdpro.commons.h> ticketSalesAvailabilityProvider;
    private final jm0.j<x> timeProvider;
    private final jm0.j<UnifiedCheckoutSecretConfig> unifiedCheckoutSecretConfigProvider;

    private KConfigureTicketsPresenter_Factory(jm0.j<Bus> jVar, jm0.j<TicketCommerceResourceProvider> jVar2, jm0.j<ResidentOfferConfigureTicketsInteractorImpl> jVar3, jm0.j<KConfigureTicketsInteractor> jVar4, jm0.j<com.disney.wdpro.analytics.k> jVar5, jm0.j<x> jVar6, jm0.j<TicketCommerceConfiguration> jVar7, jm0.j<RemoteConfiguration> jVar8, jm0.j<com.disney.wdpro.commons.utils.a> jVar9, jm0.j<TnPClientServicesNewRelicCrashHelper> jVar10, jm0.j<UnifiedCheckoutSecretConfig> jVar11, jm0.j<com.disney.wdpro.analytics.a> jVar12, jm0.j<CouchbaseResourceManager> jVar13, jm0.j<GlobalResourceManager> jVar14, jm0.j<com.disney.wdpro.commons.h> jVar15, jm0.j<CalendarDelegate> jVar16, jm0.j<com.disney.wdpro.commons.j> jVar17, jm0.j<TicketModsUpgradesDataManager> jVar18) {
        this.busProvider = jVar;
        this.ticketCommerceResourceProvider = jVar2;
        this.residentOfferConfigureTicketsInteractorProvider = jVar3;
        this.configureTicketsInteractorProvider = jVar4;
        this.analyticsHelperProvider = jVar5;
        this.timeProvider = jVar6;
        this.ticketCommerceConfigurationProvider = jVar7;
        this.remoteConfigurationProvider = jVar8;
        this.appVersionUtilsProvider = jVar9;
        this.crashHelperProvider = jVar10;
        this.unifiedCheckoutSecretConfigProvider = jVar11;
        this.abTestingHelperProvider = jVar12;
        this.couchbaseResourceManagerProvider = jVar13;
        this.globalResourceManagerProvider = jVar14;
        this.ticketSalesAvailabilityProvider = jVar15;
        this.calendarDelegateProvider = jVar16;
        this.commonsEnvironmentProvider = jVar17;
        this.ticketModsUpgradesDataManagerProvider = jVar18;
    }

    public static KConfigureTicketsPresenter_Factory create(jm0.j<Bus> jVar, jm0.j<TicketCommerceResourceProvider> jVar2, jm0.j<ResidentOfferConfigureTicketsInteractorImpl> jVar3, jm0.j<KConfigureTicketsInteractor> jVar4, jm0.j<com.disney.wdpro.analytics.k> jVar5, jm0.j<x> jVar6, jm0.j<TicketCommerceConfiguration> jVar7, jm0.j<RemoteConfiguration> jVar8, jm0.j<com.disney.wdpro.commons.utils.a> jVar9, jm0.j<TnPClientServicesNewRelicCrashHelper> jVar10, jm0.j<UnifiedCheckoutSecretConfig> jVar11, jm0.j<com.disney.wdpro.analytics.a> jVar12, jm0.j<CouchbaseResourceManager> jVar13, jm0.j<GlobalResourceManager> jVar14, jm0.j<com.disney.wdpro.commons.h> jVar15, jm0.j<CalendarDelegate> jVar16, jm0.j<com.disney.wdpro.commons.j> jVar17, jm0.j<TicketModsUpgradesDataManager> jVar18) {
        return new KConfigureTicketsPresenter_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18);
    }

    public static KConfigureTicketsPresenter newInstance(Bus bus, TicketCommerceResourceProvider ticketCommerceResourceProvider, ResidentOfferConfigureTicketsInteractorImpl residentOfferConfigureTicketsInteractorImpl, KConfigureTicketsInteractor kConfigureTicketsInteractor, com.disney.wdpro.analytics.k kVar, x xVar, TicketCommerceConfiguration ticketCommerceConfiguration, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper, UnifiedCheckoutSecretConfig unifiedCheckoutSecretConfig, com.disney.wdpro.analytics.a aVar2, CouchbaseResourceManager couchbaseResourceManager, GlobalResourceManager globalResourceManager, com.disney.wdpro.commons.h hVar, CalendarDelegate calendarDelegate, com.disney.wdpro.commons.j jVar, TicketModsUpgradesDataManager ticketModsUpgradesDataManager) {
        return new KConfigureTicketsPresenter(bus, ticketCommerceResourceProvider, residentOfferConfigureTicketsInteractorImpl, kConfigureTicketsInteractor, kVar, xVar, ticketCommerceConfiguration, remoteConfiguration, aVar, tnPClientServicesNewRelicCrashHelper, unifiedCheckoutSecretConfig, aVar2, couchbaseResourceManager, globalResourceManager, hVar, calendarDelegate, jVar, ticketModsUpgradesDataManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public KConfigureTicketsPresenter m70get() {
        return newInstance((Bus) this.busProvider.get(), (TicketCommerceResourceProvider) this.ticketCommerceResourceProvider.get(), (ResidentOfferConfigureTicketsInteractorImpl) this.residentOfferConfigureTicketsInteractorProvider.get(), (KConfigureTicketsInteractor) this.configureTicketsInteractorProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (x) this.timeProvider.get(), (TicketCommerceConfiguration) this.ticketCommerceConfigurationProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (TnPClientServicesNewRelicCrashHelper) this.crashHelperProvider.get(), (UnifiedCheckoutSecretConfig) this.unifiedCheckoutSecretConfigProvider.get(), (com.disney.wdpro.analytics.a) this.abTestingHelperProvider.get(), (CouchbaseResourceManager) this.couchbaseResourceManagerProvider.get(), (GlobalResourceManager) this.globalResourceManagerProvider.get(), (com.disney.wdpro.commons.h) this.ticketSalesAvailabilityProvider.get(), (CalendarDelegate) this.calendarDelegateProvider.get(), (com.disney.wdpro.commons.j) this.commonsEnvironmentProvider.get(), (TicketModsUpgradesDataManager) this.ticketModsUpgradesDataManagerProvider.get());
    }
}
