package com.disney.wdpro.ticketcommerce.mvp.presenters;

import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UnifiedCheckoutSecretConfig;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.managers.GlobalResourceManager;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager;
import com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider;
import com.disney.wdpro.ticketcommerce.util.TicketModsUpgradesStringFormatterHelper;
import com.squareup.otto.Bus;

/* JADX INFO: loaded from: classes28.dex */
public final class HubPresenter_Factory implements jm0.e<HubPresenter> {
    private final jm0.j<com.disney.wdpro.analytics.a> abTestingHelperProvider;
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<Bus> busProvider;
    private final jm0.j<com.disney.wdpro.commons.j> commonsEnvironmentProvider;
    private final jm0.j<CouchbaseResourceManager> couchbaseResourceManagerProvider;
    private final jm0.j<GlobalResourceManager> globalResourceManagerProvider;
    private final jm0.j<HubInteractor> hubInteractorProvider;
    private final jm0.j<ModificationsResourceProvider> modificationsResourceProvider;
    private final jm0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final jm0.j<TicketCommerceConfiguration> ticketCommerceConfigurationProvider;
    private final jm0.j<TicketModsUpgradesDataManager> ticketModsUpgradesDataManagerProvider;
    private final jm0.j<TicketModsUpgradesStringFormatterHelper> ticketModsUpgradesStringFormatterHelperProvider;
    private final jm0.j<x> timeProvider;
    private final jm0.j<UnifiedCheckoutSecretConfig> unifiedCheckoutSecretConfigProvider;

    private HubPresenter_Factory(jm0.j<Bus> jVar, jm0.j<ModificationsResourceProvider> jVar2, jm0.j<TicketCommerceConfiguration> jVar3, jm0.j<HubInteractor> jVar4, jm0.j<com.disney.wdpro.analytics.k> jVar5, jm0.j<TicketModsUpgradesDataManager> jVar6, jm0.j<TicketModsUpgradesStringFormatterHelper> jVar7, jm0.j<RemoteConfiguration> jVar8, jm0.j<com.disney.wdpro.commons.utils.a> jVar9, jm0.j<UnifiedCheckoutSecretConfig> jVar10, jm0.j<com.disney.wdpro.analytics.a> jVar11, jm0.j<x> jVar12, jm0.j<com.disney.wdpro.commons.j> jVar13, jm0.j<CouchbaseResourceManager> jVar14, jm0.j<GlobalResourceManager> jVar15) {
        this.busProvider = jVar;
        this.modificationsResourceProvider = jVar2;
        this.ticketCommerceConfigurationProvider = jVar3;
        this.hubInteractorProvider = jVar4;
        this.analyticsHelperProvider = jVar5;
        this.ticketModsUpgradesDataManagerProvider = jVar6;
        this.ticketModsUpgradesStringFormatterHelperProvider = jVar7;
        this.remoteConfigurationProvider = jVar8;
        this.appVersionUtilsProvider = jVar9;
        this.unifiedCheckoutSecretConfigProvider = jVar10;
        this.abTestingHelperProvider = jVar11;
        this.timeProvider = jVar12;
        this.commonsEnvironmentProvider = jVar13;
        this.couchbaseResourceManagerProvider = jVar14;
        this.globalResourceManagerProvider = jVar15;
    }

    public static HubPresenter_Factory create(jm0.j<Bus> jVar, jm0.j<ModificationsResourceProvider> jVar2, jm0.j<TicketCommerceConfiguration> jVar3, jm0.j<HubInteractor> jVar4, jm0.j<com.disney.wdpro.analytics.k> jVar5, jm0.j<TicketModsUpgradesDataManager> jVar6, jm0.j<TicketModsUpgradesStringFormatterHelper> jVar7, jm0.j<RemoteConfiguration> jVar8, jm0.j<com.disney.wdpro.commons.utils.a> jVar9, jm0.j<UnifiedCheckoutSecretConfig> jVar10, jm0.j<com.disney.wdpro.analytics.a> jVar11, jm0.j<x> jVar12, jm0.j<com.disney.wdpro.commons.j> jVar13, jm0.j<CouchbaseResourceManager> jVar14, jm0.j<GlobalResourceManager> jVar15) {
        return new HubPresenter_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15);
    }

    public static HubPresenter newInstance(Bus bus, ModificationsResourceProvider modificationsResourceProvider, TicketCommerceConfiguration ticketCommerceConfiguration, HubInteractor hubInteractor, com.disney.wdpro.analytics.k kVar, TicketModsUpgradesDataManager ticketModsUpgradesDataManager, TicketModsUpgradesStringFormatterHelper ticketModsUpgradesStringFormatterHelper, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, UnifiedCheckoutSecretConfig unifiedCheckoutSecretConfig, com.disney.wdpro.analytics.a aVar2, x xVar, com.disney.wdpro.commons.j jVar, CouchbaseResourceManager couchbaseResourceManager, GlobalResourceManager globalResourceManager) {
        return new HubPresenter(bus, modificationsResourceProvider, ticketCommerceConfiguration, hubInteractor, kVar, ticketModsUpgradesDataManager, ticketModsUpgradesStringFormatterHelper, remoteConfiguration, aVar, unifiedCheckoutSecretConfig, aVar2, xVar, jVar, couchbaseResourceManager, globalResourceManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HubPresenter m68get() {
        return newInstance((Bus) this.busProvider.get(), (ModificationsResourceProvider) this.modificationsResourceProvider.get(), (TicketCommerceConfiguration) this.ticketCommerceConfigurationProvider.get(), (HubInteractor) this.hubInteractorProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (TicketModsUpgradesDataManager) this.ticketModsUpgradesDataManagerProvider.get(), (TicketModsUpgradesStringFormatterHelper) this.ticketModsUpgradesStringFormatterHelperProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (UnifiedCheckoutSecretConfig) this.unifiedCheckoutSecretConfigProvider.get(), (com.disney.wdpro.analytics.a) this.abTestingHelperProvider.get(), (x) this.timeProvider.get(), (com.disney.wdpro.commons.j) this.commonsEnvironmentProvider.get(), (CouchbaseResourceManager) this.couchbaseResourceManagerProvider.get(), (GlobalResourceManager) this.globalResourceManagerProvider.get());
    }
}
