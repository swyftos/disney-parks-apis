package com.disney.wdpro.ticketcommerce.mvp.presenters;

import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UnifiedCheckoutSecretConfig;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeTicketTypeInteractor;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager;
import com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider;
import com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider;
import com.disney.wdpro.ticketcommerce.util.TicketModsUpgradesStringFormatterHelper;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import com.squareup.otto.Bus;

/* JADX INFO: loaded from: classes28.dex */
public final class ChangeTicketTypePresenter_Factory implements jm0.e<ChangeTicketTypePresenter> {
    private final jm0.j<com.disney.wdpro.analytics.a> abTestingHelperProvider;
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<Bus> busProvider;
    private final jm0.j<ChangeTicketTypeInteractor> changeTicketTypeInteractorProvider;
    private final jm0.j<CouchbaseResourceManager> couchbaseResourceManagerProvider;
    private final jm0.j<TnPClientServicesNewRelicCrashHelper> crashHelperProvider;
    private final jm0.j<ModificationsResourceProvider> modificationsResourceProvider;
    private final jm0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final jm0.j<TicketCommerceConfiguration> ticketCommerceConfigurationProvider;
    private final jm0.j<TicketCommerceResourceProvider> ticketCommerceResourceProvider;
    private final jm0.j<TicketModsUpgradesDataManager> ticketModsUpgradesDataManagerProvider;
    private final jm0.j<TicketModsUpgradesStringFormatterHelper> ticketModsUpgradesStringFormatterHelperProvider;
    private final jm0.j<x> timeProvider;
    private final jm0.j<UnifiedCheckoutSecretConfig> unifiedCheckoutSecretConfigProvider;

    private ChangeTicketTypePresenter_Factory(jm0.j<Bus> jVar, jm0.j<ModificationsResourceProvider> jVar2, jm0.j<x> jVar3, jm0.j<ChangeTicketTypeInteractor> jVar4, jm0.j<TicketCommerceResourceProvider> jVar5, jm0.j<TicketCommerceConfiguration> jVar6, jm0.j<com.disney.wdpro.analytics.k> jVar7, jm0.j<TicketModsUpgradesDataManager> jVar8, jm0.j<TicketModsUpgradesStringFormatterHelper> jVar9, jm0.j<TnPClientServicesNewRelicCrashHelper> jVar10, jm0.j<RemoteConfiguration> jVar11, jm0.j<com.disney.wdpro.commons.utils.a> jVar12, jm0.j<UnifiedCheckoutSecretConfig> jVar13, jm0.j<com.disney.wdpro.analytics.a> jVar14, jm0.j<CouchbaseResourceManager> jVar15) {
        this.busProvider = jVar;
        this.modificationsResourceProvider = jVar2;
        this.timeProvider = jVar3;
        this.changeTicketTypeInteractorProvider = jVar4;
        this.ticketCommerceResourceProvider = jVar5;
        this.ticketCommerceConfigurationProvider = jVar6;
        this.analyticsHelperProvider = jVar7;
        this.ticketModsUpgradesDataManagerProvider = jVar8;
        this.ticketModsUpgradesStringFormatterHelperProvider = jVar9;
        this.crashHelperProvider = jVar10;
        this.remoteConfigurationProvider = jVar11;
        this.appVersionUtilsProvider = jVar12;
        this.unifiedCheckoutSecretConfigProvider = jVar13;
        this.abTestingHelperProvider = jVar14;
        this.couchbaseResourceManagerProvider = jVar15;
    }

    public static ChangeTicketTypePresenter_Factory create(jm0.j<Bus> jVar, jm0.j<ModificationsResourceProvider> jVar2, jm0.j<x> jVar3, jm0.j<ChangeTicketTypeInteractor> jVar4, jm0.j<TicketCommerceResourceProvider> jVar5, jm0.j<TicketCommerceConfiguration> jVar6, jm0.j<com.disney.wdpro.analytics.k> jVar7, jm0.j<TicketModsUpgradesDataManager> jVar8, jm0.j<TicketModsUpgradesStringFormatterHelper> jVar9, jm0.j<TnPClientServicesNewRelicCrashHelper> jVar10, jm0.j<RemoteConfiguration> jVar11, jm0.j<com.disney.wdpro.commons.utils.a> jVar12, jm0.j<UnifiedCheckoutSecretConfig> jVar13, jm0.j<com.disney.wdpro.analytics.a> jVar14, jm0.j<CouchbaseResourceManager> jVar15) {
        return new ChangeTicketTypePresenter_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15);
    }

    public static ChangeTicketTypePresenter newInstance(Bus bus, ModificationsResourceProvider modificationsResourceProvider, x xVar, ChangeTicketTypeInteractor changeTicketTypeInteractor, TicketCommerceResourceProvider ticketCommerceResourceProvider, TicketCommerceConfiguration ticketCommerceConfiguration, com.disney.wdpro.analytics.k kVar, TicketModsUpgradesDataManager ticketModsUpgradesDataManager, TicketModsUpgradesStringFormatterHelper ticketModsUpgradesStringFormatterHelper, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, UnifiedCheckoutSecretConfig unifiedCheckoutSecretConfig, com.disney.wdpro.analytics.a aVar2, CouchbaseResourceManager couchbaseResourceManager) {
        return new ChangeTicketTypePresenter(bus, modificationsResourceProvider, xVar, changeTicketTypeInteractor, ticketCommerceResourceProvider, ticketCommerceConfiguration, kVar, ticketModsUpgradesDataManager, ticketModsUpgradesStringFormatterHelper, tnPClientServicesNewRelicCrashHelper, remoteConfiguration, aVar, unifiedCheckoutSecretConfig, aVar2, couchbaseResourceManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ChangeTicketTypePresenter m67get() {
        return newInstance((Bus) this.busProvider.get(), (ModificationsResourceProvider) this.modificationsResourceProvider.get(), (x) this.timeProvider.get(), (ChangeTicketTypeInteractor) this.changeTicketTypeInteractorProvider.get(), (TicketCommerceResourceProvider) this.ticketCommerceResourceProvider.get(), (TicketCommerceConfiguration) this.ticketCommerceConfigurationProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (TicketModsUpgradesDataManager) this.ticketModsUpgradesDataManagerProvider.get(), (TicketModsUpgradesStringFormatterHelper) this.ticketModsUpgradesStringFormatterHelperProvider.get(), (TnPClientServicesNewRelicCrashHelper) this.crashHelperProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (UnifiedCheckoutSecretConfig) this.unifiedCheckoutSecretConfigProvider.get(), (com.disney.wdpro.analytics.a) this.abTestingHelperProvider.get(), (CouchbaseResourceManager) this.couchbaseResourceManagerProvider.get());
    }
}
